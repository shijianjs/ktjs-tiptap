---
sidebar_position: 2
title: Getting started
---

# Getting started

## Dependency

```kotlin
kotlin {
    js {
        binaries.executable()
        browser()
    }
    sourceSets {
        jsMain.dependencies {
            implementation("io.github.shijianjs:ktjs-tiptap:3.35.3-kt.1")
            // The public API exposes `kotlin-browser`'s `web.*` types, so a consumer must be able to
            // compile against them.
            implementation("org.jetbrains.kotlin-wrappers:kotlin-browser:2026.11.2")
        }
    }
}
```

Kotlin 2.5.0 or newer; the module emits ESM and targets `es2020`.

## Register the plugins

Tiptap has no plugin registry: **extensions are objects you pass in**. This wrapper ships StarterKit plus the official extension packages, all at the same upstream version:

```kotlin
import io.github.shijianjs.ktjs.tiptap.createEditor
import io.github.shijianjs.ktjs.tiptap.core.editorOptions
import io.github.shijianjs.ktjs.tiptap.core.starterKit
import io.github.shijianjs.ktjs.tiptap.extensions.highlight
import io.github.shijianjs.ktjs.tiptap.extensions.highlightOptions
import io.github.shijianjs.ktjs.tiptap.extensions.textAlign
import io.github.shijianjs.ktjs.tiptap.extensions.textAlignOptions
```

`StarterKit` bundles bold, italic, strike, code, underline, headings, blockquote, bullet and ordered lists, code block, hard break, horizontal rule, link, paragraph, document, text, undo/redo, dropcursor, gapcursor, list keymap and the trailing node. The separate packages wrapped are `@tiptap/extension-image`, `-table`, `-mention`, `-text-align`, `-highlight`, `-subscript`, `-superscript`, `-typography`, `-list` (`TaskList` / `TaskItem`) and `@tiptap/extensions` (`CharacterCount`, `Dropcursor`, `Focus`, `Gapcursor`, `Placeholder`, `Selection`, `TrailingNode`, `UndoRedo`). Each has a factory (`highlight(highlightOptions { multicolor = true })`) and every extension also accepts `configure` / `extend`. For `@tiptap/static-renderer`, `renderToHTMLString` / `renderToMarkdown` render without a DOM editor.

The paid part of the ecosystem lives under the `@tiptap-pro/*` scope on Tiptap's own registry, and it
is **not** wrapped — see [License](license.md).

```mermaid
flowchart LR
    OPT["editorOptions { element; content<br/>extensions = arrayOf(starterKit(…)) }"] --> ED["createEditor"]
    ED --> INIT["initialisation is async: isInitialized / the create event after setTimeout(0)"]
    ED --> CMD["chain().selectAll().toggleBold().run()"]
    ED --> OUT["getHTML() / getText()"]
```

## First call

```kotlin
import io.github.shijianjs.ktjs.tiptap.core.HeadingAttributes
import io.github.shijianjs.ktjs.tiptap.core.editorOptions
import io.github.shijianjs.ktjs.tiptap.core.headingOptions
import io.github.shijianjs.ktjs.tiptap.core.starterKit
import io.github.shijianjs.ktjs.tiptap.core.starterKitOptions
import io.github.shijianjs.ktjs.tiptap.createEditor

fun mount(host: web.html.HTMLElement) {
    val editor = createEditor(editorOptions {
        element = host
        content = "<p>Hello <strong>world</strong></p>"
        extensions = arrayOf(
            starterKit(starterKitOptions {
                heading = headingOptions { levels = arrayOf(1.0, 2.0, 3.0) }
            }),
        )
        onUpdate = { println(editor.getHTML()) }
    })

    // A chain runs several commands in one transaction.
    editor.chain().selectAll().toggleBold().run()
    editor.chain().selectAll().setHeading(HeadingAttributes(2.0)).run()

    println(editor.getText())
}
```

Tiptap is headless: the editor element is a bare contenteditable, so a page that wants borders,
spacing or typography supplies its own CSS. `injectCSS` (default `true`) only adds the bare minimum.

## Build and test

```bash
./gradlew build                     # compile, Detekt, browser tests
./gradlew :ktjs-tiptap:jsBrowserTest     # only the wrapper's browser tests
./gradlew :docs:docusaurusStart     # documentation dev server
./gradlew pagesSite                 # docs at /, demo at /demo/, Dokka at /api/
```
