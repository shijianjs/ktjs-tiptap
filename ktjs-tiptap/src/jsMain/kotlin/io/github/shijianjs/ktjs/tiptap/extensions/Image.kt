package io.github.shijianjs.ktjs.tiptap.extensions

import io.github.shijianjs.ktjs.tiptap.TiptapExtension
import io.github.shijianjs.ktjs.tiptap.core.configure
import js.objects.unsafeJso
import kotlin.js.JsAny
import kotlin.js.JsName

/** The `@tiptap/extension-image` module. */
@JsModule("@tiptap/extension-image")
external object ImageModule {
    /** The pre-configured `Image` node. */
    @JsName("Image")
    val Image: TiptapExtension
}

/** Options of `Image`, upstream `ImageOptions`. */
external interface ImageOptions {
    /** Whether the image node is inline. */
    var inline: Boolean?

    /** Whether base64 image sources are allowed. */
    var allowBase64: Boolean?

    /** HTML attributes added to the image element. */
    var HTMLAttributes: JsAny?

    /** Resize configuration, or `false` to disable resizing. */
    var resize: JsAny?
}

/** Builds [ImageOptions]. */
inline fun imageOptions(block: ImageOptions.() -> Unit): ImageOptions = unsafeJso(block)

/** Attributes accepted by `setImage`, upstream `SetImageOptions`. */
external interface SetImageOptions {
    /** The image source URL. */
    var src: String?

    /** Alternative text. */
    var alt: String?

    /** Title text. */
    var title: String?

    /** Width in pixels. */
    var width: Double?

    /** Height in pixels. */
    var height: Double?
}

/** Builds [SetImageOptions]. */
inline fun setImageOptions(block: SetImageOptions.() -> Unit): SetImageOptions = unsafeJso(block)

/** An image with [src], the common case. */
@Suppress("FunctionName")
fun SetImageOptions(src: String): SetImageOptions = unsafeJso { this.src = src }

/** Creates a copy of [Image] configured with [options]. */
fun image(options: ImageOptions = imageOptions {}): TiptapExtension =
    ImageModule.Image.configure(options)
