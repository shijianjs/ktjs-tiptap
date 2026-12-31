---
sidebar_position: 1
title: Building and testing
---

# Building and testing

This page is for people changing the `ktjs-tiptap` repository. If you only consume the wrapper, you
do not need anything on this page.

## Requirements

- JDK 21 or newer; the Gradle wrapper is checked in (9.4.1).
- Node and npm are downloaded and driven by the Kotlin Gradle plugin; `kotlin.js.yarn=false` keeps npm.
- Chromium is downloaded by Playwright the first time a browser test runs.

## Build and test

```bash
./gradlew build                     # compile, Detekt, browser tests
./gradlew :ktjs-tiptap:jsBrowserTest
./gradlew :demo:e2eTest             # Playwright against the bundled demo page
./gradlew :docs:docusaurusBuild     # documentation site
./gradlew pagesSite                 # docs at /, demo at /demo/, Dokka at /api/
```

`build` does not run the demo's end-to-end suite or assemble the Pages site: both need a browser and
are separate CI steps.

## Develop

```bash
./gradlew :docs:docusaurusStart          # dev server for this site
./gradlew :demo:jsBrowserDevelopmentRun  # dev server for the demo page
```

Docusaurus watches the site directory, so Markdown edits reload; Kotlin changes need
`./gradlew :docs:docusaurusSite` first, because the site imports the compiled module.

## Repository layout

| Path | Contents |
| --- | --- |
| `package.json` | the only place npm versions are declared (Dependabot maintains it) |
| `wrapper-revisions.properties` | the per-module `-kt.N` revision |
| `ktjs-tiptap/src/jsMain/kotlin` | wrapper declarations |
| `ktjs-tiptap/src/jsTest/kotlin` | browser tests for them |
| `demo/src/jsMain` | the demo page and its Kotlin entry point |
| `docs/src/jsMain/kotlin` | site configuration and sidebars |
| `docs/src/jsMain/resources` | Markdown pages, MDX landing page, CSS, translations |

## Lock file

npm dependencies are resolved once for the whole workspace and pinned in
`kotlin-js-store/package-lock.json`. After adding or upgrading an npm dependency — or changing a
module's version — regenerate it:

```bash
./gradlew kotlinUpgradePackageLock
```

CI verifies the committed file, so a forgotten regeneration fails the build rather than drifting.

## More development docs

- `docs/development/coverage.md`: what is wrapped and what is deliberately left out.
- `docs/development/technical-decisions.md`: the modelling choices behind the declarations.
