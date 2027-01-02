/**
 * Kotlin/JS bindings for [Tiptap](https://github.com/ueberdosis/tiptap), the headless rich-text
 * editor.
 *
 * The entry point is [Editor]; the options, the command set and the StarterKit factory live in
 * [io.github.shijianjs.ktjs.tiptap.core].
 */
package io.github.shijianjs.ktjs.tiptap

import io.github.shijianjs.ktjs.tiptap.core.EditorOptions
import io.github.shijianjs.ktjs.tiptap.core.GetUpdatedPositionResult
import io.github.shijianjs.ktjs.tiptap.core.NodePos
import io.github.shijianjs.ktjs.tiptap.core.TiptapCanCommands
import io.github.shijianjs.ktjs.tiptap.core.TiptapChainedCommands
import io.github.shijianjs.ktjs.tiptap.core.TiptapSingleCommands
import io.github.shijianjs.ktjs.tiptap.core.TiptapUtils
import io.github.shijianjs.ktjs.tiptap.core.editorOptions
import io.github.shijianjs.ktjs.tiptap.pm.EditorState
import io.github.shijianjs.ktjs.tiptap.pm.EditorView
import io.github.shijianjs.ktjs.tiptap.pm.MappablePosition
import io.github.shijianjs.ktjs.tiptap.pm.Node
import io.github.shijianjs.ktjs.tiptap.pm.Plugin
import io.github.shijianjs.ktjs.tiptap.pm.PluginKey
import io.github.shijianjs.ktjs.tiptap.pm.Schema
import io.github.shijianjs.ktjs.tiptap.pm.Transaction
import kotlin.js.JsAny
import kotlin.js.JsName
import kotlin.js.definedExternally

/**
 * The `@tiptap/core` module.
 *
 * The package is ESM with a CommonJS build, and `Editor` is a named export in both. Binding the
 * module as a namespace and reading `Editor` out of it keeps the import identical under either
 * resolution.
 */
@JsModule("@tiptap/core")
external object TiptapCoreModule {
    /** The `Editor` class. */
    @JsName("Editor")
    val EditorClass: JsAny

    /** The `createMappablePosition` helper. */
    @JsName("createMappablePosition")
    val createMappablePositionFn: (Double) -> MappablePosition

    /** The `getUpdatedPosition` helper. */
    @JsName("getUpdatedPosition")
    val getUpdatedPositionFn: (MappablePosition, Transaction) -> GetUpdatedPositionResult
}

private val constructEditor: (JsAny, EditorOptions) -> Editor =
    js("(cls, options) => new cls(options)")

/** Creates an editor from [options], which is what `new Editor({ … })` does. */
fun createEditor(options: EditorOptions): Editor =
    constructEditor(TiptapCoreModule.EditorClass, options)

/**
 * An editor instance, upstream `Editor`.
 *
 * ```kotlin
 * val editor = createEditor(editorOptions {
 *     element = host
 *     extensions = arrayOf(starterKit())
 *     content = "<p>Hello</p>"
 * })
 * editor.chain().focus().toggleBold().run()
 * ```
 *
 * The class needs a real element with a size and a caret, so it is meant for the browser.
 */
