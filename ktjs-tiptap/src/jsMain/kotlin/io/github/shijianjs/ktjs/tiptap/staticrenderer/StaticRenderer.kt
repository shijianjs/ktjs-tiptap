package io.github.shijianjs.ktjs.tiptap.staticrenderer

import io.github.shijianjs.ktjs.tiptap.TiptapExtension
import js.objects.unsafeJso
import kotlin.js.JsAny
import kotlin.js.JsName

/** The `@tiptap/static-renderer/pm/html-string` module. */
@JsModule("@tiptap/static-renderer/pm/html-string")
external object StaticHtmlModule {
    /** Renders a ProseMirror node or Tiptap JSON document to an HTML string. */
    @JsName("renderToHTMLString")
    val renderToHTMLStringFn: (StaticHtmlRenderOptions) -> String
}

/** The `@tiptap/static-renderer/pm/markdown` module. */
@JsModule("@tiptap/static-renderer/pm/markdown")
external object StaticMarkdownModule {
    /** Renders a ProseMirror node or Tiptap JSON document to markdown. */
    @JsName("renderToMarkdown")
    val renderToMarkdownFn: (StaticMarkdownRenderOptions) -> String
}

/** Options for static HTML rendering, upstream `renderToHTMLString`'s argument. */
external interface StaticHtmlRenderOptions {
    /** The ProseMirror node or Tiptap JSON document. */
    var content: JsAny?

    /** The extensions that define the schema and `renderHTML`. */
    var extensions: Array<TiptapExtension>?

    /** Static editor options that affect the output (currently `textDirection`). */
    var staticEditorOptions: StaticEditorOptions?

    /** Renderer overrides. */
    var options: JsAny?
}

/** Builds [StaticHtmlRenderOptions]. */
inline fun staticHtmlRenderOptions(block: StaticHtmlRenderOptions.() -> Unit): StaticHtmlRenderOptions =
    unsafeJso(block)

/** Static editor-level options, upstream `StaticEditorOptions`. */
external interface StaticEditorOptions {
    /** The default text direction. */
    var textDirection: String?
}

/** Builds [StaticEditorOptions]. */
inline fun staticEditorOptions(block: StaticEditorOptions.() -> Unit): StaticEditorOptions = unsafeJso(block)

/** Options for static markdown rendering, upstream `renderToMarkdown`'s argument. */
external interface StaticMarkdownRenderOptions {
    /** The ProseMirror node or Tiptap JSON document. */
    var content: JsAny?

    /** The extensions that define the schema and `renderHTML`. */
    var extensions: Array<TiptapExtension>?

    /** Static editor options that affect the output. */
    var staticEditorOptions: StaticEditorOptions?

    /** Renderer overrides. */
    var options: JsAny?
}

/** Builds [StaticMarkdownRenderOptions]. */
inline fun staticMarkdownRenderOptions(block: StaticMarkdownRenderOptions.() -> Unit): StaticMarkdownRenderOptions =
    unsafeJso(block)

/**
 * Renders [content] (a ProseMirror node or Tiptap JSON document) to HTML using [extensions].
 *
 * This is the server-side / non-DOM counterpart of `editor.getHTML()`.
 */
fun renderToHTMLString(
    content: JsAny,
    extensions: Array<TiptapExtension>,
    staticEditorOptions: StaticEditorOptions? = null,
): String =
    StaticHtmlModule.renderToHTMLStringFn(
        staticHtmlRenderOptions {
            this.content = content
            this.extensions = extensions
            this.staticEditorOptions = staticEditorOptions
        },
    )

/** Renders [content] to markdown using [extensions]. */
fun renderToMarkdown(
    content: JsAny,
    extensions: Array<TiptapExtension>,
    staticEditorOptions: StaticEditorOptions? = null,
): String =
    StaticMarkdownModule.renderToMarkdownFn(
        staticMarkdownRenderOptions {
            this.content = content
            this.extensions = extensions
            this.staticEditorOptions = staticEditorOptions
        },
    )
