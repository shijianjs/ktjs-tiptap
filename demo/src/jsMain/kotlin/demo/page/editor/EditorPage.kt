package demo.page.editor

import io.github.shijianjs.ktjs.demo.page.DemoPage
import io.github.shijianjs.ktjs.demo.page.ExampleBox
import io.github.shijianjs.ktjs.demo.page.Grid
import io.github.shijianjs.ktjs.demo.page.SectionBlock
import io.github.shijianjs.ktjs.demo.marker.dataActionAttr
import io.github.shijianjs.ktjs.demo.marker.dataCanvasAttr
import io.github.shijianjs.ktjs.demo.marker.dataStatusAttr
import io.github.shijianjs.ktjs.dom.element.inlineStyle
import io.github.shijianjs.ktjs.dom.element.invoke
import io.github.shijianjs.ktjs.dom.i18n.Langs
import io.github.shijianjs.ktjs.dom.i18n.Translations
import io.github.shijianjs.ktjs.dom.i18n.invoke
import io.github.shijianjs.ktjs.tiptap.Editor
import io.github.shijianjs.ktjs.tiptap.core.HeadingAttributes
import io.github.shijianjs.ktjs.tiptap.core.LinkAttributes
import io.github.shijianjs.ktjs.tiptap.core.TiptapEvents
import io.github.shijianjs.ktjs.tiptap.core.editorOptions
import io.github.shijianjs.ktjs.tiptap.core.starterKit
import io.github.shijianjs.ktjs.tiptap.createEditor
import io.github.shijianjs.ktjs.vaadin.VaadinTagName
import io.github.shijianjs.ktjs.vaadin.button.ButtonElement
import web.animations.requestAnimationFrame
import web.aria.AriaPressed
import web.aria.`false`
import web.aria.`true`
import web.cssom.FontFamily
import web.cssom.Margin
import web.cssom.WhiteSpace
import web.cssom.monospace
import web.cssom.preWrap
import web.cssom.px
import web.dom.clickEvent
import web.events.addHandler
import web.html.HTMLElement
import web.html.HtmlTagName
import demo.dataActiveAttr
import demo.dataCharsAttr
import demo.dataHtmlAttr
import demo.dataHtmlLengthAttr
import demo.dataWordsAttr

/**
 * The editor page: a toolbar, the editable canvas, and the document read back as HTML.
 *
 * Tiptap is headless — it draws nothing — so the page supplies both the toolbar and the canvas. The
 * editor is created once; a language switch only relabels the buttons and re-reads the document, so
 * the text, the selection and the undo history survive it.
 */
internal class EditorPage : DemoPage() {

    /** The strings the status line and the link command read; kept in step with the switch. */
    private var editor: Editor? = null

    /** The editable area; the box around it is the card, so this only reserves room to type in. */
    private val canvas: HTMLElement = HtmlTagName.div {
        dataCanvasAttr.value = true
        inlineStyle.minHeight = 200.px
    }

    /** The readout, marked for the end-to-end suite: word count, character count and HTML length. */
    private val status: HTMLElement = HtmlTagName.p { dataStatusAttr.value = true }

    /** The document as text: a `<pre>` is what it is, the card behind it supplies the surface. */
    private val html: HTMLElement = HtmlTagName.pre {
        dataHtmlAttr.value = true
        inlineStyle.apply {
            margin = Margin(0.px, 0.px)
            fontFamily = FontFamily.monospace
            fontSize = 13.px
            whiteSpace = WhiteSpace.preWrap
        }
    }

    /** One button per action, each tagged so the end-to-end suite can address it by name. */
    private val buttons: List<ButtonElement> = ACTIONS.map { action ->
        VaadinTagName.button { dataActionAttr.value = action.id }
    }

    init {
        val section = SectionBlock.NAME { show() }
        editorTexts.bind(section.heading) { textContent = it.toolbarHeading }
        editorTexts.bind(section.hint) { textContent = it.hint }

        section.body.append(
            Grid.NAME { show(110); add(*buttons.toTypedArray()) },
            status,
            ExampleBox.NAME { add(canvas) },
        )

        // The document read back is its own block: a heading, then the card holding the `<pre>`.
        val output = SectionBlock.NAME { show() }
        editorTexts.bind(output.heading) { textContent = it.htmlHeading }
        output.body.append(ExampleBox.NAME { add(html) })
        body.append(section.root, output.root)

        buttons.forEachIndexed { index, button ->
            val action = ACTIONS[index]
            button.clickEvent.addHandler {
                val target = editor ?: return@addHandler
                action.run(target, editorTexts.current)
                refresh()
            }
        }

        createOnceMounted()
        editorTexts {
            val copy = it
            setTitle(copy.title)
            setSummary(copy.summary)
            buttons.forEachIndexed { index, button ->
                button.textContent = copy.labels.getOrElse(index) { "" }
            }
            refresh()
        }
    }

    /** Creates the editor as soon as the canvas is in the document. */
    private fun createOnceMounted() {
        if (editor != null) return
        if (!canvas.isConnected) {
            requestAnimationFrame { _ -> createOnceMounted() }
            return
        }
        editor = createEditor(
            editorOptions {
                element = canvas
                content = editorTexts.current.initial
                extensions = arrayOf(starterKit())
                onUpdate = { refresh() }
            },
        ).also { it.on(TiptapEvents.Create) { refresh() } }
        refresh()
    }

