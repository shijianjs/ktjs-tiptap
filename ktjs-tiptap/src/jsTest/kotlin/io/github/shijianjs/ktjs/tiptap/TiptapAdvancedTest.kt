package io.github.shijianjs.ktjs.tiptap

import io.github.shijianjs.ktjs.tiptap.core.EditorOptions
import io.github.shijianjs.ktjs.tiptap.core.TiptapEvents
import io.github.shijianjs.ktjs.tiptap.core.UpdatePayload
import io.github.shijianjs.ktjs.tiptap.core.configure
import io.github.shijianjs.ktjs.tiptap.core.createMappablePosition
import io.github.shijianjs.ktjs.tiptap.core.editorOptions
import io.github.shijianjs.ktjs.tiptap.core.extend
import io.github.shijianjs.ktjs.tiptap.core.headingOptions
import io.github.shijianjs.ktjs.tiptap.core.starterKit
import io.github.shijianjs.ktjs.tiptap.core.starterKitOptions
import io.github.shijianjs.ktjs.tiptap.extensions.HighlightAttributes
import io.github.shijianjs.ktjs.tiptap.extensions.InsertTableOptions
import io.github.shijianjs.ktjs.tiptap.extensions.SetImageOptions
import io.github.shijianjs.ktjs.tiptap.extensions.TextAlignOptions
import io.github.shijianjs.ktjs.tiptap.extensions.characterCount
import io.github.shijianjs.ktjs.tiptap.extensions.characterCountOptions
import io.github.shijianjs.ktjs.tiptap.extensions.highlight
import io.github.shijianjs.ktjs.tiptap.extensions.highlightOptions
import io.github.shijianjs.ktjs.tiptap.extensions.image
import io.github.shijianjs.ktjs.tiptap.extensions.mention
import io.github.shijianjs.ktjs.tiptap.extensions.selection
import io.github.shijianjs.ktjs.tiptap.extensions.subscript
import io.github.shijianjs.ktjs.tiptap.extensions.superscript
import io.github.shijianjs.ktjs.tiptap.extensions.table
import io.github.shijianjs.ktjs.tiptap.extensions.tableCell
import io.github.shijianjs.ktjs.tiptap.extensions.tableHeader
import io.github.shijianjs.ktjs.tiptap.extensions.tableRow
import io.github.shijianjs.ktjs.tiptap.extensions.taskItem
import io.github.shijianjs.ktjs.tiptap.extensions.taskItemOptions
import io.github.shijianjs.ktjs.tiptap.extensions.taskList
import io.github.shijianjs.ktjs.tiptap.extensions.textAlign
import io.github.shijianjs.ktjs.tiptap.extensions.textAlignOptions
import io.github.shijianjs.ktjs.tiptap.extensions.typography
import io.github.shijianjs.ktjs.tiptap.pm.editorProps
import io.github.shijianjs.ktjs.tiptap.pm.markType
import io.github.shijianjs.ktjs.tiptap.pm.nodeType
import io.github.shijianjs.ktjs.tiptap.pm.plugin
import io.github.shijianjs.ktjs.tiptap.pm.pluginKey
import io.github.shijianjs.ktjs.tiptap.staticrenderer.renderToHTMLString
import io.github.shijianjs.ktjs.tiptap.staticrenderer.renderToMarkdown
import kotlin.js.JsAny
import kotlin.js.Promise
import kotlin.js.unsafeCast
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertTrue
import web.dom.document
import web.html.HTMLElement
import web.html.HtmlTagName

/** Browser tests for the 3.35 API additions: positions, PM types, plugins, extensions and SSR. */
class TiptapAdvancedTest {
    private fun host(tag: String): HTMLElement {
        val element = document.createElement(HtmlTagName.div).unsafeCast<HTMLElement>()
        element.setAttribute("data-role", tag)
        document.body?.appendChild(element)
        return element
    }

    private fun editorOn(
        tag: String,
        html: String = "<p>Hello world</p>",
        block: EditorOptions.() -> Unit = {},
    ): Editor = createEditor(
        editorOptions {
            element = host(tag)
            content = html
            extensions = arrayOf(starterKit())
            block()
        },
    )

    @Test
    fun positionHelpersWalkTheDocument() {
        val editor = editorOn("positions", "<p>First</p><h2>Second</h2>")
        assertEquals("doc", editor.docPos.node.type.name, "the root position is the document")
        assertEquals(1, editor.nodesAt("paragraph")?.size ?: 0, "the paragraph is found")
        assertEquals(1, editor.nodesAt("heading")?.size ?: 0, "the heading is found")

        val heading = editor.nodeAt("heading")
        assertNotNull(heading, "the heading is found by selector")
        assertEquals("Second", heading.textContent, "the position carries the node's text")
        assertEquals("heading", editor.posAt(heading.from).node.type.name, "a position resolves to the same node")
        editor.destroy()
    }

