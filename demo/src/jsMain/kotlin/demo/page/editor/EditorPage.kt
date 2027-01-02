package demo.page.editor

import demo.dataActiveAttr
import io.github.shijianjs.ktjs.demo.marker.dataActionAttr
import io.github.shijianjs.ktjs.demo.marker.dataCanvasAttr
import io.github.shijianjs.ktjs.demo.marker.dataMenuAttr
import io.github.shijianjs.ktjs.demo.page.DemoPage
import io.github.shijianjs.ktjs.dom.element.hidden
import io.github.shijianjs.ktjs.dom.element.invoke
import io.github.shijianjs.ktjs.dom.i18n.Langs
import io.github.shijianjs.ktjs.dom.i18n.Translations
import io.github.shijianjs.ktjs.dom.i18n.invoke
import io.github.shijianjs.ktjs.tiptap.Editor
import io.github.shijianjs.ktjs.tiptap.createEditor
import io.github.shijianjs.ktjs.tiptap.core.HeadingAttributes
import io.github.shijianjs.ktjs.tiptap.core.editorOptions
import io.github.shijianjs.ktjs.tiptap.core.linkAttributes
import io.github.shijianjs.ktjs.tiptap.core.linkOptions
import io.github.shijianjs.ktjs.tiptap.core.linkOptionsRaw
import io.github.shijianjs.ktjs.tiptap.core.starterKit
import io.github.shijianjs.ktjs.tiptap.core.starterKitOptions
import io.github.shijianjs.ktjs.tiptap.extensions.HighlightAttributes
import io.github.shijianjs.ktjs.tiptap.extensions.SetImageOptions
import io.github.shijianjs.ktjs.tiptap.extensions.highlight
import io.github.shijianjs.ktjs.tiptap.extensions.highlightOptions
import io.github.shijianjs.ktjs.tiptap.extensions.image
import io.github.shijianjs.ktjs.tiptap.extensions.selection
import io.github.shijianjs.ktjs.tiptap.extensions.subscript
import io.github.shijianjs.ktjs.tiptap.extensions.superscript
import io.github.shijianjs.ktjs.tiptap.extensions.taskItem
import io.github.shijianjs.ktjs.tiptap.extensions.taskItemOptions
import io.github.shijianjs.ktjs.tiptap.extensions.taskList
import io.github.shijianjs.ktjs.tiptap.extensions.textAlign
import io.github.shijianjs.ktjs.tiptap.extensions.textAlignOptions
import io.github.shijianjs.ktjs.tiptap.extensions.typography
import io.github.shijianjs.ktjs.tiptap.pm.editorProps
import io.github.shijianjs.ktjs.vaadin.VaadinTagName
import io.github.shijianjs.ktjs.vaadin.button.ButtonElement
import io.github.shijianjs.ktjs.vaadin.button.ButtonSlots
import io.github.shijianjs.ktjs.vaadin.button.ButtonVariants
import io.github.shijianjs.ktjs.vaadin.menubar.HTMLElementOrString
import io.github.shijianjs.ktjs.vaadin.menubar.MenuBarElement
import io.github.shijianjs.ktjs.vaadin.menubar.MenuBarEvents
import io.github.shijianjs.ktjs.vaadin.menubar.MenuBarItem
import io.github.shijianjs.ktjs.vaadin.menubar.MenuBarVariants
import io.github.shijianjs.ktjs.vaadin.menubar.SubMenuItem
import io.github.shijianjs.ktjs.vaadin.menubar.componentElement
import io.github.shijianjs.ktjs.vaadin.themablemixin.addTheme
import js.objects.unsafeJso
import kotlin.js.JsAny
import web.animations.requestAnimationFrame
import web.aria.AriaPressed
import web.aria.`false`
import web.aria.`true`
import web.cssom.ClassName
import web.dom.clickEvent
import web.events.addEventHandler
import web.events.addHandler
import web.html.HTMLInputElement
import web.html.HTMLElement
import web.html.HtmlTagName
import web.html.InputType
import web.html.changeEvent
import web.html.file

/**
 * The editor page: a translation of the official tiptap.dev homepage Simple Editor demo.
 *
 * The toolbar, the sample document and the light/dark theme follow the official template. The
 * document is [OFFICIAL_CONTENT] rendered as-is; the only edit is the image URL, which points at
 * the local copy of the template's placeholder image so the demo works offline.
 */
internal class EditorPage : DemoPage() {
    private var editor: Editor? = null

    /** Which language's sample document the editor is currently showing. */
    private var sampleTexts: EditorTexts? = null

