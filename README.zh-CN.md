# ktjs-tiptap

<p align="center"><img src="docs/src/jsMain/resources/static/img/ktjs-tiptap-logo.svg" width="120" alt="ktjs-tiptap"></p>

Tiptap 的 Kotlin/JS 绑定 —— 无头富文本编辑器

封装覆盖 Tiptap 3.35.3：`@tiptap/core`（`Editor` 类、选项、内容访问、`$node` / `$nodes` / `$pos` / `$doc` 位置助手、`utils`、ProseMirror `schema` / `state` / `view` / `storage`、基于 `Plugin` / `PluginKey` 的插件注册、带类型的 `EditorProps` 与完整事件负载）与 `@tiptap/starter-kit`（作为可逐扩展开关的工厂）。官方扩展包也各自封装：image、table、mention、text-align、highlight、subscript、superscript、typography、list（任务列表）以及通用的 `@tiptap/extensions`；另外还有不含 React 的 `@tiptap/static-renderer` 入口（ProseMirror → HTML / markdown）。命令接口既写出 StarterKit 保证提供的那一套，也写出这些扩展的命令，每个扩展都支持 `configure` / `extend`。初始化是异步的，`create` 是事件、`isInitialized` 在下一个 tick 才翻转；内容在构造完立刻可读。demo 直接复刻 tiptap.dev 官网 Simple Editor 首页示例（含示例文档与工具栏）。封装到的部分都是 MIT；`@tiptap-pro/*` 商业扩展与 React / Vue 绑定有意不在范围内。

- 上游包：[`@tiptap/core`](https://github.com/ueberdosis/tiptap) 3.35.3
- 文档：https://shijianjs.github.io/ktjs-tiptap/
- 演示：https://shijianjs.github.io/ktjs-tiptap/demo/
- API：https://shijianjs.github.io/ktjs-tiptap/api/
- 英文说明：[README.md](README.md)

## 用法

```kotlin
implementation("io.github.shijianjs:ktjs-tiptap:3.35.3-kt.1")
```

## 构建

```bash
./gradlew build
./gradlew :ktjs-tiptap:jsBrowserTest
./gradlew :demo:e2eTest
./gradlew pagesSite
```

## 许可证

wrapper 与上游 `@tiptap/core` 同为 MIT；版权声明见文档的「许可证」页。
