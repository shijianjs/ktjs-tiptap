package io.github.shijianjs.ktjs.tiptap.core

import io.github.shijianjs.ktjs.tiptap.TiptapExtension
import kotlin.js.JsAny
import kotlin.js.unsafeCast

private val configureExtensionFn: (TiptapExtension, JsAny) -> TiptapExtension =
    js("(extension, options) => extension.configure(options)")

private val extendExtensionFn: (TiptapExtension, JsAny) -> TiptapExtension =
    js("(extension, options) => extension.extend(options)")

/**
 * Returns a configured copy of this extension, upstream `extension.configure(options)`.
 *
 * ```kotlin
 * val textAlign = textAlign(configure { types = arrayOf("heading", "paragraph") })
 * ```
 *
 * The options object is the extension's own options type; builders for the wrapped extensions
 * live next to each factory.
 */
fun TiptapExtension.configure(options: Any?): TiptapExtension =
    configureExtensionFn(this, options.unsafeCast<JsAny>())

/**
 * Returns an extended copy of this extension, upstream `extension.extend(options)`.
 *
 * The options object can override any part of the extension's config (name, addOptions, addCommands,
 * addProseMirrorPlugins, …); because that config is open-ended, it stays [Any]?.
 */
fun TiptapExtension.extend(options: Any?): TiptapExtension =
    extendExtensionFn(this, options.unsafeCast<JsAny>())
