package io.github.shijianjs.ktjs.tiptap.core

import io.github.shijianjs.ktjs.tiptap.Editor
import io.github.shijianjs.ktjs.tiptap.pm.Node
import io.github.shijianjs.ktjs.tiptap.pm.Slice
import io.github.shijianjs.ktjs.tiptap.pm.Transaction
import kotlin.js.JsAny

/**
 * The events an editor emits, as named constants.
 *
 * Pass one of these to `on` / `off` / `emit` instead of typing the string, so a typo is a compile
 * error. Names come from the editor's own `EditorEvents` map.
 */
object TiptapEvents {
    /** Before the editor is constructed. */
    inline val BeforeCreate: String get() = "beforeCreate"

    /** After the editor is constructed; the document exists and can be read. */
    inline val Create: String get() = "create"

    /** After the editor is mounted into its element. */
    inline val Mount: String get() = "mount"

    /** When the editor is unmounted. */
    inline val Unmount: String get() = "unmount"

    /** When the content changed; the usual place to read `getHTML` / `getJSON`. */
    inline val Update: String get() = "update"

    /** When the selection moved. */
    inline val SelectionUpdate: String get() = "selectionUpdate"

    /** Before a transaction is applied. */
    inline val BeforeTransaction: String get() = "beforeTransaction"

    /** When a transaction was dispatched. */
    inline val Transaction: String get() = "transaction"

    /** When the editor gained focus. */
    inline val Focus: String get() = "focus"

    /** When the editor lost focus. */
    inline val Blur: String get() = "blur"

    /** When the editor is destroyed. */
    inline val Destroy: String get() = "destroy"

    /** When the initial content could not be parsed; needs `enableContentCheck`. */
    inline val ContentError: String get() = "contentError"

    /** When content is pasted. */
    inline val Paste: String get() = "paste"

    /** When content is dropped. */
    inline val Drop: String get() = "drop"

    /** When content is deleted. */
    inline val Delete: String get() = "delete"
}

/** A chain-free helper: the editor an event payload belongs to. */
external interface TiptapEventPayload {
    /** The editor that emitted the event. */
    val editor: Editor
}

/** Payload of `create`, `mount`, `unmount`, `beforeCreate` and `destroy`. */
external interface EditorLifecyclePayload : TiptapEventPayload

/** Payload of `update`. */
external interface UpdatePayload : TiptapEventPayload {
    /** The transaction that caused the update. */
    val transaction: Transaction

    /** Transactions plugins appended after [transaction]. */
    val appendedTransactions: Array<Transaction>
}

/** Payload of `selectionUpdate`. */
external interface SelectionUpdatePayload : TiptapEventPayload {
    /** The transaction that moved the selection. */
    val transaction: Transaction
}

/** Payload of `beforeTransaction`. */
external interface BeforeTransactionPayload : TiptapEventPayload {
    /** The transaction about to be applied. */
    val transaction: Transaction

    /** The state the editor will have after [transaction]. */
    val nextState: io.github.shijianjs.ktjs.tiptap.pm.EditorState
}

/** Payload of `transaction`. */
external interface TransactionPayload : TiptapEventPayload {
    /** The initial transaction. */
    val transaction: Transaction

    /** Transactions plugins appended after [transaction]. */
    val appendedTransactions: Array<Transaction>
}

/** Payload of `focus`. */
external interface FocusPayload : TiptapEventPayload {
    /** The focus event. */
    val event: web.focus.FocusEvent

    /** The transaction that caused the focus. */
    val transaction: Transaction
}

/** Payload of `blur`. */
external interface BlurPayload : TiptapEventPayload {
    /** The focus event that fired on blur. */
    val event: web.focus.FocusEvent

    /** The transaction that caused the blur. */
    val transaction: Transaction
}

/** Payload of `contentError`. */
external interface ContentErrorPayload : TiptapEventPayload {
    /** The error thrown while parsing the content. */
    val error: JsAny

    /** Re-initialises the editor without the collaboration extension. */
    val disableCollaboration: () -> Unit
}

/** Payload of `paste`. */
external interface PastePayload : TiptapEventPayload {
    /** The clipboard event. */
    val event: web.clipboard.ClipboardEvent

    /** The slice that was pasted. */
    val slice: Slice
}

/** Payload of `drop`. */
external interface DropPayload : TiptapEventPayload {
    /** The drag event. */
    val event: web.dnd.DragEvent

    /** The slice that was dropped. */
    val slice: Slice

    /** Whether the content was moved rather than copied. */
    val moved: Boolean
}

/** The common fields of a `delete` event payload. */
external interface DeletePayload : TiptapEventPayload {
    /** The range of the deleted content before the deletion. */
    val deletedRange: JsAny

    /** The range where the deleted content was after the deletion. */
    val newRange: JsAny

    /** The transaction that caused the deletion. */
    val transaction: Transaction

    /** The combined transform of all appended transactions. */
    val combinedTransform: JsAny

    /** Whether only part of the content was deleted. */
    val partial: Boolean

    /** The start position of the deleted mark or node. */
    val from: Double

    /** The end position of the deleted mark or node. */
    val to: Double

    /** Either `"node"` or `"mark"`. */
    val type: String

    /** The deleted node when [type] is `"node"`. */
    val node: Node?
}
