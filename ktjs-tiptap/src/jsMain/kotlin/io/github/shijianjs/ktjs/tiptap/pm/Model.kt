package io.github.shijianjs.ktjs.tiptap.pm

import kotlin.js.JsAny
import kotlin.js.definedExternally

/**
 * The ProseMirror model types, reached through `@tiptap/pm/model`.
 *
 * `@tiptap/pm` re-exports the ProseMirror packages under subpaths; the wrappers below model the
 * classes an editor consumer actually touches (the schema, nodes, marks, fragments and resolved
 * positions). Everything stays in the same package so callers can import `Schema`, `Node` and
 * friends from one place.
 */
/** A ProseMirror document node, upstream `Node`. */
external class Node {
    /** The node's type in the schema. */
    val type: NodeType

    /** The node's attributes, keyed by attribute name. */
    val attrs: JsAny

    /** The node's child fragment. */
    val content: Fragment

    /** The node's marks. */
    val marks: Array<Mark>

    /** The plain text of this node and its descendants. */
    val textContent: String

    /** The size of the node, counting positions rather than characters. */
    val nodeSize: Int

    /** The number of child nodes. */
    val childCount: Int

    /** The first child, or `null` when the node has none. */
    val firstChild: Node?

    /** The last child, or `null` when the node has none. */
    val lastChild: Node?

    /** Whether this is a text node. */
    val isText: Boolean

    /** The `index`-th child. */
    fun child(index: Int): Node

    /** Calls [callback] for each child with its offset. */
    fun forEach(callback: (Node, Int) -> Unit)

    /** The text between two positions, with an optional block separator. */
    fun textBetween(from: Int, to: Int, blockSeparator: String? = definedExternally, leafText: ((Node) -> String)? = definedExternally): String

    /** The node as a JSON document. */
    fun toJSON(): JsAny
}

/** A ProseMirror mark, upstream `Mark`. */
external class Mark {
    /** The mark's type in the schema. */
    val type: MarkType

    /** The mark's attributes. */
    val attrs: JsAny

    /** Whether two marks have the same type and attributes. */
    fun eq(other: Mark): Boolean

    /** The mark as a JSON document. */
    fun toJSON(): JsAny
}

/** A ProseMirror node type, upstream `NodeType`. */
external class NodeType {
    /** The name of the node in the schema. */
    val name: String

    /** Whether the node is a block node. */
    val isBlock: Boolean

    /** Whether the node is an inline node. */
    val isInline: Boolean

    /** Whether the node is a text node. */
    val isText: Boolean

    /** Creates a node of this type. */
    fun create(attrs: JsAny? = definedExternally, content: JsAny? = definedExternally, marks: Array<Mark>? = definedExternally): Node
}

/** A ProseMirror mark type, upstream `MarkType`. */
external class MarkType {
    /** The name of the mark in the schema. */
    val name: String

    /** Creates a mark of this type. */
    fun create(attrs: JsAny? = definedExternally): Mark
}

/**
 * A ProseMirror schema, upstream `Schema`.
 *
 * `nodes` and `marks` are records keyed by name; read one through [nodeType] or [markType].
 */
external class Schema {
    /** All node types, keyed by name. */
    val nodes: JsAny

    /** All mark types, keyed by name. */
    val marks: JsAny

    /** The top (`doc`) node type. */
    val topNodeType: NodeType

    /** The text node type. */
    val textType: NodeType

    /** Builds a node from a JSON document. */
    fun nodeFromJSON(json: JsAny): Node

    /** Builds a mark from a JSON document. */
    fun markFromJSON(json: JsAny): Mark

    /** Builds a node of the given type. */
    fun node(type: NodeType, attrs: JsAny? = definedExternally, content: JsAny? = definedExternally, marks: Array<Mark>? = definedExternally): Node
}

/** The node type named [name] in this schema, if the schema has one. */
fun Schema.nodeType(name: String): NodeType? = schemaLookupNode(this, name)

/** The mark type named [name] in this schema, if the schema has one. */
fun Schema.markType(name: String): MarkType? = schemaLookupMark(this, name)

private val schemaLookupNode: (Schema, String) -> NodeType? = js("(schema, name) => schema.nodes[name] || null")
private val schemaLookupMark: (Schema, String) -> MarkType? = js("(schema, name) => schema.marks[name] || null")

/** A ProseMirror fragment, upstream `Fragment`. */
external class Fragment {
    /** The number of children. */
    val childCount: Int

    /** The fragment's size in positions. */
    val size: Int

    /** The `index`-th child. */
    fun child(index: Int): Node

    /** Calls [callback] for each child. */
    fun forEach(callback: (Node) -> Unit): Unit

    /** The text between two positions. */
    fun textBetween(from: Int, to: Int, blockSeparator: String? = definedExternally, leafText: ((Node) -> String)? = definedExternally): String
}

/** A resolved position in the document, upstream `ResolvedPos`. */
external class ResolvedPos {
    /** The absolute position. */
    val pos: Int

    /** The closest parent node. */
    val parent: Node

    /** The depth of the resolved position. */
    val depth: Int

    /** The offset inside [parent]. */
    val parentOffset: Int

    /** The node at [depth], defaulting to the deepest node when omitted. */
    @JsName("node")
    fun nodeAt(depth: Int? = definedExternally): Node

    /** The node after this position. */
    fun nodeAfter(depth: Int? = definedExternally): Node?

    /** The node before this position. */
    fun nodeBefore(depth: Int? = definedExternally): Node?

    /** The offset of the current position in the `depth`-th ancestor. */
    fun index(depth: Int? = definedExternally): Int

    /** The start position of the `depth`-th ancestor. */
    fun start(depth: Int? = definedExternally): Int

    /** The end position of the `depth`-th ancestor. */
    fun end(depth: Int? = definedExternally): Int

    /** The position immediately before the `depth`-th ancestor. */
    fun before(depth: Int? = definedExternally): Int

    /** The position immediately after the `depth`-th ancestor. */
    fun after(depth: Int? = definedExternally): Int

    /** The position at the start of the ancestor at the given position. */
    fun startOf(depth: Int? = definedExternally): Int
}

/** A slice of a document, upstream `Slice`. */
external class Slice {
    /** The slice content. */
    val content: Fragment

    /** Whether the slice opens at both ends. */
    val openStart: Int

    /** Whether the slice closes at both ends. */
    val openEnd: Int
}
