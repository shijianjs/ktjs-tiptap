package io.github.shijianjs.ktjs.tiptap.core

import io.github.shijianjs.ktjs.tiptap.TiptapExtension
import io.github.shijianjs.ktjs.tiptap.pm.EditorProps
import io.github.shijianjs.ktjs.tiptap.pm.Transaction
import js.objects.unsafeJso
import kotlin.js.JsAny
import kotlin.js.unsafeCast

/**
 * The options an editor accepts, upstream `EditorOptions`.
 *
 * Built with [editorOptions]. Every field is optional upstream too: an editor with nothing set is
 * legal, it just draws nothing.
 */
external interface EditorOptions {
    /**
     * The element to bind to: the editor appends its own editable element inside it. `null` keeps the
     * editor unmounted, which `mount` can do later.
     */
    var element: web.dom.Element?

    /** The initial content: an HTML string, a JSON document, or a JSON array of documents. */
    var content: JsAny?

    /** The extensions to install; [TiptapExtension] instances. */
    var extensions: Array<TiptapExtension>?

    /** A complete ProseMirror schema specification replacing local node and attribute definitions. */
    var schemaSpec: JsAny?

    /** Whether to inject Tiptap's base CSS into the page. */
    var injectCSS: Boolean?

    /** A CSP nonce for the styles Tiptap injects. */
    var injectNonce: String?

    /** Whether the content can be edited; `false` gives a read-only viewer. */
    var editable: Boolean?

    /** The default text direction: `"ltr"`, `"rtl"`, `"auto"`, or unset. */
    var textDirection: TextDirection?

    /** Where the caret goes on mount: `"start"`, `"end"`, `"all"`, `true`, `false`, or a number. */
    var autofocus: JsAny?

    /** Attributes and handlers handed to the ProseMirror view, upstream `EditorProps`. */
    var editorProps: EditorProps?

    /** How the content is parsed, upstream `ParseOptions`. */
    var parseOptions: ParseOptions?

    /** Options for Tiptap's own core extensions. */
    var coreExtensionOptions: CoreExtensionOptions?

    /** Whether input rules (markdown-style shortcuts) run while typing. */
    var enableInputRules: JsAny?

    /** Whether paste rules run on pasted content. */
    var enablePasteRules: JsAny?

    /**
     * Whether core extensions are enabled: `true` for all, `false` for none, or a record disabling
     * individual ones by name.
     */
    var enableCoreExtensions: JsAny?

    /** Whether to check the initial content and emit `contentError` when it does not fit the schema. */
    var enableContentCheck: Boolean?

    /** Whether to emit `contentError` on invalid content even when [enableContentCheck] is false. */
    var emitContentError: Boolean?

    /** Whether extensions may intercept transaction dispatch. */
    var enableExtensionDispatchTransaction: Boolean?

    /** Called before the editor is constructed. */
    var onBeforeCreate: ((EditorLifecyclePayload) -> Unit)?

    /** Called after the editor is constructed. */
    var onCreate: ((EditorLifecyclePayload) -> Unit)?

    /** Called after the editor is mounted into its element. */
    var onMount: ((EditorLifecyclePayload) -> Unit)?

    /** Called when the editor is unmounted. */
    var onUnmount: ((EditorLifecyclePayload) -> Unit)?

    /** Called on every document change. */
    var onUpdate: ((UpdatePayload) -> Unit)?

    /** Called when the selection moves. */
    var onSelectionUpdate: ((SelectionUpdatePayload) -> Unit)?

    /** Called on every dispatched transaction. */
    var onTransaction: ((TransactionPayload) -> Unit)?

    /** Called when the editor gains focus. */
    var onFocus: ((FocusPayload) -> Unit)?

    /** Called when the editor loses focus. */
    var onBlur: ((BlurPayload) -> Unit)?

    /** Called when the content cannot be parsed against the schema. */
    var onContentError: ((ContentErrorPayload) -> Unit)?

    /** Called before the editor is destroyed. */
    var onDestroy: ((EditorLifecyclePayload) -> Unit)?

    /** Called when content is pasted. */
    var onPaste: ((web.clipboard.ClipboardEvent, io.github.shijianjs.ktjs.tiptap.pm.Slice) -> Unit)?

    /** Called when content is dropped. */
    var onDrop: ((web.dnd.DragEvent, io.github.shijianjs.ktjs.tiptap.pm.Slice, Boolean) -> Unit)?

    /** Called when content is deleted. */
    var onDelete: ((DeletePayload) -> Unit)?
}