    /** Re-reads the document: the readout, the HTML panel and each mark button's pressed state. */
    private fun refresh() {
        val target = editor ?: return
        val text = target.getText()
        val words = text.split(" ", "\n").filter { it.isNotBlank() }.size
        status.textContent = "${editorTexts.current.statusLabel}: $words / ${text.length}"
        status.dataWordsAttr.value = words
        status.dataCharsAttr.value = text.length
        val document = target.getHTML()
        status.dataHtmlLengthAttr.value = document.length
        html.textContent = document
        buttons.forEachIndexed { index, button ->
            val mark = ACTIONS[index].mark ?: return@forEachIndexed
            val active = target.isActiveNode(mark)
            button.dataActiveAttr.value = active
            // `aria-pressed` is a union of three words; the scalar members arrive as aliased extensions.
            button.ariaPressed = if (active) AriaPressed.`true` else AriaPressed.`false`
        }
    }

    companion object : EditorPageDefaultReference() {
        private val editorEnglish: EditorTexts = EditorTexts(
            i18nLang = Langs.EN,
            title = "Editor",
            summary = "The real Tiptap core and StarterKit behind a typed command chain: the toolbar formats " +
                "the text, the document stays headless, and the HTML under it is the only rendering.",
            toolbarHeading = "Format",
            htmlHeading = "The document as HTML",
            statusLabel = "Words / characters",
            emptyHtml = "The document's HTML shows up here.",
            hint = "Everything on this page goes through the wrapper: `createEditor`, `editorOptions`, " +
                "`starterKit`, the command chain, `getHTML` / `getText`, and `TiptapEvents`.",
            initial = "<p>This paragraph is the initial content. Select a word and try the toolbar: the editor " +
                "is headless, so what you see is the browser rendering the document Tiptap keeps.</p>" +
                "<p>Type <code>**markdown**</code> shortcuts too — StarterKit installs the input rules.</p>",
            linkHref = "https://tiptap.dev",
            labels = listOf(
                "Bold", "Italic", "Underline", "Strike", "Code", "Heading 1", "Heading 2", "Paragraph",
                "Bullet list", "Ordered list", "Blockquote", "Code block", "Link", "Undo", "Redo", "Clear",
            ),
        )
        private val editorChinese: EditorTexts = EditorTexts(
            i18nLang = Langs.ZH_HANS,
            title = "编辑器",
            summary = "真实 Tiptap core 与 StarterKit，外面是一条有类型的命令链：工具栏格式化文本，文档保持无头，" +
                "下面那段 HTML 才是唯一产物。",
            toolbarHeading = "格式化",
            htmlHeading = "文档的 HTML",
            statusLabel = "词数 / 字符数",
            emptyHtml = "文档的 HTML 会显示在这里。",
            hint = "页面上的操作全走封装：`createEditor`、`editorOptions`、`starterKit`、命令链、" +
                "`getHTML` / `getText`，以及 `TiptapEvents`。",
            initial = "<p>这一段就是初始内容。选中一个词再点工具栏试试：编辑器是无头的，你看到的是浏览器在渲染 " +
                "Tiptap 持有的文档。</p><p>也可以直接敲 <code>**markdown**</code> 快捷键 —— StarterKit 已经装好了 " +
                "输入规则。</p>",
            linkHref = "https://tiptap.dev",
            labels = listOf(
                "加粗", "斜体", "下划线", "删除线", "行内代码", "一级标题", "二级标题", "正文",
                "无序列表", "有序列表", "引用", "代码块", "链接", "撤销", "重做", "清空",
            ),
        )
        private val editorTexts: Translations<EditorTexts> = Translations(editorEnglish, editorChinese)
        private val ACTIONS: List<Action> = listOf(
            Action("bold", "bold") { editor, _ -> editor.chain().focus().toggleBold().run() },
            Action("italic", "italic") { editor, _ -> editor.chain().focus().toggleItalic().run() },
            Action("underline", "underline") { editor, _ -> editor.chain().focus().toggleUnderline().run() },
            Action("strike", "strike") { editor, _ -> editor.chain().focus().toggleStrike().run() },
            Action("code", "code") { editor, _ -> editor.chain().focus().toggleCode().run() },
            Action("h1", null) { editor, _ -> editor.chain().focus().setHeading(HeadingAttributes(1.0)).run() },
            Action("h2", null) { editor, _ -> editor.chain().focus().setHeading(HeadingAttributes(2.0)).run() },
            Action("paragraph", null) { editor, _ -> editor.chain().focus().setParagraph().run() },
            Action("bullet", null) { editor, _ -> editor.chain().focus().toggleBulletList().run() },
            Action("ordered", null) { editor, _ -> editor.chain().focus().toggleOrderedList().run() },
            Action("quote", null) { editor, _ -> editor.chain().focus().toggleBlockquote().run() },
            Action("codeblock", null) { editor, _ -> editor.chain().focus().toggleCodeBlock().run() },
            Action("link", null) { editor, texts -> editor.chain().focus().selectAll().setLink(LinkAttributes(texts.linkHref)).run() },
            Action("undo", null) { editor, _ -> editor.chain().focus().undo().run() },
            Action("redo", null) { editor, _ -> editor.chain().focus().redo().run() },
            Action("clear", null) { editor, _ -> editor.chain().focus().clearContent(true).run() },
        )
    }
}
