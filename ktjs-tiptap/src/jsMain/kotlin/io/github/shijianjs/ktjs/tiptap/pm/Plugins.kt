package io.github.shijianjs.ktjs.tiptap.pm

import kotlin.js.JsAny
import kotlin.js.JsName

/** The `@tiptap/pm/keymap` module. */
@JsModule("@tiptap/pm/keymap")
external object PmKeymapModule {
    /** The `keymap` factory. */
    @JsName("keymap")
    val keymapFn: (JsAny) -> Plugin
}

/** The `@tiptap/pm/history` module. */
@JsModule("@tiptap/pm/history")
external object PmHistoryModule {
    /** The `history` plugin factory. */
    @JsName("history")
    val historyFn: (JsAny?) -> Plugin
}

/**
 * Creates a keymap plugin, upstream `keymap(bindings)`.
 *
 * [bindings] is a plain JS record mapping key descriptions to ProseMirror commands; commands are
 * functions over the editor state, so leaving the record as [JsAny] keeps the many binding shapes
 * expressible without a Kotlin wrapper per command.
 */
fun keymapPlugin(bindings: JsAny): Plugin = PmKeymapModule.keymapFn(bindings)

/** Creates an undo/redo history plugin, upstream `history(config?)`. */
fun historyPlugin(config: JsAny? = null): Plugin = PmHistoryModule.historyFn(config)
