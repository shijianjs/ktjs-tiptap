package io.github.shijianjs.ktjs.tiptap.extensions

import io.github.shijianjs.ktjs.tiptap.TiptapExtension
import io.github.shijianjs.ktjs.tiptap.core.configure
import js.objects.unsafeJso
import kotlin.js.JsAny
import kotlin.js.JsName

/** The `@tiptap/extension-mention` module. */
@JsModule("@tiptap/extension-mention")
external object MentionModule {
    /** The pre-configured `Mention` node. */
    @JsName("Mention")
    val Mention: TiptapExtension
}

/** Attributes of a mention node, upstream `MentionNodeAttrs`. */
external interface MentionNodeAttrs {
    /** The mentioned item's identifier. */
    var id: String?

    /** The label rendered for the mention. */
    var label: String?

    /** The character that triggered the suggestion. */
    var mentionSuggestionChar: String?
}

/**
 * Options of `Mention`, upstream `MentionOptions`.
 *
 * Upstream requires `renderText` and `renderHTML` unless the defaults suit the product; keeping the
 * structural callbacks as [JsAny] lets a project pass the functions it already has in JavaScript
 * while the common options stay typed.
 */
external interface MentionOptions {
    /** HTML attributes added to the mention element. */
    var HTMLAttributes: JsAny?

    /** Renders the text of a mention. */
    var renderText: JsAny?

    /** Renders the HTML output spec of a mention. */
    var renderHTML: JsAny?

    /** Deprecated label renderer kept for older code. */
    var renderLabel: JsAny?

    /** Whether backspace deletes the trigger character too. */
    var deleteTriggerWithBackspace: Boolean?

    /** Suggestion options for several triggers. */
    var suggestions: JsAny?

    /** Suggestion options for a single trigger. */
    var suggestion: JsAny?
}

/** Builds [MentionOptions]. */
inline fun mentionOptions(block: MentionOptions.() -> Unit): MentionOptions = unsafeJso(block)

/** Creates a copy of [Mention] configured with [options]. */
fun mention(options: MentionOptions = mentionOptions {}): TiptapExtension =
    MentionModule.Mention.configure(options)
