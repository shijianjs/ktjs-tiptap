package io.github.shijianjs.ktjs.tiptap.pm

import js.objects.unsafeJso
import kotlin.js.JsAny
import kotlin.js.JsName
import kotlin.js.definedExternally
import kotlin.js.unsafeCast

/** The `@tiptap/pm/state` module: `Plugin`, `PluginKey`, selection classes and state creation. */
@JsModule("@tiptap/pm/state")
external object PmStateModule {
    /** The `Plugin` class. */
    @JsName("Plugin")
    val PluginClass: JsAny

    /** The `PluginKey` class. */
    @JsName("PluginKey")
    val PluginKeyClass: JsAny

    /** The `TextSelection` class. */
    @JsName("TextSelection")
    val TextSelectionClass: JsAny

    /** The `NodeSelection` class. */
    @JsName("NodeSelection")
    val NodeSelectionClass: JsAny

    /** The `EditorState` class. */
    @JsName("EditorState")
    val EditorStateClass: JsAny
}

private val constructPlugin: (JsAny, JsAny) -> Plugin = js("(cls, spec) => new cls(spec)")
private val constructPluginKey: (JsAny, String?) -> PluginKey = js("(cls, name) => new cls(name)")
private val createTextSelection: (JsAny, Node, Int, Int) -> Selection = js("(cls, doc, anchor, head) => cls.create(doc, anchor, head)")
private val createNodeSelection: (JsAny, Node, Int) -> NodeSelection = js("(cls, doc, pos) => cls.create(doc, pos)")
private val createEditorStateFn: (JsAny, JsAny) -> EditorState = js("(cls, config) => cls.create(config)")

/** The spec of a ProseMirror plugin, upstream `PluginSpec`. */
external interface PluginSpec {
    /** The key that identifies the plugin in a state. */
    var key: PluginKey?

    /** The view props the plugin contributes. */
    var props: EditorProps?

    /** The state field the plugin keeps. */
    var state: JsAny?

    /** Called when the plugin is attached to a view; returns the plugin view. */
    var view: ((EditorView) -> PluginView)?

    /** Filters transactions before they are applied. */
    var filterTransaction: ((Transaction, EditorState) -> Boolean)?

    /** Appends extra transactions after a transaction was applied. */
    var appendTransaction: ((Array<Transaction>, EditorState, EditorState) -> Transaction?)?
}

/** Builds [PluginSpec], setting only the fields the block assigns. */
inline fun pluginSpec(block: PluginSpec.() -> Unit): PluginSpec = unsafeJso(block)

/** Creates a ProseMirror plugin from [spec], upstream `new Plugin(spec)`. */
fun plugin(spec: PluginSpec.() -> Unit): Plugin =
    constructPlugin(
        PmStateModule.PluginClass,
        pluginSpec(spec).unsafeCast<JsAny>(),
    )

/** A plugin view, upstream `PluginView`. */
external interface PluginView {
    /** Called whenever the view updates. */
    var update: ((EditorView, EditorState) -> Unit)?

    /** Called when the plugin is removed or the view destroyed. */
    var destroy: (() -> Unit)?
}

/** A ProseMirror plugin, upstream `Plugin`. */
external class Plugin {
    /** The spec the plugin was created from. */
    val spec: JsAny

    /** The view props the plugin contributes. */
    val props: EditorProps

    /** Reads the plugin's state from [state]. */
    fun getState(state: EditorState): JsAny?
}

/** Creates a plugin key, upstream `new PluginKey(name)`. */
fun pluginKey(name: String? = null): PluginKey = constructPluginKey(PmStateModule.PluginKeyClass, name)

/** A key that identifies one plugin in a state, upstream `PluginKey`. */
external class PluginKey {
    /** The key's name. */
    val key: String

    /** The active plugin with this key in [state]. */
    fun get(state: EditorState): Plugin?

    /** The state of the plugin with this key in [state]. */
    fun getState(state: EditorState): JsAny?
}

/** A ProseMirror editor state, upstream `EditorState`. */
external class EditorState {
    /** The current document. */
    val doc: Node

    /** The current selection. */
    val selection: Selection

    /** The marks that apply to the next input, or `null`. */
    val storedMarks: Array<Mark>?

    /** The state's schema. */
    val schema: Schema

    /** The active plugins. */
    val plugins: Array<Plugin>

    /** A transaction derived from this state. */
    val tr: Transaction

    /** Applies [tr] to produce the next state. */
    fun apply(tr: Transaction): EditorState

    /** Serialises the state to JSON. */
    fun toJSON(pluginFields: JsAny? = definedExternally): JsAny
}

/** A selection in the document, upstream `Selection`. */
external interface Selection {
    /** The start position. */
    val from: Int

    /** The end position. */
    val to: Int

    /** The anchor position. */
    val anchor: Int

    /** The head position. */
    val head: Int

    /** Whether the selection is empty. */
    val empty: Boolean
}

/** A node selection, upstream `NodeSelection`; also a [Selection]. */
external interface NodeSelection : Selection {
    /** The selected node. */
    val node: Node
}

/** Creates a text selection between [anchor] and [head] in [doc]. */
fun textSelection(doc: Node, anchor: Int, head: Int = anchor): Selection =
    createTextSelection(PmStateModule.TextSelectionClass, doc, anchor, head)

/** Creates a text selection from a position number, upstream `TextSelection.create(doc, position)`. */
fun textSelectionAt(doc: Node, position: Int): Selection =
    createTextSelection(PmStateModule.TextSelectionClass, doc, position, position)

/** Creates a node selection around the node at [position], upstream `NodeSelection.create(doc, position)`. */
fun nodeSelectionAt(doc: Node, position: Int): NodeSelection =
    createNodeSelection(PmStateModule.NodeSelectionClass, doc, position)

/**
 * Creates an editor state from a JS config object (`{ schema, doc?, selection?, plugins? }`).
 *
 * The upstream config is a structural object whose fields are all optional; taking [JsAny] keeps
 * this one call free of a builder while the rest of the module still uses typed options.
 */
fun createEditorState(config: JsAny): EditorState = createEditorStateFn(PmStateModule.EditorStateClass, config)
