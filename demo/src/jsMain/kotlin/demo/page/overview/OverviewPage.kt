package demo.page.overview

import io.github.shijianjs.ktjs.demo.page.DemoPage
import io.github.shijianjs.ktjs.demo.page.Row
import io.github.shijianjs.ktjs.demo.page.SectionBlock
import io.github.shijianjs.ktjs.demo.page.ink
import io.github.shijianjs.ktjs.demo.page.opensInNewTab
import io.github.shijianjs.ktjs.dom.element.invoke
import io.github.shijianjs.ktjs.dom.element.unaryPlus
import io.github.shijianjs.ktjs.dom.i18n.Langs
import io.github.shijianjs.ktjs.dom.i18n.Translations
import io.github.shijianjs.ktjs.dom.i18n.invoke
import web.html.HtmlTagName
import demo.SiteMenu

/**
 * Landing page: what the library wraps, how it is consumed, where the reference lives.
 *
 * The sections are plain blocks, not components: they have nothing to swap at run time, so a
 * component per section would only add indirection.
 */
internal class OverviewPage : DemoPage() {

    init {
        addLink(overviewTexts.bind(HtmlTagName.a { textContent = ""; href = SiteMenu.DOCS_URL; opensInNewTab() }) { textContent = it.docsLink })
        addLink(overviewTexts.bind(HtmlTagName.a { textContent = ""; href = SiteMenu.API_URL; opensInNewTab() }) { textContent = it.apiLink })
        addLink(overviewTexts.bind(HtmlTagName.a { textContent = ""; href = SiteMenu.SOURCE_URL; opensInNewTab() }) { textContent = it.sourceLink })

        val purpose = SectionBlock.NAME { show() }
        overviewTexts.bind(purpose.heading) { textContent = it.purposeHeading }
        val bullets = HtmlTagName.ul {
            List(3) { index -> overviewTexts.bind(+HtmlTagName.li()) { textContent = it.bullets.getOrNull(index).orEmpty() } }
        }
        purpose.body.append(overviewTexts.bind(HtmlTagName.p()) { textContent = it.body }, bullets)

        val headless = SectionBlock.NAME { show() }
        overviewTexts.bind(headless.heading) { textContent = it.headlessHeading }
        headless.body.append(
            overviewTexts.bind(HtmlTagName.p()) { textContent = it.headlessBody },
            Row.NAME { add(HtmlTagName.code { ink(); textContent = "createEditor(editorOptions { element = host; extensions = arrayOf(starterKit()) })" }) },
        )

        val next = SectionBlock.NAME { show() }
        overviewTexts.bind(next.heading) { textContent = it.nextHeading }
        next.body.append(overviewTexts.bind(HtmlTagName.p()) { textContent = it.nextBody })

        body.append(purpose.root, headless.root, next.root)
        overviewTexts {
            val copy = it
            setTitle(copy.title)
            setSummary(copy.summary)
        }
    }

    companion object : OverviewPageDefaultReference() {

        private val overviewEnglish: OverviewTexts = OverviewTexts(
            i18nLang = Langs.EN,
            title = "Overview",
            summary = "A Kotlin/JS wrapper for Tiptap core and StarterKit: a typed options object, a typed " +
                "command chain, and the document as HTML or text.",
            docsLink = "Documentation",
            sourceLink = "Source repository",
            apiLink = "API reference",
            purposeHeading = "What it wraps",
            body = "Tiptap keeps a headless ProseMirror document: it owns the state and you own the rendering. " +
                "In JavaScript the options object, the extension list and the command chain all live in " +
                "untyped literals; the wrapper declares them, so `editorOptions { element = host; … }` is " +
                "checked, `setHeading(HeadingAttributes(1.0))` takes a number, and `TiptapEvents` is a list " +
                "of constants instead of string literals.",
            bullets = listOf(
                "createEditor(editorOptions { … }) — the editor over one element, StarterKit included.",
                "editor.chain().focus()…run() — every toolbar button is one chain.",
                "editor.getHTML() / getText() / isActiveNode(mark) — the document, read back.",
            ),
            headlessHeading = "Headless by design",
            headlessBody = "The editor does not draw its own chrome: the page supplies the toolbar and the " +
                "canvas, and the document renders through the browser. The editor page translates the official " +
                "tiptap.dev Simple Editor demo — the same sample document, toolbar groups and light/dark card — " +
                "using the wrapper and its extension packages.",
            nextHeading = "Reading order",
            nextBody = "The overview, then the editor: try the toolbar groups and menus on the official sample " +
                "document, or type your own text and format it.",
        )
        private val overviewChinese: OverviewTexts = OverviewTexts(
            i18nLang = Langs.ZH_HANS,
            title = "概览",
            summary = "Tiptap core 与 StarterKit 的 Kotlin/JS 封装：选项对象有类型、命令链有类型，文档可以取回 HTML 或纯文本。",
            docsLink = "使用文档",
            sourceLink = "源码仓库",
            apiLink = "API 文档",
            purposeHeading = "它封装了什么",
            body = "Tiptap 持有一份无头的 ProseMirror 文档：它管状态，界面归你。在 JavaScript 里选项对象、扩展列表、" +
                "命令链全是没有类型的字面量；封装把它们声明出来：`editorOptions { element = host; … }` 会被检查，" +
                "`setHeading(HeadingAttributes(1.0))` 收的是数字，`TiptapEvents` 是一组常量而不是字符串字面量。",
            bullets = listOf(
                "createEditor(editorOptions { … }) —— 一个元素上的编辑器，StarterKit 已装好。",
                "editor.chain().focus()…run() —— 每个工具栏按钮就是一条链。",
                "editor.getHTML() / getText() / isActiveNode(mark) —— 把文档读回来。",
            ),
            headlessHeading = "天生无头",
            headlessBody = "编辑器不画自己的界面：工具栏与画布都由页面提供，文档由浏览器渲染。编辑页直接复刻 " +
                "tiptap.dev 官网的 Simple Editor 示例——同一份示例文档、同一组工具栏与明暗卡片——由 wrapper 与扩展包实现。",
            nextHeading = "建议顺序",
            nextBody = "先看概览，再看编辑器：在官方示例文档上试试工具栏与菜单，也可以敲自己的文字再格式化。",
        )
        private val overviewTexts: Translations<OverviewTexts> = Translations(overviewEnglish, overviewChinese)
    }
}
