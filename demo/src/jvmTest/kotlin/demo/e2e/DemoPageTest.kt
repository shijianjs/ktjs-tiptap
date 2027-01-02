package demo.e2e

import com.microsoft.playwright.Page
import com.microsoft.playwright.junit.UsePlaywright
import com.microsoft.playwright.options.WaitUntilState
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue
import org.junitpioneer.jupiter.RetryingTest

/**
 * Checks the editor page against the official Simple Editor demo it translates: the sample document,
 * the toolbar groups and menus, the formatting commands, the link popover, the theme toggle and the
 * language switch.
 *
 * The shell and the page live in shadow roots; Playwright's CSS pierces shadow boundaries.
 */
@UsePlaywright(DemoOptions::class)
class DemoPageTest {
    @RetryingTest(maxAttempts = 2)
    fun `page renders the shell, the logo and an overview`(page: Page) {
        openPage(page)

        assertTrue(page.title().contains("ktjs-tiptap"), "title: ${page.title()}")
        assertTrue(page.locator("img.layout__logo").isVisible(), "the shell shows the project logo")
        assertEquals("Overview", page.locator("tiptap-overview-page h1").textContent())
        assertTrue(
            page.locator("vaadin-side-nav-item[data-route='editor']").isVisible(),
            "the sidebar lists the editor route",
        )
    }

    @RetryingTest(maxAttempts = 2)
    fun `the editor mounts the official sample document`(page: Page) {
        openPage(page)
        goTo(page, "editor")

        assertEquals(1, page.locator("[data-canvas] .tiptap").count(), "Tiptap mounts its editable element")
        val content = page.locator("[data-canvas] .tiptap")
        val text = content.textContent() ?: ""
        assertTrue(text.contains("The open-source core"), "the opening blockquote is in the sample: ${text.take(80)}")
        assertTrue(text.contains("Getting started"), "the first heading is in the sample")
        assertTrue(text.contains("Welcome to the Simple Editor template"), "the getting-started paragraph is in the sample")
        assertTrue(text.contains("npx @tiptap/cli init"), "the CLI code block is in the sample")
        assertTrue(text.contains("Make it your own"), "the closing section is in the sample")

        assertEquals("Getting started", page.locator("[data-canvas] .tiptap h1").first().textContent())
        assertEquals(2, page.locator("[data-canvas] .tiptap h2").count(), "Features and Make it your own")
        assertEquals(2, page.locator("[data-canvas] .tiptap blockquote").count(), "both blockquotes render")
        assertEquals(2, page.locator("[data-canvas] .tiptap mark").count(), "both highlights render")
        assertEquals(
            "https://tiptap.dev/docs/ui-components/templates/simple-editor",
            page.locator("[data-canvas] .tiptap a").first().getAttribute("href"),
            "the sample link keeps its URL",
        )
        assertEquals(2, page.locator("[data-canvas] .tiptap ul[data-type='taskList'] li").count(), "the task list has two items")
        assertTrue(
            page.locator("[data-canvas] .tiptap ul[data-type='taskList'] input").first().evaluate("el => el.checked") == true,
            "the first task is checked",
        )

        val image = page.locator("[data-canvas] .tiptap img")
        assertEquals(1, image.count(), "the placeholder image renders")
        assertTrue(
            image.getAttribute("src")!!.contains("images/tiptap-ui-placeholder-image.jpg"),
            "the image is the local copy of the official placeholder",
        )
        val width = (image.evaluate("el => el.decode().then(() => el.naturalWidth)") as? Number)?.toInt() ?: 0
        assertTrue(width > 0, "the image finished loading (natural width $width)")

        assertEquals(19, page.locator(".tt-toolbar [data-action]").count(), "the toolbar has all its buttons")
        assertTrue(page.locator(".tt-toolbar [data-action='bold'] svg").count() == 1, "toolbar buttons carry their SVG icon")
    }

    @RetryingTest(maxAttempts = 2)
    fun `the toolbar formats selected text`(page: Page) {
        openPage(page)
        goTo(page, "editor")
        replaceDocument(page, "Hello world")

        selectAll(page)
        page.locator("[data-action=bold]").click()
        assertEquals("Hello world", page.locator("[data-canvas] .tiptap strong").textContent(), "bold wrapped the text")
        assertEquals(
            "true",
            page.locator("[data-action=bold]").getAttribute("aria-pressed"),
            "the bold button reflects the active mark",
        )

        selectAll(page)
        page.locator("[data-action=bold]").click()
        page.locator("[data-action=italic]").click()
        assertEquals("Hello world", page.locator("[data-canvas] .tiptap em").textContent(), "italic wrapped the text")

        selectAll(page)
        page.locator("[data-action=underline]").click()
        assertTrue(page.locator("[data-canvas] .tiptap u").count() >= 1, "underline renders <u>")

        selectAll(page)
        page.locator("[data-action=highlight]").click()
        assertTrue(page.locator("[data-canvas] .tiptap mark").count() >= 1, "highlight renders <mark>")

        selectAll(page)
        page.locator("[data-action=superscript]").click()
        assertTrue(page.locator("[data-canvas] .tiptap sup").count() >= 1, "superscript renders <sup>")
    }

