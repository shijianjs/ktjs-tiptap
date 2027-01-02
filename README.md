# ktjs-tiptap

<p align="center"><img src="docs/src/jsMain/resources/static/img/ktjs-tiptap-logo.svg" width="120" alt="ktjs-tiptap"></p>

Kotlin/JS bindings for Tiptap — headless rich text editor

The wrapper covers Tiptap 3.35.3: `@tiptap/core` (the `Editor` class, its options, content access, the `$node` / `$nodes` / `$pos` / `$doc` position helpers, `utils`, ProseMirror `schema` / `state` / `view` / `storage`, plugin registration with `Plugin` / `PluginKey`, typed `EditorProps`, and the full event payloads) and `@tiptap/starter-kit` (as a factory with per-extension switches). It also wraps the official extension packages — image, table, mention, text-align, highlight, subscript, superscript, typography, list (task lists) and the general `@tiptap/extensions` set — plus the non-React `@tiptap/static-renderer` entry points (ProseMirror → HTML / markdown). The command interfaces spell out both the StarterKit set and the extension commands, and `configure` / `extend` are available on every extension. Initialisation is asynchronous, so `create` is an event and `isInitialized` flips on the next tick; content is readable immediately after construction. The demo translates the official tiptap.dev Simple Editor sample, including its document and toolbar. Everything wrapped is MIT; the `@tiptap-pro/*` commercial extensions and the React / Vue bindings are deliberately out of scope.

- Upstream package: [`@tiptap/core`](https://github.com/ueberdosis/tiptap) 3.35.3
- Docs: https://shijianjs.github.io/ktjs-tiptap/
- Demo: https://shijianjs.github.io/ktjs-tiptap/demo/
- API: https://shijianjs.github.io/ktjs-tiptap/api/
- 中文说明：[README.zh-CN.md](README.zh-CN.md)

## Usage

```kotlin
implementation("io.github.shijianjs:ktjs-tiptap:3.35.3-kt.1")
```

## Build

```bash
./gradlew build
./gradlew :ktjs-tiptap:jsBrowserTest
./gradlew :demo:e2eTest
./gradlew pagesSite
```

## License

The wrapper is MIT, same as the upstream `@tiptap/core` — see the "License" page of the docs.