    private val card: HTMLElement = HtmlTagName.div { classList.add(ClassName("tt-editor-card")) }
    private val toolbar: HTMLElement = HtmlTagName.div { classList.add(ClassName("tt-toolbar")) }
    private val canvas: HTMLElement = HtmlTagName.div {
        dataCanvasAttr.value = true
        classList.add(ClassName("tt-canvas"))
    }

    private var linkBarOpen = false
    private val linkBar: HTMLElement = HtmlTagName.div {
        classList.add(ClassName("tt-linkbar"))
        hidden = hidden(true)
    }
    private val linkField = VaadinTagName.textField {
        classList.add(ClassName("tt-linkfield"))
        dataActionAttr.value = "link-input"
    }
    private val linkApply = VaadinTagName.button {
        dataActionAttr.value = "link-apply"
        addTheme(ButtonVariants.tertiary, ButtonVariants.small)
        clickEvent.addHandler { applyLink() }
    }
    private val linkRemove = VaadinTagName.button {
        dataActionAttr.value = "link-remove"
        addTheme(ButtonVariants.tertiary, ButtonVariants.small)
        clickEvent.addHandler {
            editor?.chain()?.focus()?.unsetLink()?.run()
            linkBarOpen = false
            linkBar.hidden = hidden(true)
            refresh()
        }
    }

    private val fileInput: HTMLInputElement = HtmlTagName.input {
        classList.add(ClassName("tt-file"))
        type = InputType.Companion.file
        accept = "image/*"
    }

    /** Toolbar buttons whose active state or disabled state follows the editor. */
    private val toggleButtons = mutableMapOf<String, ButtonElement>()
    private val disabledChecks = mutableMapOf<String, (Editor) -> Boolean>()

    /** Every toolbar button's command, keyed by its `data-action`. */
    private val actions: Map<String, (Editor) -> Unit> = mapOf(
        "bold" to { e -> e.chain().focus().toggleBold().run() },
        "italic" to { e -> e.chain().focus().toggleItalic().run() },
        "strike" to { e -> e.chain().focus().toggleStrike().run() },
        "code" to { e -> e.chain().focus().toggleCode().run() },
        "underline" to { e -> e.chain().focus().toggleUnderline().run() },
        "highlight" to { e -> e.chain().focus().toggleHighlight(YELLOW).run() },
        "superscript" to { e -> e.chain().focus().toggleSuperscript().run() },
        "subscript" to { e -> e.chain().focus().toggleSubscript().run() },
        "blockquote" to { e -> e.chain().focus().toggleBlockquote().run() },
        "codeBlock" to { e -> e.chain().focus().toggleCodeBlock().run() },
        "bullet" to { e -> e.chain().focus().toggleBulletList().run() },
        "ordered" to { e -> e.chain().focus().toggleOrderedList().run() },
        "task" to { e -> e.chain().focus().toggleTaskList().run() },
        "paragraph" to { e -> e.chain().focus().setParagraph().run() },
        "h1" to { e -> e.chain().focus().setHeading(HeadingAttributes(1.0)).run() },
        "h2" to { e -> e.chain().focus().setHeading(HeadingAttributes(2.0)).run() },
        "h3" to { e -> e.chain().focus().setHeading(HeadingAttributes(3.0)).run() },
        "h4" to { e -> e.chain().focus().setHeading(HeadingAttributes(4.0)).run() },
        "alignLeft" to { e -> e.chain().focus().setTextAlign("left").run() },
        "alignCenter" to { e -> e.chain().focus().setTextAlign("center").run() },
        "alignRight" to { e -> e.chain().focus().setTextAlign("right").run() },
        "alignJustify" to { e -> e.chain().focus().setTextAlign("justify").run() },
        "undo" to { e -> e.chain().focus().undo().run() },
        "redo" to { e -> e.chain().focus().redo().run() },
    )

    private val activeChecks: Map<String, (Editor) -> Boolean> = mapOf(
        "bold" to { e -> e.isActiveNode("bold") },
        "italic" to { e -> e.isActiveNode("italic") },
        "strike" to { e -> e.isActiveNode("strike") },
        "code" to { e -> e.isActiveNode("code") },
        "underline" to { e -> e.isActiveNode("underline") },
        "highlight" to { e -> e.isActiveNode("highlight") },
        "link" to { e -> e.isActiveNode("link") },
        "superscript" to { e -> e.isActiveNode("superscript") },
        "subscript" to { e -> e.isActiveNode("subscript") },
        "blockquote" to { e -> e.isActiveNode("blockquote") },
        "codeBlock" to { e -> e.isActiveNode("codeBlock") },
        "bullet" to { e -> e.isActiveNode("bulletList") },
        "ordered" to { e -> e.isActiveNode("orderedList") },
        "task" to { e -> e.isActiveNode("taskList") },
        "alignLeft" to { e -> isAlignActive(e, "left") },
        "alignCenter" to { e -> isAlignActive(e, "center") },
        "alignRight" to { e -> isAlignActive(e, "right") },
        "alignJustify" to { e -> isAlignActive(e, "justify") },
    )

