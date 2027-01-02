# TODO

## ktjs-tiptap 上游 API 对齐

把上游 `@tiptap/core` 3.35.3-kt.1 的类型声明逐个落成 Kotlin/JS 声明，并让 demo、文档、
测试与之一致。

- 总计：96
- 已完成：91
- 明确不做：5
- 待完成：0

详细清单：[coverage.md](docs/development/coverage.md)
技术决策：[technical-decisions.md](docs/development/technical-decisions.md)

### 当前待办

无。

### 明确不做（记录在案）

- `@tiptap-pro/*` 及 Tiptap Cloud：商业订阅功能，本仓库只封装开源免费部分。
- `@tiptap/react` / `@tiptap/vue-*` 绑定，以及 `@tiptap/static-renderer` 的 React / Vue 输出：面向组件树，Kotlin/JS 项目用不到。
- `Editor` 的私有成员（`commandManager`、`css`、`createView`、`dispatchTransaction` 等）：上游标为 `private`，不是公开契约。
- 扩展作者用的底层接口（`commandManager` / `createCan` / `createFakeChain` 等）：面向编写扩展的人，不是编辑器使用者的接口；需要时可直接用 `js(...)` 取。
- `@tiptap/pm` 中未单独封装的 ProseMirror 子包（`tables`、`schema-list`、`inputrules`、`dropcursor`、`gapcursor`、`suggestion` 等）：已封装 model / state / view / transform / keymap / history 的常用类型，其余保持 `JsAny`。

### 注意事项

- 上游 `@tiptap/core`、`@tiptap/starter-kit` 与各 `@tiptap/extension-*` 都是 MIT；付费的 `@tiptap-pro/*` 不在范围内，构建里也没有引用。
- 编辑器是「无头」的：它只给出 contenteditable，页面要自己提供排版样式；`injectCSS` 只补最小样式。
- 初始化在 `setTimeout(…, 0)` 里收尾，`isInitialized` 与 `create` 事件都在那时发生；内容在构造完立刻可读。
- 被 `starterKitOptions` 关掉的扩展，其命令在运行时是 `undefined`：`bold = false` 后再调 `toggleBold` 会抛 TypeError，测试用运行时 `typeof` 断言这一点。
- 代码块的语言落到 `class="language-…"`，不是 `data-language`。
- 扩展命令（`setImage`、`insertTable`、`toggleTaskList`、`setTextAlign` 等）同样只在装了对应扩展的编辑器上存在；测试覆盖了各扩展的可运行组合。
- `editor.isActive(name, attributes)` 对部分属性（例如 `textAlign: null`）并不总能给出预期结果；demo 的文本对齐激活态改为读取 `getAttributes(...).textAlign`，测试按这一行为写。
- 演示页的工具栏按钮靠 `focus()` 恢复编辑器自身的选区，因此 e2e 用编辑器自己的 `Control+a` 绑定选区，而不是从外部设 DOM range。
- 演示页的 `@tiptap/core` 与全部扩展保持同一上游版本（3.35.3），打包成一个 Gradle 模块 `ktjs-tiptap`；新增扩展只需在 `package.json` 与模块 `build.gradle.kts` 的 `npm(...)` 列表里登记。
- 演示页直接复刻 `https://tiptap.dev/product/editor` 的 Simple Editor 示例，示例文档来自官方模板，并提供中文译文随语言切换；图片使用本地副本 `demo/src/jsMain/resources/images/tiptap-ui-placeholder-image.jpg`，避免离线或代理环境下的外部请求。