    @Test
    fun utilsTrackPositionsThroughTransactions() {
        val editor = editorOn("utils")
        val position = editor.utils.createMappablePosition(1.0)
        assertEquals(1.0, position.position, "the mappable position starts at the requested offset")

        val tr = editor.state.tr.insertText("Hello", 1)
        val updated = editor.utils.getUpdatedPosition(position, tr)
        assertEquals(6.0, updated.position.position, "the position moved after the insertion")

        val corePosition = createMappablePosition(1.0)
        assertEquals(corePosition.position, 1.0, "the core helper creates the same shape")
        editor.destroy()
    }

    @Test
    fun schemaViewAndStateAreTyped() {
        val editor = editorOn("typed")
        assertNotNull(editor.schema.nodeType("paragraph"), "the paragraph node type is on the schema")
        assertEquals(editor.state, editor.view.state, "the view exposes the editor's state")
        assertEquals(editor.state.doc, editor.state.tr.doc, "a fresh transaction starts from the state's doc")
        assertEquals("doc", editor.state.doc.type.name, "the state holds the ProseMirror doc")
        assertEquals("underline", editor.schema.markType("underline")?.name, "StarterKit registered the mark")
        editor.destroy()
    }

    @Test
    fun pluginsRegisterAndUnregisterByKey() {
        val key = pluginKey("bold-allowed")
        val editor = editorOn("plugins")
        val state = editor.registerPlugin(
            plugin {
                this.key = key
            },
        )
        assertNotNull(key.get(state), "the plugin is reachable through its key")

        val updated = editor.unregisterPluginByKey(key)
        assertNotNull(updated, "unregistering returns the new state")
        assertEquals(null, key.get(editor.state), "the plugin is gone from the current state")
        editor.destroy()
    }

    @Test
    fun editorPropsReachTheEditableElement() {
        val editor = editorOn("props") {
            editorProps = editorProps {
                attributes = js("""({ "data-e2e": "editor", "aria-label": "Main content" })""")
            }
        }
        assertEquals("editor", editor.view.dom.getAttribute("data-e2e"), "custom attributes are applied")
        assertEquals("Main content", editor.view.dom.getAttribute("aria-label"), "aria attributes too")
        editor.destroy()
    }

    @Test
    fun updatePayloadCarriesTheTransaction() {
        var payload: UpdatePayload? = null
        val editor = editorOn("payload") {
            onUpdate = { payload = it }
        }
        editor.chain().insertContent("<p>More</p>").run()

        assertNotNull(payload, "the update callback fired")
        assertNotNull(payload?.transaction, "the payload carries the transaction")
        assertTrue(payload?.appendedTransactions != null, "the payload carries appended transactions")
        editor.destroy()
    }

    @Test
    fun extensionFactoriesConfigureAndExtend() {
        val alignOptions: TextAlignOptions = textAlignOptions {
            types = arrayOf("heading", "paragraph")
            alignments = arrayOf("left", "center")
        }
        val align = textAlign(alignOptions)
        assertEquals("textAlign", align.name, "the configured extension keeps its name")
        assertEquals("textAlign", align.configure(alignOptions).name, "configure is callable directly")
        assertEquals("textAlign", align.extend(emptyObject).name, "extend returns an extension copy")

        val counted = characterCount(characterCountOptions { limit = 100.0; mode = "textSize" })
        assertEquals("characterCount", counted.name, "CharacterCount is wrapped")

        val hl = highlight(highlightOptions { multicolor = true })
        assertEquals("highlight", hl.name, "Highlight keeps its name")
    }