    private val linkButton: ButtonElement = toolButton("link", "link") { toggleLinkBar() }
    private val imageButton: ButtonElement = toolButton("image", "imagePlus") { fileInput.click() }
    private val themeButton: ButtonElement = toolButton("theme", "moonStar") { toggleTheme() }

    private val headingMenu: MenuBarElement = VaadinTagName.menuBar {
        addTheme(MenuBarVariants.tertiary)
    }

    private val listMenu: MenuBarElement = VaadinTagName.menuBar {
        addTheme(MenuBarVariants.tertiary)
    }

    init {
        addLinkedSheet("tt/editor.css")
        card.append(toolbar, linkBar, fileInput, HtmlTagName.div { classList.add(ClassName("tt-content")); append(canvas) })

        toggleButtons["link"] = linkButton
        buildToolbar()
        buildMenus()
        buildLinkBar()
        editorTexts.bind(linkButton) { ariaLabel = it.link }
        editorTexts.bind(imageButton) { ariaLabel = it.image }
        editorTexts.bind(themeButton) { ariaLabel = it.theme }
        fileInput.changeEvent.addHandler {
            val url = firstFileUrl(fileInput)
            if (url != null) {
                editor?.chain()?.focus()?.setImage(SetImageOptions(url))?.run()
                refresh()
            }
            fileInput.value = ""
        }

        body.append(card)
        createOnceMounted()

        editorTexts {
            val copy = it
            setTitle(copy.title)
            setSummary(copy.summary)
            rebuildMenus(copy)
            updateSample(copy)
        }
    }

    private fun buildToolbar() {
        fun add(vararg elements: HTMLElement) = toolbar.append(*elements)

        add(
            button("undo", "undo", { it.undo }, disabled = { e -> !e.can().undo() }),
            button("redo", "redo", { it.redo }, disabled = { e -> !e.can().redo() }),
            separator(),
            headingMenu,
            listMenu,
            separator(),
            button("blockquote", "blockquote", { it.blockquote }),
            button("codeBlock", "codeBlock", { it.codeBlock }),
            separator(),
            button("bold", "bold", { it.bold }),
            button("italic", "italic", { it.italic }),
            button("strike", "strike", { it.strike }),
            button("code", "code", { it.code }),
            button("underline", "underline", { it.underline }),
            button("highlight", "highlighter", { it.highlight }),
            linkButton,
            separator(),
            button("superscript", "superscript", { it.superscript }),
            button("subscript", "subscript", { it.subscript }),
            separator(),
            button("alignLeft", "alignLeft", { it.alignLeft }),
            button("alignCenter", "alignCenter", { it.alignCenter }),
            button("alignRight", "alignRight", { it.alignRight }),
            button("alignJustify", "alignJustify", { it.alignJustify }),
            separator(),
            imageButton,
            themeButton,
        )
    }

    private fun separator(): HTMLElement = HtmlTagName.span { classList.add(ClassName("tt-sep")) }

    private fun iconButton(id: String, iconName: String, onClick: () -> Unit): ButtonElement =
        VaadinTagName.button {
            dataActionAttr.value = id
            classList.add(ClassName("tt-tool"))
            addTheme(ButtonVariants.tertiary, ButtonVariants.small)
            val icon = TiptapIcons.create(iconName)
            icon.slot = ButtonSlots.prefix
            appendChild(icon)
            clickEvent.addHandler { onClick() }
        }

    private fun toolButton(id: String, iconName: String, onClick: () -> Unit): ButtonElement =
        iconButton(id, iconName, onClick)

    private fun button(
        id: String,
        iconName: String,
        label: (EditorTexts) -> String,
        disabled: ((Editor) -> Boolean)? = null,
    ): ButtonElement {
        val element = iconButton(id, iconName) {
            val target = editor ?: return@iconButton
            actions[id]?.invoke(target)
            refresh()
        }
        toggleButtons[id] = element
        if (disabled != null) disabledChecks[id] = disabled
        editorTexts.bind(element) { ariaLabel = label(it) }
        return element
    }

