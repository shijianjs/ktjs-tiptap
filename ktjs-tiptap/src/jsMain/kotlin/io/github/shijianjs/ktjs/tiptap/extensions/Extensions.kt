package io.github.shijianjs.ktjs.tiptap.extensions

import io.github.shijianjs.ktjs.tiptap.TiptapExtension
import io.github.shijianjs.ktjs.tiptap.core.configure
import js.objects.unsafeJso
import kotlin.js.JsAny
import kotlin.js.JsName

/** The `@tiptap/extensions` module: the general-purpose extensions that ship outside StarterKit. */
@JsModule("@tiptap/extensions")
external object TiptapExtensionsModule {
    /** The pre-configured `CharacterCount` extension. */
    @JsName("CharacterCount")
    val CharacterCount: TiptapExtension

    /** The pre-configured `Dropcursor` extension. */
    @JsName("Dropcursor")
    val Dropcursor: TiptapExtension

    /** The pre-configured `Focus` extension. */
    @JsName("Focus")
    val Focus: TiptapExtension

    /** The pre-configured `Gapcursor` extension. */
    @JsName("Gapcursor")
    val Gapcursor: TiptapExtension

    /** The pre-configured `Placeholder` extension. */
    @JsName("Placeholder")
    val Placeholder: TiptapExtension

    /** The pre-configured `Selection` extension. */
    @JsName("Selection")
    val Selection: TiptapExtension

    /** The pre-configured `TrailingNode` extension. */
    @JsName("TrailingNode")
    val TrailingNode: TiptapExtension

    /** The pre-configured `UndoRedo` extension. */
    @JsName("UndoRedo")
    val UndoRedo: TiptapExtension
}

/** Options of `CharacterCount`, upstream `CharacterCountOptions`. */
external interface CharacterCountOptions {
    /** The maximum number of characters, or `null` for no limit. */
    var limit: Double?

    /** Whether to count text size or node size. */
    var mode: String?

    /** Whether setting content over the limit trims it automatically. */
    var autoTrim: Boolean?

    /** Counts characters in a string. */
    var textCounter: ((String) -> Double)?

    /** Counts words in a string. */
    var wordCounter: ((String) -> Double)?
}

/** Builds [CharacterCountOptions]. */
inline fun characterCountOptions(block: CharacterCountOptions.() -> Unit): CharacterCountOptions =
    unsafeJso(block)

/** Options of `Dropcursor`, upstream `DropcursorOptions`. */
external interface DropcursorOptions {
    /** The cursor colour, or `false` for none. */
    var color: JsAny?

    /** The cursor width. */
    var width: Double?

    /** The cursor CSS class. */
    var `class`: String?
}

/** Builds [DropcursorOptions]. */
inline fun dropcursorOptions(block: DropcursorOptions.() -> Unit): DropcursorOptions = unsafeJso(block)

/** Options of `Focus`, upstream `FocusOptions`. */
external interface FocusOptions {
    /** The class added to the focused node. */
    var className: String?

    /** Which nodes get the class: `"all"`, `"deepest"` or `"shallowest"`. */
    var mode: String?
}

/** Builds [FocusOptions]. */
inline fun focusOptions(block: FocusOptions.() -> Unit): FocusOptions = unsafeJso(block)

/** Options of `Placeholder`, upstream `PlaceholderOptions`. */
external interface PlaceholderOptions {
    /** The class on an empty editor. */
    var emptyEditorClass: String?

    /** The class on empty nodes, or a function producing it. */
    var emptyNodeClass: JsAny?

    /** The data attribute used for the placeholder. */
    var dataAttribute: String?

    /** The placeholder text, or a function producing it. */
    var placeholder: JsAny?

    /** Whether the placeholder only shows while editable. */
    var showOnlyWhenEditable: Boolean?

    /** Whether the placeholder only shows for the current node. */
    var showOnlyCurrent: Boolean?

    /** Whether the placeholder shows for all descendants. */
    var includeChildren: Boolean?
}

/** Builds [PlaceholderOptions]. */
inline fun placeholderOptions(block: PlaceholderOptions.() -> Unit): PlaceholderOptions = unsafeJso(block)

/** Options of `Selection`, upstream `SelectionOptions`. */
external interface SelectionOptions {
    /** The class added to the selected text while the editor is blurred. */
    var className: String?
}

/** Builds [SelectionOptions]. */
inline fun selectionOptions(block: SelectionOptions.() -> Unit): SelectionOptions = unsafeJso(block)

/** Options of `TrailingNode`, upstream `TrailingNodeOptions`. */
external interface TrailingNodeOptions {
    /** The node type to insert at the end of the document. */
    var node: String?

    /** Node types after which no trailing node is inserted. */
    var notAfter: JsAny?
}

/** Builds [TrailingNodeOptions]. */
inline fun trailingNodeOptions(block: TrailingNodeOptions.() -> Unit): TrailingNodeOptions = unsafeJso(block)

/** Options of `UndoRedo`, upstream `UndoRedoOptions`. */
external interface UndoRedoOptions {
    /** The number of history events kept. */
    var depth: Double?

    /** The delay in milliseconds between history groups. */
    var newGroupDelay: Double?
}

/** Builds [UndoRedoOptions]. */
inline fun undoRedoOptions(block: UndoRedoOptions.() -> Unit): UndoRedoOptions = unsafeJso(block)

/** Creates a copy of [CharacterCount] configured with [options]. */
fun characterCount(options: CharacterCountOptions = characterCountOptions {}): TiptapExtension =
    TiptapExtensionsModule.CharacterCount.configure(options)

/** Creates a copy of [Dropcursor] configured with [options]. */
fun dropcursor(options: DropcursorOptions = dropcursorOptions {}): TiptapExtension =
    TiptapExtensionsModule.Dropcursor.configure(options)

/** Creates a copy of [Focus] configured with [options]. */
fun focus(options: FocusOptions = focusOptions {}): TiptapExtension =
    TiptapExtensionsModule.Focus.configure(options)

/** Creates a copy of [Placeholder] configured with [options]. */
fun placeholder(options: PlaceholderOptions = placeholderOptions {}): TiptapExtension =
    TiptapExtensionsModule.Placeholder.configure(options)

/** Creates a copy of [Selection] configured with [options]. */
fun selection(options: SelectionOptions = selectionOptions {}): TiptapExtension =
    TiptapExtensionsModule.Selection.configure(options)

/** Creates a copy of [TrailingNode] configured with [options]. */
fun trailingNode(options: TrailingNodeOptions = trailingNodeOptions {}): TiptapExtension =
    TiptapExtensionsModule.TrailingNode.configure(options)

/** Creates a copy of [UndoRedo] configured with [options]. */
fun undoRedo(options: UndoRedoOptions = undoRedoOptions {}): TiptapExtension =
    TiptapExtensionsModule.UndoRedo.configure(options)

/** The pre-configured `Gapcursor` extension; it has no options. */
fun gapcursor(): TiptapExtension = TiptapExtensionsModule.Gapcursor