    @RetryingTest(maxAttempts = 2)
    fun `heading and list menus change the block type`(page: Page) {
        openPage(page)
        goTo(page, "editor")
        replaceDocument(page, "Hello world")
        selectAll(page)

        page.locator("[data-menu=heading]").click()
        page.locator("[data-action=h2]:visible").click()
        assertEquals("Hello world", page.locator("[data-canvas] .tiptap h2").textContent(), "the block became a heading")

        selectAll(page)
        page.locator("[data-menu=heading]").click()
        page.locator("[data-action=paragraph]:visible").click()
        assertTrue(page.locator("[data-canvas] .tiptap p").count() >= 1, "the block is a paragraph again")

        selectAll(page)
        page.locator("[data-menu=list]").click()
        page.locator("[data-action=bullet]:visible").click()
        assertEquals(1, page.locator("[data-canvas] .tiptap ul:not([data-type='taskList'])").count(), "a bullet list was created")

        selectAll(page)
        page.locator("[data-menu=list]").click()
        page.locator("[data-action=task]:visible").click()
        assertEquals(1, page.locator("[data-canvas] .tiptap ul[data-type='taskList']").count(), "a task list was created")
    }

    @RetryingTest(maxAttempts = 2)
    fun `alignment buttons set text alignment and undo restores it`(page: Page) {
        openPage(page)
        goTo(page, "editor")
        replaceDocument(page, "Hello world")
        selectAll(page)

        page.locator("[data-action=alignCenter]").click()
        assertTrue(
            (page.locator("[data-canvas] .tiptap p").first().getAttribute("style") ?: "").contains("text-align: center"),
            "the paragraph is centred",
        )

        selectAll(page)
        page.locator("[data-action=undo]").click()
        val style = page.locator("[data-canvas] .tiptap p").first().getAttribute("style") ?: ""
        assertFalse(style.contains("text-align: center"), "undo removed the alignment: $style")
    }

    @RetryingTest(maxAttempts = 2)
    fun `the link popover applies a link`(page: Page) {
        openPage(page)
        goTo(page, "editor")
        replaceDocument(page, "Tiptap")
        selectAll(page)

        page.locator("[data-action=link]").click()
        page.locator("[data-action=link-input] input").fill("https://tiptap.dev")
        page.locator("[data-action=link-apply]").click()

        val link = page.locator("[data-canvas] .tiptap a")
        assertEquals("https://tiptap.dev", link.getAttribute("href"), "the link was applied")
        assertEquals("Tiptap", link.textContent())
        assertEquals("true", page.locator("[data-action=link]").getAttribute("aria-pressed"), "the link button is active")
    }

    @RetryingTest(maxAttempts = 2)
    fun `the theme button toggles the editor dark mode`(page: Page) {
        openPage(page)
        goTo(page, "editor")

        val card = page.locator(".tt-editor-card")
        assertFalse(card.evaluate("el => el.classList.contains('dark')") == true, "the editor starts light")
        page.locator("[data-action=theme]").click()
        assertTrue(card.evaluate("el => el.classList.contains('dark')") == true, "dark mode is applied to the card")
        page.locator("[data-action=theme]").click()
        assertFalse(card.evaluate("el => el.classList.contains('dark')") == true, "clicking again returns to light")
    }

    @RetryingTest(maxAttempts = 2)
    fun `the language switch relabels the toolbar without losing the document`(page: Page) {
        openPage(page)
        goTo(page, "editor")

        page.locator("[data-menu='lang']").first().click()
        page.locator("[data-action='lang:zh-Hans']").click()

        assertEquals("zh-Hans", page.locator("html").getAttribute("lang"))
        assertEquals("编辑器", page.locator("vaadin-side-nav-item[data-route='editor']").textContent())
        assertEquals("加粗", page.locator("[data-action=bold]").getAttribute("aria-label"))
        assertEquals(
            "标题",
            page.locator("[data-menu=heading]").getAttribute("aria-label"),
            "the heading menu is relabelled",
        )
        assertTrue(
            (page.locator("[data-canvas]").textContent() ?: "").contains("开源核心"),
            "the sample document switches to the Chinese translation",
        )
        assertTrue(
            (page.locator("[data-canvas]").textContent() ?: "").contains("快速开始"),
            "the Chinese sample keeps the structure",
        )
    }

    @RetryingTest(maxAttempts = 2)
    fun `page logs no console errors or failed requests`(page: Page) {
        val consoleErrors = mutableListOf<String>()
        val failedRequests = mutableListOf<String>()
        page.onConsoleMessage { message -> if (message.type() == "error") consoleErrors += message.text() }
        page.onRequestFailed { request -> failedRequests += "${request.url()} ${request.failure()}" }

        openPage(page)
        goTo(page, "editor")
        page.locator("[data-canvas] .tiptap blockquote p").first().click()
        page.locator("[data-action=bold]").click()

        assertTrue(consoleErrors.isEmpty(), "console errors: $consoleErrors")
        assertTrue(failedRequests.isEmpty(), "failed requests: $failedRequests")
    }

    private fun goTo(page: Page, route: String) {
        page.locator("vaadin-side-nav-item[data-route='$route']").click()
        page.waitForSelector("tiptap-$route-page h1")
        page.waitForSelector(".tt-editor-card [data-canvas] .tiptap", Page.WaitForSelectorOptions().setTimeout(20_000.0))
    }

    private fun openPage(page: Page) {
        page.navigate("/", Page.NavigateOptions().setWaitUntil(WaitUntilState.NETWORKIDLE))
    }

    private fun selectAll(page: Page) {
        page.locator("[data-canvas] .tiptap p").first().click()
        page.keyboard().press("Control+a")
    }

    /** Clears the sample document and types [text], leaving the caret at the end. */
    private fun replaceDocument(page: Page, text: String) {
        page.locator("[data-canvas] .tiptap p").first().click()
        page.keyboard().press("Control+a")
        page.keyboard().press("Backspace")
        page.keyboard().type(text)
    }
}