    private fun buildMenus() {
        headingMenu.addEventHandler(MenuBarEvents.itemSelected) { event ->
            runMenuAction(event.detail.value.componentElement?.dataActionAttr?.value)
        }
        listMenu.addEventHandler(MenuBarEvents.itemSelected) { event ->
            runMenuAction(event.detail.value.componentElement?.dataActionAttr?.value)
        }
    }

    private fun runMenuAction(id: String?) {
        val target = editor ?: return
        val action = id?.let { actions[it] } ?: return
        action(target)
        refresh()
    }

    private fun rebuildMenus(copy: EditorTexts) {
        headingMenu.items = arrayOf(
            menuItem(
                id = "heading",
                icon = "heading",
                label = copy.heading,
                entries = listOf(
                    "paragraph" to copy.paragraph,
                    "h1" to copy.heading1,
                    "h2" to copy.heading2,
                    "h3" to copy.heading3,
                    "h4" to copy.heading4,
                ),
            ),
        )
        listMenu.items = arrayOf(
            menuItem(
                id = "list",
                icon = "list",
                label = copy.list,
                entries = listOf(
                    "bullet" to copy.bulletList,
                    "ordered" to copy.orderedList,
                    "task" to copy.taskList,
                ),
            ),
        )
    }

    private fun menuItem(
        id: String,
        icon: String,
        label: String,
        entries: List<Pair<String, String>>,
    ): MenuBarItem {
        val top = VaadinTagName.menuBarItem {
            dataMenuAttr.value = id
            ariaLabel = label
            appendChild(TiptapIcons.create(icon))
            appendChild(TiptapIcons.create("chevronDown"))
        }
        val children: Array<SubMenuItem> = entries.map { (actionId, text) ->
            val item = VaadinTagName.menuBarItem {
                dataActionAttr.value = actionId
                textContent = text
            }
            unsafeJso<SubMenuItem> {
                component = HTMLElementOrString(item)
            }
        }.toTypedArray()
        return unsafeJso<MenuBarItem> {
            component = HTMLElementOrString(top)
            this.children = children
        }
    }

    private fun buildLinkBar() {
        linkBar.append(linkField, linkApply, linkRemove)
        editorTexts.bind(linkField) { placeholder = it.linkPlaceholder }
        editorTexts.bind(linkApply) { textContent = it.linkApply }
        editorTexts.bind(linkRemove) { textContent = it.linkRemove }
    }

    private fun toggleLinkBar() {
        linkBarOpen = !linkBarOpen
        linkBar.hidden = hidden(!linkBarOpen)
        if (linkBarOpen) {
            currentLinkHref(editor)?.let { linkField.value = it }
            linkField.focus()
        }
    }

    private fun applyLink() {
        val href = linkField.value.trim()
        if (href.isEmpty()) return
        editor?.chain()?.focus()?.setLink(
            linkAttributes {
                this.href = href
                target = "_blank"
                rel = "noopener noreferrer nofollow"
            },
        )?.run()
        linkBarOpen = false
        linkBar.hidden = hidden(true)
        refresh()
    }

    private fun toggleTheme() {
        val dark = card.classList.toggle(ClassName("dark"))
        themeButton.replaceChildren(
            TiptapIcons.create(if (dark) "sun" else "moonStar").also { it.slot = ButtonSlots.prefix },
        )
    }

    private fun refresh() {
        val target = editor ?: return
        toggleButtons.forEach { (id, button) ->
            val check = activeChecks[id]
            if (check != null) {
                val active = check(target)
                button.dataActiveAttr.value = active
                button.ariaPressed = if (active) AriaPressed.`true` else AriaPressed.`false`
            }
            disabledChecks[id]?.let { button.disabled = it(target) }
        }
    }

    /** The sample document in the language of [copy]. */
    private fun sampleContent(copy: EditorTexts): JsAny =
        if (copy.i18nLang == Langs.ZH_HANS) OFFICIAL_CONTENT_ZH else OFFICIAL_CONTENT_EN

    /** Switches the sample document to the language of [copy] once the editor exists. */
    private fun updateSample(copy: EditorTexts) {
        val target = editor ?: return
        if (sampleTexts === copy) return
        sampleTexts = copy
        target.chain().setContent(sampleContent(copy)).run()
        linkBarOpen = false
        linkBar.hidden = hidden(true)
        refresh()
    }