    @Test
    fun marksFromExtensionPackagesRoundTrip() {
        val editor = editorOn("marks-ext") {
            extensions = arrayOf(
                starterKit(),
                highlight(highlightOptions { multicolor = true }),
                subscript(),
                superscript(),
                textAlign(textAlignOptions { types = arrayOf("heading", "paragraph") }),
            )
        }
        editor.chain().selectAll().toggleHighlight(HighlightAttributes("yellow")).run()
        assertTrue(editor.getHTML().contains("<mark"), "highlight adds a mark: ${editor.getHTML()}")
        assertTrue(editor.getHTML().contains("background-color"), "the colour reaches the style")

        editor.chain().selectAll().unsetHighlight().toggleSubscript().run()
        assertTrue(editor.getHTML().contains("<sub>"), "subscript renders <sub>: ${editor.getHTML()}")
        editor.chain().selectAll().unsetSubscript().toggleSuperscript().run()
        assertTrue(editor.getHTML().contains("<sup>"), "superscript renders <sup>: ${editor.getHTML()}")

        editor.chain().selectAll().setTextAlign("center").run()
        assertTrue(editor.getHTML().contains("text-align: center"), "alignment becomes a style: ${editor.getHTML()}")
        editor.chain().selectAll().unsetTextAlign().run()
        assertFalse(editor.getHTML().contains("text-align: center"), "unset removes the alignment")
        editor.destroy()
    }

    @Test
    fun imageTaskListAndTableCommandsWork() {
        val editor = editorOn("blocks-ext") {
            extensions = arrayOf(
                starterKit(),
                image(),
                taskList(),
                taskItem(taskItemOptions { nested = true }),
                table(),
                tableRow(),
                tableCell(),
                tableHeader(),
                selection(),
                typography(),
                mention(),
            )
        }
        editor.chain().selectAll().toggleTaskList().run()
        assertTrue(editor.getHTML().contains("data-type=\"taskList\""), "toggleTaskList adds a task list: ${editor.getHTML()}")

        editor.chain().setContent("<p>Hello world</p>").setImage(SetImageOptions("https://example.com/a.png")).run()
        assertTrue(editor.getHTML().contains("<img"), "setImage inserts an image: ${editor.getHTML()}")

        editor.chain().setContent("<p>Hello world</p>").insertTable(InsertTableOptions(2.0, 2.0, true)).run()
        assertTrue(editor.getHTML().contains("<table"), "insertTable creates a table: ${editor.getHTML()}")
        editor.destroy()
    }

    @Test
    fun storageIsReadableByExtensionName() {
        val editor = editorOn("storage") {
            extensions = arrayOf(
                starterKit(),
                characterCount(characterCountOptions { limit = 50.0 }),
            )
        }
        val storage = editor.storage.get("characterCount")
        assertNotNull(storage, "the CharacterCount storage is exposed by name")
        editor.destroy()
    }

    @Test
    fun staticRendererRendersWithoutADomEditor() {
        val json = js("""({
            type: "doc",
            content: [
                { type: "paragraph", content: [{ type: "text", text: "Hello" }] }
            ]
        })""")
        val extensions = arrayOf(starterKit())
        assertTrue(
            renderToHTMLString(json, extensions).contains("<p>Hello</p>"),
            "the ProseMirror renderer emits HTML",
        )
        assertTrue(
            renderToMarkdown(json, extensions).contains("Hello"),
            "the markdown renderer emits the text",
        )
    }

    @Test
    fun optionsAreAppliedAndEventsStillFire(): Promise<Unit> {
        var created = 0
        val editor = createEditor(
            editorOptions {
                element = host("options")
                content = "<p>Hello</p>"
                extensions = arrayOf(
                    starterKit(
                        starterKitOptions {
                            heading = headingOptions { levels = arrayOf(1.0, 2.0) }
                        },
                    ),
                )
                enableContentCheck = true
                emitContentError = true
                textDirection = io.github.shijianjs.ktjs.tiptap.core.TextDirections.Rtl
                onCreate = { created++ }
                onBeforeCreate = { }
            },
        )
        assertEquals("rtl", editor.view.dom.getAttribute("dir"), "text direction reaches the editable element")
        return nextTick().then<Unit> {
            assertEquals(1, created, "onCreate still fires")
            editor.destroy()
            Unit
        }
    }

    @Test
    fun eventsConstantsCoverTheUpstreamMap() {
        val names = setOf(
            TiptapEvents.BeforeCreate, TiptapEvents.Create, TiptapEvents.Mount, TiptapEvents.Unmount,
            TiptapEvents.Update, TiptapEvents.SelectionUpdate, TiptapEvents.BeforeTransaction,
            TiptapEvents.Transaction, TiptapEvents.Focus, TiptapEvents.Blur, TiptapEvents.Destroy,
            TiptapEvents.ContentError, TiptapEvents.Paste, TiptapEvents.Drop, TiptapEvents.Delete,
        )
        assertEquals(15, names.size, "every upstream event has a constant")
    }
}

private fun nextTick(): Promise<Unit> = Promise { resolve, _ ->
    web.timers.setTimeout({ resolve(Unit) }, 0)
}

private val emptyObject: JsAny = js("({})")

