---
slug: /intro
sidebar_position: 1
title: 简介
---

# 简介

`ktjs-tiptap` 是 [Tiptap](https://github.com/ueberdosis/tiptap) 生态里 `@tiptap/core` 3.35.3 的 Kotlin/JS wrapper：上游
`.d.ts` 里的每个类型和成员都落成可被编译器检查的 `external` 声明，不靠 `dynamic` 兜底。

封装覆盖 Tiptap 3.35.3（所有包都是 MIT）：`@tiptap/core` 的 `Editor` 类及其选项（含带类型的 `EditorProps` 与 `TextDirection`）、内容访问（`getHTML` / `getJSON` / `getText` / `setContent`）、位置助手（`$node` / `$nodes` / `$pos` / `$doc`，Kotlin 侧叫 `nodeAt` / `nodesAt` / `posAt` / `docPos`）、`utils`、ProseMirror `schema` / `state` / `view` / `storage`、基于 `Plugin` / `PluginKey` 的插件注册以及完整事件负载。命令集既包含 StarterKit 那一套，也包含各扩展的命令。StarterKit 封装成工厂（`starterKit`）并带逐扩展开关；官方扩展包 —— image、table、mention、text-align、highlight、subscript、superscript、typography、list（任务列表）以及通用的 `@tiptap/extensions` —— 各自有工厂、选项 builder 与 `configure` / `extend`。`@tiptap/static-renderer` 封装了 HTML 字符串与 markdown 输出。React / Vue 绑定与 `@tiptap-pro/*` 有意不在范围内。

## 封装了哪些包

| 模块 | Gradle 坐标 | 上游 |
| --- | --- | --- |
| `ktjs-tiptap` | `io.github.shijianjs:ktjs-tiptap` | `@tiptap/core`、`@tiptap/starter-kit`、已封装的 `@tiptap/extension-*`、`@tiptap/extensions`、`@tiptap/pm`、`@tiptap/static-renderer`，统一 3.35.3 |

一个 npm scope、一个 Gradle 模块、一个 Kotlin 包根（`io.github.shijianjs.ktjs.tiptap`），下面分 `core`（选项、命令、StarterKit、事件、位置）、`pm`（ProseMirror 类型与插件）、`extensions`（扩展包）与 `staticrenderer` 子包。

```mermaid
flowchart TB
  NPM["npm：@tiptap/* 3.35.3"] --> ED["Editor<br/>选项、挂载、内容读写、位置助手"]
  NPM --> CMD["命令<br/>StarterKit + 扩展命令"]
  NPM --> EVT["事件<br/>带类型的负载"]
  NPM --> SK["starterKit(options)<br/>+ 扩展工厂"]
  NPM --> SSR["static-renderer<br/>HTML / markdown"]
  ED --> K["io.github.shijianjs.ktjs.tiptap<br/>（core / pm / extensions / staticrenderer）"]
  CMD --> K
  EVT --> K
  SK --> K
  SSR --> K
  K --> D["演示页：官网 Simple Editor 示例直译"]
```

三种命令形态决定了页面怎么写：`chain` 用于必须作为一步撤销的命令串，`commands` 用于单次立即执行，
`can` 用于判断某个按钮该不该可点。

## 许可证

wrapper 自身是 MIT。上游 `@tiptap/core` 的许可证与 wrapper 不同，商用前请读
[许可证说明](license.md)。

## 接下来

- [快速开始](getting-started.md) — 加依赖、写第一个调用、跑构建。
- [API 概览](api-overview.md) — 包结构、类型映射约定、常用写法。
- [演示页](demo.md) — 浏览器里直接看效果。