    private fun createOnceMounted() {
        if (editor != null) return
        if (!canvas.isConnected) {
            requestAnimationFrame { _ -> createOnceMounted() }
            return
        }
        val copy = editorTexts.current
        sampleTexts = copy
        editor = createEditor(
            editorOptions {
                element = canvas
                content = sampleContent(copy)
                extensions = arrayOf(
                    starterKit(
                        starterKitOptions {
                            link = linkOptionsRaw(
                                linkOptions {
                                    openOnClick = false
                                    enableClickSelection = true
                                },
                            )
                        },
                    ),
                    textAlign(textAlignOptions { types = arrayOf("heading", "paragraph") }),
                    taskList(),
                    taskItem(taskItemOptions { nested = true }),
                    highlight(highlightOptions { multicolor = true }),
                    image(),
                    typography(),
                    superscript(),
                    subscript(),
                    selection(),
                )
                editorProps = editorProps {
                    attributes = js("""({
                        class: "simple-editor",
                        autocomplete: "off",
                        autocorrect: "off",
                        autocapitalize: "off",
                        "aria-label": "Main content area, start typing to enter text."
                    })""")
                }
                onUpdate = { refresh() }
                onSelectionUpdate = { refresh() }
                onTransaction = { refresh() }
            },
        )
        refresh()
    }

    companion object : EditorPageDefaultReference() {
        private val YELLOW: HighlightAttributes = HighlightAttributes("var(--tt-color-highlight-yellow)")

        private val editorEnglish: EditorTexts = EditorTexts(
            i18nLang = Langs.EN,
            title = "Editor",
            summary = "A translation of the official tiptap.dev Simple Editor demo: the same sample document, " +
                "toolbar groups and light/dark theme, rendered by the typed Kotlin/JS wrapper.",
            undo = "Undo",
            redo = "Redo",
            heading = "Heading",
            list = "List",
            blockquote = "Blockquote",
            codeBlock = "Code block",
            bold = "Bold",
            italic = "Italic",
            strike = "Strikethrough",
            code = "Inline code",
            underline = "Underline",
            highlight = "Highlight",
            link = "Link",
            superscript = "Superscript",
            subscript = "Subscript",
            alignLeft = "Align left",
            alignCenter = "Align center",
            alignRight = "Align right",
            alignJustify = "Justify",
            image = "Add image",
            theme = "Toggle dark mode",
            paragraph = "Paragraph",
            heading1 = "Heading 1",
            heading2 = "Heading 2",
            heading3 = "Heading 3",
            heading4 = "Heading 4",
            bulletList = "Bullet list",
            orderedList = "Ordered list",
            taskList = "Task list",
            linkPlaceholder = "Paste a link",
            linkApply = "Apply",
            linkRemove = "Remove",
        )
        private val editorChinese: EditorTexts = EditorTexts(
            i18nLang = Langs.ZH_HANS,
            title = "编辑器",
            summary = "直接复刻 tiptap.dev 官网首页的 Simple Editor 示例：同一份示例文档、同一组工具栏与明暗主题，" +
                "由带类型的 Kotlin/JS 封装渲染。",
            undo = "撤销",
            redo = "重做",
            heading = "标题",
            list = "列表",
            blockquote = "引用",
            codeBlock = "代码块",
            bold = "加粗",
            italic = "斜体",
            strike = "删除线",
            code = "行内代码",
            underline = "下划线",
            highlight = "高亮",
            link = "链接",
            superscript = "上标",
            subscript = "下标",
            alignLeft = "左对齐",
            alignCenter = "居中",
            alignRight = "右对齐",
            alignJustify = "两端对齐",
            image = "插入图片",
            theme = "切换暗色",
            paragraph = "正文",
            heading1 = "标题 1",
            heading2 = "标题 2",
            heading3 = "标题 3",
            heading4 = "标题 4",
            bulletList = "无序列表",
            orderedList = "有序列表",
            taskList = "任务列表",
            linkPlaceholder = "粘贴链接",
            linkApply = "应用",
            linkRemove = "移除",
        )
        private val editorTexts: Translations<EditorTexts> = Translations(editorEnglish, editorChinese)
    }
}

private fun isAlignActive(editor: Editor, alignment: String): Boolean =
    currentTextAlign(editor) == alignment

private val currentTextAlign: (Editor) -> String? = js(
    """(editor) => {
        if (editor.isActive('heading')) return editor.getAttributes('heading').textAlign || null;
        if (editor.isActive('paragraph')) return editor.getAttributes('paragraph').textAlign || null;
        return null;
    }""",
)

private val currentLinkHref: (Editor?) -> String? = js(
    "(editor) => { if (!editor) return null; const attrs = editor.getAttributes('link'); return attrs.href || null; }",
)

private val firstFileUrl: (HTMLInputElement) -> String? = js(
    "(input) => input.files && input.files.length > 0 ? URL.createObjectURL(input.files[0]) : null",
)
