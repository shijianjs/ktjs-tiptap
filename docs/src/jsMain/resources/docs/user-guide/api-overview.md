---
sidebar_position: 3
title: API overview
---

# API overview

## Package layout

| Package | Contents |
| --- | --- |
| `io.github.shijianjs.ktjs.tiptap` | `Editor`, `createEditor`, `tiptapEditor`, `emptyTiptapEditor`, `TiptapExtension`, `TiptapCoreModule` |
| `…tiptap.core` | `EditorOptions`, `editorOptions`, `ParseOptions`, `parseOptions`, `LinkAttributes`, `HeadingAttributes`, `CodeBlockAttributes`, `codeBlockAttributes`, `StarterKitOptions`, `starterKitOptions`, `starterKit`, `HeadingOptions`, `headingOptions`, `LinkOptions`, `StarterKitNames`, `TiptapChainedCommands`, `TiptapSingleCommands`, `TiptapCanCommands`, `TiptapExtensionChainedCommands`, `TiptapExtensionSingleCommands`, `TiptapExtensionCanCommands`, `TiptapEvents`, the event payloads, `NodePos`, `MappablePosition`, `TiptapUtils`, `createMappablePosition`, `getUpdatedPosition`, `configure`, `extend` |
| `…tiptap.pm` | `Schema`, `Node`, `Mark`, `NodeType`, `MarkType`, `Fragment`, `ResolvedPos`, `Slice`, `EditorState`, `Selection`, `NodeSelection`, `Plugin`, `PluginSpec`, `PluginKey`, `PluginView`, `EditorView`, `EditorProps`, `Decoration`, `DecorationSet`, `NodeView`, `Transaction`, `MapResult`, `editorProps`, `plugin`, `pluginKey`, `keymapPlugin`, `historyPlugin` |
| `…tiptap.extensions` | factories, options builders and helpers for `@tiptap/extension-image`, `-table`, `-mention`, `-text-align`, `-highlight`, `-subscript`, `-superscript`, `-typography`, `-list` and `@tiptap/extensions` |
| `…tiptap.staticrenderer` | `renderToHTMLString`, `renderToMarkdown`, `StaticHtmlRenderOptions`, `StaticEditorOptions` |

```mermaid
flowchart LR
    EXT["starterKit(starterKitOptions { … })"] --> ED["Editor"]
    ED --> CH["chain() → TiptapChainedCommands<br/>every method returns the chain, run() dispatches"]
    ED --> CM["commands → TiptapSingleCommands<br/>one call, boolean result"]
    ED --> CAN["can() → TiptapCanCommands<br/>asks, dispatches nothing"]
```

## Conventions this wrapper follows

- **Three command shapes, three interfaces.** Upstream derives every command type from the installed
  extensions, via one big union. The wrapper declares the StarterKit set and the extension commands
  explicitly: `chain()` answers `TiptapChainedCommands` (every method returns the chain, `run()`
  dispatches), `commands` answers `TiptapSingleCommands` (one call, boolean result), and `can()`
  answers `TiptapCanCommands` (boolean per command, nothing dispatched). Extension commands
  (`setImage`, `insertTable`, `toggleTaskList`, `setTextAlign`, `toggleHighlight`, …) are inherited
  from `TiptapExtensionChainedCommands` / `TiptapExtensionSingleCommands` / `TiptapExtensionCanCommands`
  and exist at runtime only when the matching extension is installed.
- **Initialisation is asynchronous.** Tiptap finishes in a `setTimeout(…, 0)`, which sets
  `isInitialized` and emits `create`. Listen for the event or check the flag after a macrotask;
  reading content right after construction already works, because the document is built eagerly.
- **Options are `unsafeJso` builders.** `editorOptions`, `parseOptions`, `starterKitOptions`,
  `headingOptions` leave unassigned fields absent rather than `null`, so Tiptap's own defaults apply.
- **StarterKit and extension packages are factories.** `starterKit(options)` calls
  `StarterKit.configure(options)` and hands back the configured extension; each extension package has
  a factory (`image()`, `tableCell()`, `highlight(highlightOptions { multicolor = true })`, …) and
  `TiptapExtension.configure` / `extend` cover the generic case.
- **Positions and ProseMirror types are first class.** `editor.nodeAt("heading")` returns a `NodePos`,
  `editor.posAt(pos)` / `editor.docPos` wrap the other position helpers, and `editor.schema`,
  `editor.state`, `editor.view`, `editor.storage` expose typed ProseMirror objects. `registerPlugin`
  takes a `Plugin` built with `plugin { … }` and a `PluginKey` created with `pluginKey("…")`.
- **Commands that a configuration removed do not exist.** With `bold = false`, `editor.commands.toggleBold`
  is `undefined`; the wrapper cannot type that away, so guard it with `can()` / a runtime check.

## What is deliberately typed loosely

| Member | Kotlin type | Why |
| --- | --- | --- |
| `EditorOptions.content` | `JsAny?` | upstream is `string \| JSONContent \| JSONContent[] \| null`; strings and arrays are `JsAny` already |
| `EditorOptions.extensions` | `Array<TiptapExtension>` | an extension instance, one opaque type for every `@tiptap/extension-*` package |
| `EditorOptions.editorProps` | `EditorProps?` | typed attributes / handlers / nodeViews builders; `handleDOMEvents` and the long tail stay `JsAny` |
| `EditorOptions.autofocus` | `JsAny?` | `'start' \| 'end' \| 'all' \| number \| boolean \| null` |
| `EditorOptions.enableInputRules` / `enablePasteRules` | `JsAny?` | `boolean \| string[] \| { … }` |
| `Editor.getJSON()` | `JsAny` | a ProseMirror document tree |
| event payloads | typed interfaces | `UpdatePayload`, `ContentErrorPayload`, …; `on(event, callback)` still takes `(JsAny) -> Unit` for arbitrary names |
| `@tiptap/pm` beyond the wrapped types | `JsAny` | tables / schema-list / inputrules / dropcursor / gapcursor / suggestion are not wrapped |

Every row is a real upstream shape, and each is recorded in `docs/development/technical-decisions.md`.
