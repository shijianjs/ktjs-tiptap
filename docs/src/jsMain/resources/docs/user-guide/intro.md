---
slug: /intro
sidebar_position: 1
title: Introduction
---

# Introduction

`ktjs-tiptap` is a Kotlin/JS wrapper for [`@tiptap/core`](https://github.com/ueberdosis/tiptap) from [Tiptap](https://github.com/ueberdosis/tiptap) 3.35.3: every type and member of
the upstream `.d.ts` files becomes an `external` declaration the compiler checks, with no
`dynamic` fallback.

The wrapper covers Tiptap 3.35.3 (all packages MIT): `@tiptap/core` with the `Editor` class, its options (including typed `EditorProps` and `TextDirection`), content access (`getHTML` / `getJSON` / `getText` / `setContent`), the position helpers (`$node` / `$nodes` / `$pos` / `$doc` as `nodeAt` / `nodesAt` / `posAt` / `docPos`), `utils`, ProseMirror `schema` / `state` / `view` / `storage`, plugin registration with `Plugin` / `PluginKey`, and the full event payloads. The command set covers both the StarterKit set and the extension commands. StarterKit is wrapped as a factory (`starterKit`) with per-extension switches, and the official extension packages — image, table, mention, text-align, highlight, subscript, superscript, typography, list (task lists) and the general `@tiptap/extensions` set — each have their own factory, options builder and `configure` / `extend`. `@tiptap/static-renderer` is wrapped for its HTML-string and markdown output. The React / Vue bindings and `@tiptap-pro/*` are deliberately out of scope.

## What is wrapped

| Module | Gradle artifact | Upstream |
| --- | --- | --- |
| `ktjs-tiptap` | `io.github.shijianjs:ktjs-tiptap` | `@tiptap/core`, `@tiptap/starter-kit`, the wrapped `@tiptap/extension-*` packages, `@tiptap/extensions`, `@tiptap/pm` and `@tiptap/static-renderer` — all 3.35.3 |

One npm scope, one Gradle module, one Kotlin package root (`io.github.shijianjs.ktjs.tiptap`) with `core` (options, commands, StarterKit, events, positions), `pm` (ProseMirror types, plugins), `extensions` (the extension packages) and `staticrenderer` sub-packages.

```mermaid
flowchart TB
  NPM["npm: @tiptap/* 3.35.3"] --> ED["Editor<br/>options, mount, content access, positions"]
  NPM --> CMD["commands<br/>StarterKit + extension commands"]
  NPM --> EVT["events<br/>typed payloads"]
  NPM --> SK["starterKit(options)<br/>+ extension factories"]
  NPM --> SSR["static-renderer<br/>HTML / markdown"]
  ED --> K["io.github.shijianjs.ktjs.tiptap<br/>(core / pm / extensions / staticrenderer)"]
  CMD --> K
  EVT --> K
  SK --> K
  SSR --> K
  K --> D["demo: official Simple Editor translation"]
```

The three command shapes are the part that decides how a page is written: `chain` for a run of
commands that must undo as one step, `commands` for a single immediate call, `can` to ask whether a
button should be enabled at all.

## License

The wrapper itself is MIT. The upstream `@tiptap/core` license differs from it — read the
[license notes](license.md) before shipping it commercially.

## Where to go next

- [Getting started](getting-started.md) — add the dependency, make the first call, run the build.
- [API overview](api-overview.md) — package layout, type mapping conventions, common patterns.
- [Demo](demo.md) — see it running in the browser.
