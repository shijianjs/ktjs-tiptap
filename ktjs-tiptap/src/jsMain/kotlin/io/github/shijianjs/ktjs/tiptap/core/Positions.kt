package io.github.shijianjs.ktjs.tiptap.core

import io.github.shijianjs.ktjs.tiptap.TiptapCoreModule
import io.github.shijianjs.ktjs.tiptap.pm.Fragment
import io.github.shijianjs.ktjs.tiptap.pm.MapResult
import io.github.shijianjs.ktjs.tiptap.pm.MappablePosition
import io.github.shijianjs.ktjs.tiptap.pm.Node
import io.github.shijianjs.ktjs.tiptap.pm.Transaction
import kotlin.js.JsAny
import kotlin.js.definedExternally

/**
 * A position in the document with node-level navigation, upstream `NodePos`.
 *
 * Returned by `editor.$pos(position)`, `editor.$node(selector)` and `editor.$doc`; it wraps a
 * ProseMirror resolved position plus the node at that position, so callers can walk siblings and
 * query descendants without touching the raw position arithmetic.
 */
external class NodePos {
    /** The node at this position. */
    val node: Node

    /** The DOM element ProseMirror renders this node as. */
    val element: web.html.HTMLElement

    /** The depth override, or `null` when the position's own depth applies. */
    var actualDepth: Int?

    /** The resolved depth. */
    val depth: Int

    /** The absolute position. */
    val pos: Int

    /** The content fragment of the node. */
    var content: Fragment

    /** The node's attributes. */
    val attributes: JsAny

    /** The node's plain text. */
    val textContent: String

    /** The node's size. */
    val size: Int

    /** The start position of the node. */
    val from: Int

    /** The node's range. */
    val range: JsAny

    /** The end position of the node. */
    val to: Int

    /** The parent position, if any. */
    val parent: NodePos?

    /** The previous sibling position, if any. */
    val before: NodePos?

    /** The next sibling position, if any. */
    val after: NodePos?

    /** All child positions. */
    val children: Array<NodePos>

    /** The first child position, if any. */
    val firstChild: NodePos?

    /** The last child position, if any. */
    val lastChild: NodePos?

    /** The closest ancestor matching [selector] and [attributes]. */
    fun closest(selector: String, attributes: JsAny? = definedExternally): NodePos?

    /** The first descendant matching [selector] and [attributes]. */
    fun querySelector(selector: String, attributes: JsAny? = definedExternally): NodePos?

    /** Every descendant matching [selector] and [attributes]. */
    fun querySelectorAll(selector: String, attributes: JsAny? = definedExternally, firstItemOnly: Boolean? = definedExternally): Array<NodePos>

    /** Sets attributes on the node through a transaction. */
    fun setAttribute(attributes: JsAny)
}

/** The result of mapping a [MappablePosition] through a transaction, upstream `GetUpdatedPositionResult`. */
external interface GetUpdatedPositionResult {
    /** The mapped position. */
    val position: MappablePosition

    /** The mapping result, or `null` when the position was deleted. */
    val mapResult: MapResult?
}

/**
 * Position utilities on an editor, upstream `Utils`.
 *
 * Upstream stores these as bound functions on `editor.utils`; calling `createMappablePosition`
 * through its function property in Kotlin works the same way.
 */
external interface TiptapUtils {
    /** Maps [position] through [transaction]. */
    val getUpdatedPosition: (MappablePosition, Transaction) -> GetUpdatedPositionResult

    /** Creates a [MappablePosition] at [position]. */
    val createMappablePosition: (Double) -> MappablePosition
}

/** Creates a mappable position at [position], upstream `createMappablePosition(position)`. */
fun createMappablePosition(position: Double): MappablePosition =
    TiptapCoreModule.createMappablePositionFn(position)

/** Maps [position] through [transaction], upstream `getUpdatedPosition(position, transaction)`. */
fun getUpdatedPosition(position: MappablePosition, transaction: Transaction): GetUpdatedPositionResult =
    TiptapCoreModule.getUpdatedPositionFn(position, transaction)
