package io.github.shijianjs.ktjs.tiptap.pm

import js.objects.unsafeJso
import kotlin.js.JsAny
import kotlin.js.definedExternally
import web.clipboard.ClipboardEvent
import web.dnd.DragEvent
import web.events.Event
import web.keyboard.KeyboardEvent
import web.mouse.MouseEvent

/**
 * The props handed to the ProseMirror view, upstream `EditorProps` from `@tiptap/pm/view`.
 *
 * Built with [editorProps]. Every field is optional upstream; the typed callbacks cover the
 * handlers an editor normally hooks (keyboard, paste, drop, click, transforms) while
 * [handleDOMEvents] stays a plain record for the long tail of DOM events.
 */
external interface EditorProps {
    /** DOM attributes set on the editable element, or a function producing them from the state. */
    var attributes: JsAny?

    /** A record of DOM event handlers, keyed by event name. */
    var handleDOMEvents: JsAny?

    /** Called on `keydown`. */
    var handleKeyDown: ((EditorView, KeyboardEvent) -> Boolean?)?

    /** Called on `keypress`. */
    var handleKeyPress: ((EditorView, KeyboardEvent) -> Boolean?)?

    /** Called before typed text is inserted. */
    var handleTextInput: ((EditorView, Int, Int, String) -> Boolean?)?

    /** Called for each node around a click. */
    var handleClickOn: ((EditorView, Int, Node, Int, MouseEvent, Boolean) -> Boolean?)?

    /** Called after [handleClickOn]. */
    var handleClick: ((EditorView, Int, MouseEvent) -> Boolean?)?

    /** Called on double click for each node around it. */
    var handleDoubleClickOn: ((EditorView, Int, Node, Int, MouseEvent, Boolean) -> Boolean?)?

    /** Called on double click. */
    var handleDoubleClick: ((EditorView, Int, MouseEvent) -> Boolean?)?

    /** Called on triple click for each node around it. */
    var handleTripleClickOn: ((EditorView, Int, Node, Int, MouseEvent, Boolean) -> Boolean?)?

    /** Called on triple click. */
    var handleTripleClick: ((EditorView, Int, MouseEvent) -> Boolean?)?

    /** Called when content is pasted. */
    var handlePaste: ((EditorView, ClipboardEvent, Slice, Boolean) -> Boolean?)?

    /** Called when content is dropped. */
    var handleDrop: ((EditorView, DragEvent, Slice, JsAny) -> Boolean?)?

    /** Called when the view scrolls the selection into view. */
    var handleScrollToSelection: ((EditorView) -> Boolean)?

    /** Transforms pasted HTML before it is parsed. */
    var transformPastedHTML: ((String, EditorView) -> String)?

    /** Transforms pasted plain text before it is parsed. */
    var transformPastedText: ((String, Boolean, EditorView) -> String)?

    /** Transforms a pasted or dropped slice. */
    var transformPasted: ((Slice, EditorView, Boolean) -> Slice)?

    /** Transforms a copied slice before serialisation. */
    var transformCopied: ((Slice, EditorView) -> Slice)?

    /** Custom node views, keyed by node name. */
    var nodeViews: JsAny?

    /** Custom mark views, keyed by mark name. */
    var markViews: JsAny?

    /** The clipboard serialiser. */
    var clipboardSerializer: JsAny?

    /** Produces the text for the current selection when copying. */
    var clipboardTextSerializer: ((Slice, EditorView) -> String)?

    /** Document decorations to show. */
    var decorations: ((EditorState) -> JsAny)?

    /** Decides whether the content is editable. */
    var editable: ((EditorState) -> Boolean)?

    /** The scroll threshold, or a record of `top` / `right` / `bottom` / `left`. */
    var scrollThreshold: JsAny?

    /** The scroll margin. */
    var scrollMargin: JsAny?
}

/** Builds [EditorProps], setting only the fields the block assigns. */
inline fun editorProps(block: EditorProps.() -> Unit): EditorProps = unsafeJso(block)

/** A node view, upstream `NodeView`. */
external interface NodeView {
    /** The DOM node the view draws. */
    var dom: web.dom.Node

    /** The element that holds the content, when the node has editable children. */
    var contentDOM: web.dom.Node?

    /** Called when the node or its content changes. */
    var update: ((Node, JsAny, JsAny) -> Boolean)?

    /** Called when the node is selected. */
    var selectNode: (() -> Unit)?

    /** Called when the node is deselected. */
    var deselectNode: (() -> Unit)?

    /** Called when the view is destroyed. */
    var destroy: (() -> Unit)?

    /** Stops an event handled by the view from reaching ProseMirror. */
    var stopEvent: ((Event) -> Boolean)?
}

/** The ProseMirror view behind an editor, upstream `EditorView`. */
external class EditorView {
    /** The state currently rendered. */
    val state: EditorState

    /** The root DOM node of the view. */
    val dom: web.html.HTMLElement

    /** Whether the editable element currently holds focus. */
    val hasFocus: Boolean

    /** Dispatches a transaction to the view. */
    fun dispatch(transaction: Transaction)

    /** Focuses the editable element. */
    fun focus()

    /** Replaces the view's state. */
    fun updateState(state: EditorState)

    /** Updates the view's props. */
    fun setProps(props: EditorProps)

    /** Destroys the view. */
    fun destroy()
}

/** A ProseMirror decoration, upstream `Decoration`. */
external class Decoration {
    /** The document position the decoration applies to. */
    val from: Int

    /** The end position of the decoration. */
    val to: Int

    /** The decoration type: `"node"`, `"widget"` or `"inline"`. */
    val type: JsAny
}

/** A set of decorations, upstream `DecorationSet`. */
external interface DecorationSet {
    /** The number of decorations matching `from <= pos <= to`. */
    fun find(from: Int = definedExternally, to: Int = definedExternally): Array<Decoration>
}
