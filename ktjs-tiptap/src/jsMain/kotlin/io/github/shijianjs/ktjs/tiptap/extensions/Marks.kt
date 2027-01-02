package io.github.shijianjs.ktjs.tiptap.extensions

import io.github.shijianjs.ktjs.tiptap.TiptapExtension
import io.github.shijianjs.ktjs.tiptap.core.configure
import js.objects.unsafeJso
import kotlin.js.JsAny
import kotlin.js.JsName

/** The `@tiptap/extension-highlight` module. */
@JsModule("@tiptap/extension-highlight")
external object HighlightModule {
    /** The pre-configured `Highlight` mark. */
    @JsName("Highlight")
    val Highlight: TiptapExtension
}

/** Options of `Highlight`, upstream `HighlightOptions`. */
external interface HighlightOptions {
    /** Whether several highlight colours are allowed. */
    var multicolor: Boolean?

    /** HTML attributes added to the highlight element. */
    var HTMLAttributes: JsAny?
}

/** Builds [HighlightOptions]. */
inline fun highlightOptions(block: HighlightOptions.() -> Unit): HighlightOptions = unsafeJso(block)

/** The attributes of a highlight mark, upstream `{ color: string }`. */
external interface HighlightAttributes {
    /** The highlight colour. */
    var color: String?
}

/** Builds [HighlightAttributes]. */
inline fun highlightAttributes(block: HighlightAttributes.() -> Unit): HighlightAttributes = unsafeJso(block)

/** A highlight in [color], the common case. */
@Suppress("FunctionName")
fun HighlightAttributes(color: String): HighlightAttributes = unsafeJso { this.color = color }

/** Creates a copy of [Highlight] configured with [options]. */
fun highlight(options: HighlightOptions = highlightOptions {}): TiptapExtension =
    HighlightModule.Highlight.configure(options)

/** The `@tiptap/extension-subscript` module. */
@JsModule("@tiptap/extension-subscript")
external object SubscriptModule {
    /** The pre-configured `Subscript` mark. */
    @JsName("Subscript")
    val Subscript: TiptapExtension
}

/** Options of `Subscript`, upstream `SubscriptExtensionOptions`. */
external interface SubscriptOptions {
    /** HTML attributes added to the subscript element. */
    var HTMLAttributes: JsAny?
}

/** Builds [SubscriptOptions]. */
inline fun subscriptOptions(block: SubscriptOptions.() -> Unit): SubscriptOptions = unsafeJso(block)

/** Creates a copy of [Subscript] configured with [options]. */
fun subscript(options: SubscriptOptions = subscriptOptions {}): TiptapExtension =
    SubscriptModule.Subscript.configure(options)

/** The `@tiptap/extension-superscript` module. */
@JsModule("@tiptap/extension-superscript")
external object SuperscriptModule {
    /** The pre-configured `Superscript` mark. */
    @JsName("Superscript")
    val Superscript: TiptapExtension
}

/** Options of `Superscript`, upstream `SuperscriptExtensionOptions`. */
external interface SuperscriptOptions {
    /** HTML attributes added to the superscript element. */
    var HTMLAttributes: JsAny?
}

/** Builds [SuperscriptOptions]. */
inline fun superscriptOptions(block: SuperscriptOptions.() -> Unit): SuperscriptOptions = unsafeJso(block)

/** Creates a copy of [Superscript] configured with [options]. */
fun superscript(options: SuperscriptOptions = superscriptOptions {}): TiptapExtension =
    SuperscriptModule.Superscript.configure(options)

/** The `@tiptap/extension-typography` module. */
@JsModule("@tiptap/extension-typography")
external object TypographyModule {
    /** The pre-configured `Typography` extension. */
    @JsName("Typography")
    val Typography: TiptapExtension
}

/**
 * Options of `Typography`, upstream `TypographyOptions`.
 *
 * Each field turns one replacement on (a string, or left unset for the default) or off (`false`).
 */
external interface TypographyOptions {
    /** The em dash replacement. */
    var emDash: JsAny?

    /** The ellipsis replacement. */
    var ellipsis: JsAny?

    /** The opening double quote. */
    var openDoubleQuote: JsAny?

    /** The closing double quote. */
    var closeDoubleQuote: JsAny?

    /** The opening single quote. */
    var openSingleQuote: JsAny?

    /** The closing single quote. */
    var closeSingleQuote: JsAny?

    /** The left arrow replacement. */
    var leftArrow: JsAny?

    /** The right arrow replacement. */
    var rightArrow: JsAny?

    /** The copyright symbol. */
    var copyright: JsAny?

    /** The trademark symbol. */
    var trademark: JsAny?

    /** The service mark symbol. */
    var servicemark: JsAny?

    /** The registered trademark symbol. */
    var registeredTrademark: JsAny?

    /** The one-half fraction. */
    var oneHalf: JsAny?

    /** The plus-minus symbol. */
    var plusMinus: JsAny?

    /** The not-equal symbol. */
    var notEqual: JsAny?

    /** The left guillemet. */
    var laquo: JsAny?

    /** The right guillemet. */
    var raquo: JsAny?

    /** The multiplication symbol. */
    var multiplication: JsAny?

    /** The superscript two. */
    var superscriptTwo: JsAny?

    /** The superscript three. */
    var superscriptThree: JsAny?

    /** The one-quarter fraction. */
    var oneQuarter: JsAny?

    /** The three-quarters fraction. */
    var threeQuarters: JsAny?
}

/** Builds [TypographyOptions]. */
inline fun typographyOptions(block: TypographyOptions.() -> Unit): TypographyOptions = unsafeJso(block)

/** Creates a copy of [Typography] configured with [options]. */
fun typography(options: TypographyOptions = typographyOptions {}): TiptapExtension =
    TypographyModule.Typography.configure(options)
