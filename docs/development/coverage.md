# API Coverage

## 来源与范围

- 来源：https://github.com/ueberdosis/tiptap
- 包：`@tiptap/core` 3.35.3、`@tiptap/starter-kit` 3.35.3、`@tiptap/extension-*` 3.35.3、`@tiptap/extensions` 3.35.3、`@tiptap/pm` 3.35.3、`@tiptap/static-renderer` 3.35.3
- 参考声明：`npm pack <包>@3.35.3` 解包后的 `dist/*.d.ts`，以及 `build/js/node_modules/@tiptap/**` 中实际安装的声明
- 核对日期：2026-12-31
- 范围：`Editor` 类的公开成员、`EditorOptions` 与 `StarterKitOptions` 的选项、StarterKit 与已封装扩展的命令集
  （按 `chain` / `commands` / `can` 三种形态各计一份）、事件名与负载、ProseMirror 常用类型、扩展包与 static renderer。
  `@tiptap-pro/*` 商业扩展、`@tiptap/react` / `@tiptap/vue-*` 绑定不在范围（理由见排除表）。

## 统计

| 状态 | 数量 |
|---|---:|
| 总计 | 96 |
| 已完成 | 91 |
| 明确不做 | 5 |
| 待完成 | 0 |

## 明确不做

| 名称 | 排除理由 |
|---|---|
| `@tiptap-pro/*` 及 Tiptap Cloud | 商业订阅功能，发布在 Tiptap 自家 registry（`registry.tiptap.dev`），需要付费 token 才能安装；本仓库只封装开源免费部分 |
| `@tiptap/react` / `@tiptap/vue-*` 绑定，以及 static-renderer 的 React / Vue 输出 | 面向 React/Vue 组件树与组件渲染，Kotlin/JS 项目用不到；封装它们等于引入另一套框架适配 |
| `Editor` 的私有成员（`commandManager`、`css`、`createView`、`dispatchTransaction` 等 14 项） | 上游标为 `private`，是编辑器内部实现，不是公开契约 |
| `commandManager` / `createCan` / `createFakeChain` 等扩展作者用的底层接口 | 面向编写扩展的人，不是编辑器使用者的接口；需要时可直接用 `js(...)` 取 |
| `@tiptap/pm` 中未单独封装的子包（`tables`、`schema-list`、`inputrules`、`dropcursor`、`gapcursor`、`suggestion` 等） | 已封装 model / state / view / transform / keymap / history 的常用类型，其余保持 `JsAny`，避免把整个 ProseMirror 生态再包一遍 |

## 待完成

无。

## 已完成的部分（计数口径）

已完成 91 项，均可在模块源码中找到对应声明并通过浏览器测试：

- `Editor` 的实例成员：`options`、`extensionManager`、`schema`、`storage`、`instanceId`、`isFocused`、
  `isInitialized`、`isEditable`、`isDestroyed`、`isEmpty`、`view`、`state`、`getHTML`、`getJSON`、
  `getText`（两个重载）、`setContent`、`isActive`（两个重载）、`getAttributes`、`commands`、`chain`、
  `can`、`setOptions`、`setEditable`、`mount`、`unmount`、`captureTransaction`、`registerPlugin`、
  `unregisterPlugin`（名字 / key / 列表三个重载）、`destroy`、`on`、`off`、`emit`，以及
  `$node` / `$nodes` / `$pos` / `$doc` 位置助手（Kotlin 侧为 `nodeAt` / `nodesAt` / `posAt` / `docPos`）与 `utils`；
- `EditorOptions` 与 `ParseOptions` 的字段（`element`、`content`、`extensions`、`schemaSpec`、`injectCSS`、
  `injectNonce`、`editable`、`textDirection`、`autofocus`、`editorProps`、`parseOptions`、
  `coreExtensionOptions`、`enableInputRules`、`enablePasteRules`、`enableCoreExtensions`、
  `enableContentCheck`、`emitContentError`、`enableExtensionDispatchTransaction`、全部生命周期回调与 `onPaste` / `onDrop` / `onDelete`）；
- 带类型的 `EditorProps`（attributes、handlers、nodeViews、transform 系列、clipboard 等）；
- `StarterKitOptions` 的 22 个开关、`HeadingOptions.levels`、`LinkOptions`、`starterKit()` 工厂与 `configure` / `extend`；
- `NodePos`、`MappablePosition`、`GetUpdatedPositionResult`、`TiptapUtils`；
- ProseMirror 常用类型：`Schema`、`Node`、`Mark`、`NodeType`、`MarkType`、`Fragment`、`ResolvedPos`、`Slice`、
  `EditorState`、`Selection`、`NodeSelection`、`Plugin`、`PluginSpec`、`PluginKey`、`PluginView`、`EditorView`、
  `Decoration`、`DecorationSet`、`NodeView`、`Transaction`、`MapResult`；`keymapPlugin` 与 `historyPlugin`；
- 命令集：StarterKit 38 条 + 扩展 33 条（image 1、table 19、highlight 3、subscript 3、superscript 3、text-align 3、taskList 1）× 三种形态；
- 属性类型 `LinkAttributes`、`HeadingAttributes`、`CodeBlockAttributes`、`HighlightAttributes`、`SetImageOptions`、
  `InsertTableOptions`、`CellSelectionOptions` 等；
- 扩展包封装：`@tiptap/extension-image`、`-table`、`-mention`、`-text-align`、`-highlight`、`-subscript`、
  `-superscript`、`-typography`、`-list`（`TaskList` / `TaskItem`）与 `@tiptap/extensions`（`CharacterCount`、
  `Dropcursor`、`Focus`、`Gapcursor`、`Placeholder`、`Selection`、`TrailingNode`、`UndoRedo`），各带 options builder 与工厂；
- `@tiptap/static-renderer`：`renderToHTMLString`（`pm/html-string`）与 `renderToMarkdown`（`pm/markdown`）；
- 事件名 `TiptapEvents`（15 个）与各类负载接口（`EditorLifecyclePayload`、`UpdatePayload`、`SelectionUpdatePayload`、
  `BeforeTransactionPayload`、`TransactionPayload`、`FocusPayload`、`BlurPayload`、`ContentErrorPayload`、
  `PastePayload`、`DropPayload`、`DeletePayload`）；
- demo：直接复刻 tiptap.dev 官网 Simple Editor 首页示例（官方示例文档、工具栏分组、菜单、链接面板、明暗主题）。

数据类型（`TiptapExtension`、`Editor` 相关的不透明类型）是选项与命令的一部分，不单独计入上面的 96 项。
