<div align="center">

<img src="assets/banner.png" alt="LifeOS Mentor Banner" width="100%"/>

<br/><br/>

[![Release](https://img.shields.io/github/v/release/libaijinb/LifeOS-Mentor?style=for-the-badge&color=0EA5E9&label=Release)](https://github.com/libaijinb/LifeOS-Mentor/releases/latest)
[![APK Size](https://img.shields.io/badge/APK%20Size-8.96%20MB-10B981?style=for-the-badge)](#)
[![Stack](https://img.shields.io/badge/Android-Kotlin%20%2B%20Compose-7C83FD?style=for-the-badge)](#)
[![Tests](https://img.shields.io/badge/Unit%20Tests-61%2F61%20Passing-34D399?style=for-the-badge)](#)
[![License](https://img.shields.io/github/license/libaijinb/LifeOS-Mentor?style=for-the-badge&color=475569)](LICENSE)

**An 8.96 MB Native Android AI Personal Growth OS Built Around "Unity of Knowledge and Action"**  
*Stop hoarding notes that gather dust. From PDF/Markdown import, offline Markmap mind maps, and source-grounded SSE action guides to daily execution & bi-directional Obsidian sync—turn what you read into what you actually do.*

[简体中文](README.md) · [English](README_EN.md) · [Download 8.96 MB Fast APK](https://github.com/libaijinb/LifeOS-Mentor/releases/latest)

</div>

---

## Why Do You Save Dozens of Books & Articles Yet Change Nothing Months Later?

- **Notes pile up, behavior stays flat**: Traditional note apps only handle *storage*—without converting concepts into daily actions and habits, 90% of highlights vanish from memory.
- **Generic AI chats hallucinate & preach**: Standard AI chat tools have never read your source files, producing vague platitudes instead of actionable playbooks grounded in the actual material.
- **Mobile AI tasks break the moment you switch tabs**: Blocking requests tied to UI lifecycles stall for 15–30 seconds and abort whenever you close a sheet or leave the screen.
- **Cloud lock-in traps your life's knowledge**: Bloated 150 MB+ apps force cloud accounts and proprietary formats, making true ownership painful.

| Everyday Friction | Root Cause | How LifeOS Mentor Solves It |
| :--- | :--- | :--- |
| **Hoarding notes with zero real-world change** | Storage-only workflow with no bridge to execution | **6-Stage Closed Loop**: Import PDF/DOCX/MD → distill 4-tier Insight Cards → generate Action Playbooks → schedule Today's Actions & Micro-Habits → AI Review |
| **Vague, hallucinated AI advice** | Models answer from generic priors without reading your documents | **Source-Grounded RAG**: Automatically injects matching source excerpts & study structure before generating playbooks with real examples, ASCII flowcharts & step-by-step scripts |
| **Slow blocking spins & dropped tasks** | Network calls coupled to ephemeral UI scopes | **L1 Background Task Center + L2 SSE Streaming**: `<1.0s` time-to-first-token, live streaming text, and resilient background execution with top status pill & auto-persistence |
| **No offline mind maps & cloud lock-in** | Online-only web renderers & closed cloud DBs | **100% Offline Markmap + Obsidian Sync**: Bundled D3/Markmap viewer (100% source-anchor coverage) + Room ↔ local Markdown Vault bi-directional sync |

Built in **100% native Kotlin & Jetpack Compose** with a custom **Ice-Mist Liquid Glass** design system: **`8.96 MB` R8-minified APK**, **zero accounts**, **zero cloud lock-in**, and **BYOK** (Bring Your Own Key for Gemini, DeepSeek, or any OpenAI-compatible API).

---

## Benchmark & Comparison

<div align="center">
  <img src="assets/benchmark-compare.png" alt="Benchmark & Comparison" width="100%"/>
</div>

| Metric (v1.1 Verified) | Baseline / Typical App | **LifeOS Mentor v1.1** | Improvement |
| :--- | :---: | :---: | :---: |
| **APK Footprint** | `31.39 MB` (Debug) | **`8.96 MB`** (R8 `fast` arm64) | **`-71.5%`** |
| **AI Time-to-First-Token (TTFT)** | `~18s` (blocking wait) | **`< 1.0s`** (SSE streaming) | **`-94%`** |
| **Background Task Survival on Tab Switch** | `0%` (aborted on dismiss) | **`100%`** (app-scoped L1 queue) | **Zero lost runs** |
| **Offline Mindmap Anchor Coverage** | Cloud-dependent | **`100%`** (local Markmap + D3) | **Offline-first** |
| **Automated Test Suite** | Manual spot checks | **`61 / 61` Passing** | **0 failures** |

---

## Live UI Gallery & Core Capabilities

<div align="center">
  <img src="assets/ui-showcase.png" alt="Ice-Mist Liquid Glass Live UI" width="100%"/>
</div>

<br/>

<div align="center">
  <img src="assets/feature-deepdive.png" alt="Source-Grounded Playbooks & Offline Study" width="100%"/>
</div>

- **Source-Grounded Action Playbooks**: Grounds every Insight Card in its original document and study summary—delivering trigger scenarios, ASCII flowcharts, concrete examples, and immediately executable steps without preachy filler.
- **L1 Async Queue + L2 SSE Streaming**: Both Action Playbooks and Mentor Coach chat stream token-by-token (`stream: true`) with automatic fallback for non-streaming relays and retry on transient errors.
- **Offline Markmap & Magazine Review Reader**: Instantly turns PDF/DOCX/TXT/Markdown files into zoomable Markmap mind maps and dark magazine-style review pages completely offline.
- **Today Workspace & Long-Press Liquid Glass Execution**: Track daily focus rings, micro-habits, and actions; long-press any action or habit for a translucent bottom sheet with transactional cascade deletion.
- **Room ↔ Obsidian Markdown Vault**: Every document, insight, action, and habit syncs cleanly with local `.md` files ready for Obsidian.

---

## Quick Start

### Option 1: Install Prebuilt APK (Recommended)
1. Download **`LifeOS-Mentor-v1.1.0-arm64-fast.apk`** (`8.96 MB`) from [Releases](https://github.com/libaijinb/LifeOS-Mentor/releases/latest).
2. Install on any Android device or emulator.
3. Open **Settings** and add your **Gemini** or **OpenAI-compatible** API endpoint (DeepSeek, etc.). All offline features (Vault, Markmap, Review, Today Execution) work immediately without an API key.

### Option 2: Build from Source
Requires **JDK 17+** and **Android SDK**:

```powershell
git clone https://github.com/libaijinb/LifeOS-Mentor.git
cd LifeOS-Mentor
.\gradlew.bat testDebugUnitTest --no-daemon
.\gradlew.bat assembleFast --no-daemon
```

---

## License

[MIT](LICENSE)