external class Editor {
    /** The options the editor was created with; [setOptions] replaces them. */
    var options: EditorOptions

    /** The extension manager, which knows every node, mark and extension. */
    val extensionManager: ExtensionManager

    /** The ProseMirror schema built from the extensions. */
    val schema: Schema

    /** Storage of every extension, keyed by extension name. */
    val storage: EditorStorage

    /** A unique id for this editor instance. */
    val instanceId: String

    /** Whether the editor currently holds the selection. */
    val isFocused: Boolean

    /** Whether the editor has finished initialising. */
    val isInitialized: Boolean

    /** Whether the content can be edited right now. */
    val isEditable: Boolean

    /** Whether [destroy] has already run. */
    val isDestroyed: Boolean

    /** Whether the document is empty. */
    val isEmpty: Boolean

    /** The ProseMirror view behind the editor. */
    val view: EditorView

    /** The ProseMirror state behind the editor. */
    val state: EditorState

    /** Position and range helpers, upstream `editor.utils`. */
    val utils: TiptapUtils

    /** Whether a transaction capture is currently running. */
    val isCapturingTransaction: Boolean

    // ---------------------------------------------------------------------------------------
    // Content
    // ---------------------------------------------------------------------------------------

    /** The document as HTML. */
    fun getHTML(): String

    /** The document as a ProseMirror JSON document. */
    fun getJSON(): JsAny

    /** The document as plain text, one block per line by default. */
    @JsName("getText")
    fun getText(): String

    /** [getText] with a block separator and custom serialisers. */
    @JsName("getText")
    fun getText(options: GetTextOptions): String

    /** Replaces the whole document. */
    fun setContent(content: JsAny, emitUpdate: Boolean? = definedExternally)

    // ---------------------------------------------------------------------------------------
    // Selection and attributes
    // ---------------------------------------------------------------------------------------

    /** Whether the given node or mark is active at the selection. */
    @JsName("isActive")
    fun isActiveNode(name: String, attributes: JsAny? = definedExternally): Boolean

    /** Whether a node or mark with the given attributes is active at the selection. */
    @JsName("isActive")
    fun isActiveAttributes(attributes: JsAny): Boolean

    /** The attributes of the node or mark at the selection. */
    fun getAttributes(nameOrType: JsAny): JsAny

    // ---------------------------------------------------------------------------------------
    // Commands
    // ---------------------------------------------------------------------------------------

    /** The registered commands, called one at a time. */
    val commands: TiptapSingleCommands

    /** Starts a command chain; [TiptapChainedCommands.run] dispatches it. */
    fun chain(): TiptapChainedCommands

    /** Starts a chain that only reports whether the commands would succeed. */
    fun can(): TiptapCanCommands

    /** The node at the first position matching [selector] and [attributes], if any. */
    @JsName("\$node")
    fun nodeAt(selector: String, attributes: JsAny? = definedExternally): NodePos?

    /** Every position matching [selector] and [attributes], or `null` when none match. */
    @JsName("\$nodes")
    fun nodesAt(selector: String, attributes: JsAny? = definedExternally): Array<NodePos>?

    /** The [NodePos] at an absolute document position. */
    @JsName("\$pos")
    fun posAt(pos: Int): NodePos

    /** The [NodePos] of the document root. */
    @JsName("\$doc")
    val docPos: NodePos

    // ---------------------------------------------------------------------------------------
    // Lifetime
    // ---------------------------------------------------------------------------------------

    /** Updates the options of a live editor. */
    fun setOptions(options: EditorOptions)

    /** Turns editing on or off. */
    fun setEditable(editable: Boolean, emitUpdate: Boolean? = definedExternally)

    /** Mounts the editor into another element. */
    fun mount(element: web.dom.Element)

    /** Removes the editor from the document, keeping the instance alive. */
    fun unmount()

    /** Captures the next transaction dispatched while [fn] runs. */
    fun captureTransaction(fn: () -> Unit): Transaction?

    /** Registers an extra ProseMirror plugin. */
    fun registerPlugin(plugin: Plugin, handlePlugins: ((Plugin, Array<Plugin>) -> Array<Plugin>)? = definedExternally): EditorState

    /** Unregisters a plugin by name, key, or a list of either. */
    @JsName("unregisterPlugin")
    fun unregisterPluginByName(name: String): EditorState?

    /** Unregisters a plugin by key. */
    @JsName("unregisterPlugin")
    fun unregisterPluginByKey(key: PluginKey): EditorState?

    /** Unregisters plugins by names or keys. */
    @JsName("unregisterPlugin")
    fun unregisterPlugins(keys: Array<JsAny>): EditorState?

    /** Destroys the editor and releases its DOM. */
    fun destroy()

    // ---------------------------------------------------------------------------------------
    // Events
    // ---------------------------------------------------------------------------------------

    /** Subscribes to an editor event; the payload carries the `editor` that fired it. */
    fun on(event: String, callback: (JsAny) -> Unit)

    /** Removes a listener registered with [on]. */
    fun off(event: String, callback: (JsAny) -> Unit)

    /** Fires an editor event. */
    fun emit(event: String, payload: JsAny)
}

/** Options for [Editor.getText], upstream `getText(options)`. */
external interface GetTextOptions {
    /** The string placed between block nodes. */
    var blockSeparator: String?

    /** Custom serialisers, keyed by node name. */
    var textSerializers: JsAny?
}

/** The extension manager of an editor, upstream `ExtensionManager`. */
external interface ExtensionManager {
    /** Every installed extension, flattened. */
    val extensions: Array<TiptapExtension>

    /** The base extensions, before sub-extensions are resolved. */
    val baseExtensions: Array<TiptapExtension>

    /** The commands every extension contributes, keyed by command name. */
    val commands: JsAny

    /** Every ProseMirror plugin the extensions registered. */
    val plugins: Array<Plugin>

    /** Every node and mark attribute an extension declares. */
    val attributes: Array<JsAny>

    /** Custom node views, keyed by node name. */
    val nodeViews: JsAny

    /** Custom mark views, keyed by mark name. */
    val markViews: JsAny

    /** Destroys the manager and cleans up its extension references. */
    fun destroy()
}

/** The per-extension storage of an editor, upstream `Storage`. */
external interface EditorStorage

/** Reads the storage entry named [name], or `null` when the extension is not installed. */
fun EditorStorage.get(name: String): JsAny? = storageGet(this, name)

private val storageGet: (EditorStorage, String) -> JsAny? = js("(storage, name) => storage[name] === undefined ? null : storage[name]")

/** `new Editor({ … })`, spelled as a function. */
fun tiptapEditor(options: EditorOptions): Editor = createEditor(options)

/** An extension instance, upstream `Extension`, `Node` or `Mark`. */
external interface TiptapExtension {
    /** The extension's name. */
    val name: String

    /** The extension's options after configuration. */
    val options: JsAny

    /** The extension's storage initialiser or storage object, depending on the extension. */
    val storage: JsAny?
}

/** An editor with the default options: no element, no content, no extensions. */
fun emptyTiptapEditor(): Editor = createEditor(editorOptions {})