/** Builds [EditorOptions], setting only the fields the block assigns. */
inline fun editorOptions(block: EditorOptions.() -> Unit): EditorOptions = unsafeJso(block)

/** A literal text direction, upstream `'ltr' | 'rtl' | 'auto'`. */
sealed external interface TextDirection

/** The known [TextDirection] values. */
object TextDirections {
    /** Left to right. */
    val Ltr: TextDirection = "ltr".unsafeCast<TextDirection>()

    /** Right to left. */
    val Rtl: TextDirection = "rtl".unsafeCast<TextDirection>()

    /** Detected from the content. */
    val Auto: TextDirection = "auto".unsafeCast<TextDirection>()
}

/** Options for the core extensions, upstream `EditorOptions['coreExtensionOptions']`. */
external interface CoreExtensionOptions {
    /** Options for the clipboard text serialiser. */
    var clipboardTextSerializer: ClipboardTextSerializerOptions?

    /** Options for the tabindex core extension. */
    var tabindex: TabindexOptions?

    /** Options for the asynchronous delete extension. */
    var delete: DeleteExtensionOptions?
}

/** Builds [CoreExtensionOptions]. */
inline fun coreExtensionOptions(block: CoreExtensionOptions.() -> Unit): CoreExtensionOptions =
    unsafeJso(block)

/** Clipboard text serialiser options. */
external interface ClipboardTextSerializerOptions {
    /** The string placed between blocks. */
    var blockSeparator: String?
}

/** Builds [ClipboardTextSerializerOptions]. */
inline fun clipboardTextSerializerOptions(block: ClipboardTextSerializerOptions.() -> Unit): ClipboardTextSerializerOptions =
    unsafeJso(block)

/** Tabindex core extension options. */
external interface TabindexOptions {
    /** The `tabindex` value on the editable element. */
    var value: String?
}

/** Builds [TabindexOptions]. */
inline fun tabindexOptions(block: TabindexOptions.() -> Unit): TabindexOptions = unsafeJso(block)

/** Delete core extension options. */
external interface DeleteExtensionOptions {
    /** Whether deletion runs asynchronously. */
    var async: Boolean?

    /** Filters which transactions the delete extension ignores. */
    var filterTransaction: ((Transaction) -> Boolean)?
}

/** Builds [DeleteExtensionOptions]. */
inline fun deleteExtensionOptions(block: DeleteExtensionOptions.() -> Unit): DeleteExtensionOptions =
    unsafeJso(block)

/** Content parsing options, upstream `ParseOptions`. */
external interface ParseOptions {
    /** `true` collapses whitespace, `false` keeps it, `"full"` keeps it including newlines. */
    var preserveWhitespace: JsAny?
}

/** Builds [ParseOptions]. */
inline fun parseOptions(block: ParseOptions.() -> Unit): ParseOptions = unsafeJso(block)

/**
 * Attributes for a link command, upstream `LinkAttributes`.
 *
 * `href` is the only required attribute, which is why it is the one parameterised factory.
 */
external interface LinkAttributes {
    /** The target of the link. */
    var href: String?

    /** Where the link opens: `"_blank"`, `"_self"`, … */
    var target: String?

    /** The `rel` attribute, for example `"noopener noreferrer nofollow"`. */
    var rel: String?

    /** The `class` attribute. */
    var className: String?
}

/** Builds [LinkAttributes]. */
inline fun linkAttributes(block: LinkAttributes.() -> Unit): LinkAttributes = unsafeJso(block)

/** A link to [href], the common case. */
@Suppress("FunctionName")
fun LinkAttributes(href: String): LinkAttributes = unsafeJso { this.href = href }

/** Attributes for a heading command, upstream `Level`. */
external interface HeadingAttributes {
    /** The heading level, 1 to 6. The editor clamps out-of-range values. */
    var level: Double
}

/** Builds [HeadingAttributes]. */
@Suppress("FunctionName")
fun HeadingAttributes(level: Double): HeadingAttributes = unsafeJso { this.level = level }

/** Attributes accepted by `setCodeBlock`. */
external interface CodeBlockAttributes {
    /** The language of the block, kept as `data-language` and used by highlighters. */
    var language: String?
}

/** Builds [CodeBlockAttributes]. */
inline fun codeBlockAttributes(block: CodeBlockAttributes.() -> Unit): CodeBlockAttributes =
    unsafeJso(block)
