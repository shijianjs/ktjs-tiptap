---
sidebar_position: 4
title: 演示页
---

# 演示页

演示页：[https://shijianjs.github.io/ktjs-tiptap/demo/](https://shijianjs.github.io/ktjs-tiptap/demo/)

编辑页直接复刻 [tiptap.dev/product/editor](https://tiptap.dev/product/editor) 的官方 Simple
Editor 示例：同一份示例文档（开头的引用块、"Getting started"、CLI 代码块、Features、图片、列表、
任务列表与结尾的 "Make it your own"），同一组工具栏（历史、标题与列表菜单、引用与代码块、各类标记、
高亮、链接、上下标、对齐、图片上传与暗色切换），以及同样的明暗卡片。文档就是 `OFFICIAL_CONTENT`，
从官方模板复制而来，并提供中文译文（`OFFICIAL_CONTENT_ZH`），页面会随语言切换显示对应译文；图片地址指向本地副本
（`demo/src/jsMain/resources/images/tiptap-ui-placeholder-image.jpg`），离线也能打开。

```mermaid
flowchart LR
  TOOLBAR["工具栏按钮与菜单"] -->|"chain().focus()…run()"| ED["Editor<br/>（无头）"]
  ED -->|"getAttributes / isActive"| STATE["按钮激活态"]
  STATE --> TOOLBAR
  ED -->|"setImage / toggleTaskList / setTextAlign / …"| EXT["扩展包<br/>image、list、text-align、highlight、…"]
  ED -->|"官方示例 JSON"| DOC["OFFICIAL_CONTENT"]
```

工具栏从头到尾走 wrapper 的命令链：`toggleBold`、`toggleItalic`、`toggleStrike`、`toggleCode`、
`toggleUnderline`、`toggleHighlight`、`toggleSuperscript`、`toggleSubscript`、`toggleBlockquote`、
`toggleCodeBlock`、`toggleBulletList`、`toggleOrderedList`、`toggleTaskList`、`setHeading`、
`setParagraph`、`setTextAlign`、`setLink` / `unsetLink`、`setImage`、`undo` / `redo`，外加链接面板与
本地图片选择。外壳的语言开关会改写工具栏与菜单标签，并在不重建编辑器的前提下把示例文档切换为英文原文或中文译文。

API 文档在 [https://shijianjs.github.io/ktjs-tiptap/api/](https://shijianjs.github.io/ktjs-tiptap/api/)，由 Dokka 从已发布模块生成。
