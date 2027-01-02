---
sidebar_position: 3
title: API 概览
---

# API 概览

## 包结构

| 包 | 内容 |
| --- | --- |
| `io.github.shijianjs.ktjs.tiptap` | `Editor`、`createEditor`、`tiptapEditor`、`emptyTiptapEditor`、`TiptapExtension`、`TiptapCoreModule` |
| `…tiptap.core` | `EditorOptions`、`editorOptions`、`ParseOptions`、`parseOptions`、`LinkAttributes`、`HeadingAttributes`、`CodeBlockAttributes`、`codeBlockAttributes`、`StarterKitOptions`、`starterKitOptions`、`starterKit`、`HeadingOptions`、`headingOptions`、`LinkOptions`、`StarterKitNames`、`TiptapChainedCommands`、`TiptapSingleCommands`、`TiptapCanCommands`、`TiptapExtensionChainedCommands`、`TiptapExtensionSingleCommands`、`TiptapExtensionCanCommands`、`TiptapEvents`、各事件负载、`NodePos`、`MappablePosition`、`TiptapUtils`、`createMappablePosition`、`getUpdatedPosition`、`configure`、`extend` |
| `…tiptap.pm` | `Schema`、`Node`、`Mark`、`NodeType`、`MarkType`、`Fragment`、`ResolvedPos`、`Slice`、`EditorState`、`Selection`、`NodeSelection`、`Plugin`、`PluginSpec`、`PluginKey`、`PluginView`、`EditorView`、`EditorProps`、`Decoration`、`DecorationSet`、`NodeView`、`Transaction`、`MapResult`、`editorProps`、`plugin`、`pluginKey`、`keymapPlugin`、`historyPlugin` |
| `…tiptap.extensions` | `@tiptap/extension-image`、`-table`、`-mention`、`-text-align`、`-highlight`、`-subscript`、`-superscript`、`-typography`、`-list` 与 `@tiptap/extensions` 的工厂、选项 builder 与辅助函数 |
| `…tiptap.staticrenderer` | `renderToHTMLString`、`renderToMarkdown`、`StaticHtmlRenderOptions`、`StaticEditorOptions` |

```mermaid
flowchart LR
    EXT["starterKit(starterKitOptions { … })"] --> ED["Editor"]
    ED --> CH["chain() → TiptapChainedCommands<br/>每个方法返回链，run() 提交"]
    ED --> CM["commands → TiptapSingleCommands<br/>一次调用，返回 boolean"]
    ED --> CAN["can() → TiptapCanCommands<br/>只问不提交"]
```

## 本 wrapper 的约定

- **三种命令形态，三个接口。** 上游用一个巨大的联合类型从已安装扩展推导命令类型；wrapper 把
  StarterKit 与各扩展的命令显式写出来：`chain()` 返回 `TiptapChainedCommands`（每个方法都返回链本身，
  `run()` 提交）、`commands` 返回 `TiptapSingleCommands`（单次调用、布尔结果）、`can()` 返回
  `TiptapCanCommands`（每条命令返回布尔、不提交任何东西）。扩展命令（`setImage`、`insertTable`、
  `toggleTaskList`、`setTextAlign`、`toggleHighlight` 等）继承自 `TiptapExtensionChainedCommands` /
  `TiptapExtensionSingleCommands` / `TiptapExtensionCanCommands`，运行时只在装了对应扩展时存在。
- **初始化是异步的。** Tiptap 在 `setTimeout(…, 0)` 里收尾，`isInitialized` 与 `create` 事件都在那里发生。
  监听事件或在下一个宏任务里读标志；构造完立刻读内容是可行的，因为文档是同步建的。
- **选项都是 `unsafeJso` builder。** `editorOptions`、`parseOptions`、`starterKitOptions`、
  `headingOptions` 让没赋值的字段「缺席」而不是 `null`，这样 Tiptap 自己的默认值才会生效。
- **StarterKit 与扩展包都是工厂。** `starterKit(options)` 内部调 `StarterKit.configure(options)` 返回配置好的
  扩展；每个扩展包都有工厂（`image()`、`tableCell()`、`highlight(highlightOptions { multicolor = true })` 等），
  通用的部分由 `TiptapExtension.configure` / `extend` 覆盖。
- **位置助手与 ProseMirror 类型是一等公民。** `editor.nodeAt("heading")` 返回 `NodePos`，`editor.posAt(pos)` /
  `editor.docPos` 封装其余位置助手；`editor.schema`、`editor.state`、`editor.view`、`editor.storage` 给出带类型的
  ProseMirror 对象。`registerPlugin` 接收 `plugin { … }` 构造的 `Plugin` 与 `pluginKey("…")` 创建的 `PluginKey`。
- **被配置移除的命令并不存在。** `bold = false` 之后 `editor.commands.toggleBold` 是 `undefined`；wrapper 无法
  在类型上抹掉这件事，因此要用 `can()` 或运行时判断。

## 有意放宽的类型

| 成员 | Kotlin 类型 | 原因 |
| --- | --- | --- |
| `EditorOptions.content` | `JsAny?` | 上游是 `string \| JSONContent \| JSONContent[] \| null`；字符串与数组本身就是 `JsAny` |
| `EditorOptions.extensions` | `Array<TiptapExtension>` | 扩展实例，所有 `@tiptap/extension-*` 共用一个不透明类型 |
| `EditorOptions.editorProps` | `EditorProps?` | attributes / handlers / nodeViews 带 builder；`handleDOMEvents` 与长尾项保持 `JsAny` |
| `EditorOptions.autofocus` | `JsAny?` | `'start' \| 'end' \| 'all' \| number \| boolean \| null` |
| `EditorOptions.enableInputRules` / `enablePasteRules` | `JsAny?` | `boolean \| string[] \| { … }` |
| `Editor.getJSON()` | `JsAny` | ProseMirror 文档树 |
| 事件负载 | 具体接口 | `UpdatePayload`、`ContentErrorPayload` 等；按任意事件名调 `on(event, callback)` 时仍是 `(JsAny) -> Unit` |
| `@tiptap/pm` 未封装的类型 | `JsAny` | tables / schema-list / inputrules / dropcursor / gapcursor / suggestion 不单独封装 |

每一行都是上游真实形状，均记在 `docs/development/technical-decisions.md`。
