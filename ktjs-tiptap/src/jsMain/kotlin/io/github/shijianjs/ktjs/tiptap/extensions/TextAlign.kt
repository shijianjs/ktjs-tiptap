package io.github.shijianjs.ktjs.tiptap.extensions

import io.github.shijianjs.ktjs.tiptap.TiptapExtension
import io.github.shijianjs.ktjs.tiptap.core.configure
import js.objects.unsafeJso
import kotlin.js.JsAny
import kotlin.js.JsName

/** The `@tiptap/extension-text-align` module. */
@JsModule("@tiptap/extension-text-align")
external object TextAlignModule {
    /** The pre-configured `TextAlign` extension. */
    @JsName("TextAlign")
    val TextAlign: TiptapExtension
}

/** Options of `TextAlign`, upstream `TextAlignOptions`. */
external interface TextAlignOptions {
    /** The node types the alignment can be applied to, for example `heading` and `paragraph`. */
    var types: Array<String>?

    /** The alignments that are allowed. */
    var alignments: Array<String>?

    /** The default alignment, or `null` for none. */
    var defaultAlignment: String?
}

/** Builds [TextAlignOptions]. */
inline fun textAlignOptions(block: TextAlignOptions.() -> Unit): TextAlignOptions = unsafeJso(block)

/** Creates a copy of [TextAlign] configured with [options]. */
fun textAlign(options: TextAlignOptions = textAlignOptions {}): TiptapExtension =
    TextAlignModule.TextAlign.configure(options)
