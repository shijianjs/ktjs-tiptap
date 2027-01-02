package io.github.shijianjs.ktjs.tiptap.pm

import kotlin.js.JsAny
import kotlin.js.definedExternally

/**
 * A ProseMirror transaction, upstream `Transaction` (which extends `Transform`).
 *
 * The wrapper declares the members an editor plugin or event listener reads and writes; steps that
 * only make sense while authoring a command stay reachable through [JsAny] casts.
 */
external class Transaction {
    /** The document after the transaction's steps. */
    val doc: Node

    /** The selection after the transaction. */
    val selection: Selection

    /** The document before the transaction when this transaction was created. */
    val before: Node

    /** Whether the transaction changed the document. */
    val docChanged: Boolean

    /** Whether the transaction moved the selection. */
    val selectionSet: Boolean

    /** Adds metadata under [key]. */
    fun setMeta(key: String, value: JsAny): Transaction

    /** Reads metadata stored under [key]. */
    fun getMeta(key: String): JsAny?

    /** Marks the transaction as scrolling the selection into view. */
    fun scrollIntoView(): Transaction

    /** Replaces the selection with [selection]. */
    fun setSelection(selection: Selection): Transaction

    /** Replaces the selection with a text selection at [position]. */
    fun setSelection(position: Int): Transaction

    /** Inserts text at the selection. */
    fun insertText(text: String, pos: Int? = definedExternally): Transaction

    /** Deletes the current selection. */
    fun deleteSelection(): Transaction

    /** Inserts content at [pos], replacing [to] when given. */
    fun insert(pos: Int, content: JsAny): Transaction

    /** Replaces the range from [from] to [to] with [content]. */
    fun replaceWith(from: Int, to: Int, content: JsAny): Transaction

    /** Inserts content at the current selection. */
    fun replaceSelection(content: JsAny): Transaction

    /** Adds a mark over the range from [from] to [to]. */
    fun addMark(from: Int, to: Int, mark: Mark): Transaction
}

/** A position-mapping result, upstream `MapResult`. */
external interface MapResult {
    /** Whether the tracked position was deleted. */
    val deleted: Boolean

    /** Whether the tracked position was deleted across the map. */
    val deletedAfter: Boolean

    /** Whether the tracked position was deleted before the map. */
    val deletedBefore: Boolean

    /** Maps the range `from..to` through this result. */
    fun map(from: Int, to: Int, assoc: Int? = definedExternally): Array<Int>
}

/** A position that maps through transactions, upstream `MappablePosition`. */
external class MappablePosition {
    /** The absolute position in the editor. */
    var position: Double

    /** Serialises the position to a plain object. */
    fun toJSON(): JsAny
}

