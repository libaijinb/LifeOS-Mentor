<div align="center">

<img src="assets/banner.png" alt="LifeOS Mentor Banner" width="100%"/>

<br/><br/>

[![Release](https://img.shields.io/github/v/release/libaijinb/LifeOS-Mentor?style=for-the-badge&color=0EA5E9&label=Release)](https://github.com/libaijinb/LifeOS-Mentor/releases/latest)
[![APK Size](https://img.shields.io/badge/APK%20Size-8.96%20MB-10B981?style=for-the-badge)](#)
[![Stack](https://img.shields.io/badge/Android-Kotlin%20%2B%20Compose-7C83FD?style=for-the-badge)](#)
[![Tests](https://img.shields.io/badge/Unit%20Tests-63%2F63%20Passing-34D399?style=for-the-badge)](#)
[![License](https://img.shields.io/github/license/libaijinb/LifeOS-Mentor?style=for-the-badge&color=475569)](LICENSE)

**一个 8.96 MB 的原生 Android「知行合一」AI 个人成长操作系统**  
*告别只管“存”的吃灰笔记与脱离原文的 AI 空谈——从资料导入、离线导图助学、源文件溯源 SSE 行动指南，到今日执行打卡与 Obsidian 双向同步，把每一份「读过」真正变成「做到」。*

[简体中文](README.md) · [English](README_EN.md) · [下载 8.96 MB 极速版 APK](https://github.com/libaijinb/LifeOS-Mentor/releases/latest)

</div>

---

## 为什么你「收藏了一堆干货，三个月后却毫无变化」？

几乎每个认真学习、刷过无数干货和好书的人，都踩过一模一样的四个坑：

- **书单和收藏夹越积越厚，合上书啥也用不上**：PDF、长文、课程笔记存了一堆，但笔记 App 只管「存」不管「练」，三个月后连自己写过什么都忘了。
- **问通用 AI 怎么落地，回答空泛还满嘴幻觉**：把概念丢给通用聊天软件，它没读过你的原文，只会套用模板讲正确废话、甚至凭空编造方法论，根本没法直接照做。
- **手机上等 AI 生成动辄转圈十几秒，一切出弹窗就白干**：许多工具把 AI 请求死绑在当前页面，切回桌面或看一眼其他 Tab 任务就中断，白等半天、失败率极高。
- **辛辛苦苦积累的知识被平台锁死**：闭源笔记 App 动辄上百 MB、强迫注册账号、云端托管，一旦想迁移或停服，几年沉淀的个人资产很难干净带走。

| 你遇到的痛点 | 幕后真正元凶 | LifeOS Mentor 如何一键根治 |
| :--- | :--- | :--- |
| **笔记存了一堆，三个月后零变化** | 传统工具只有「存储」，缺少「提炼认知 → 拆解动作 → 每日打卡 → 复盘」的执行闭环 | **六步知行闭环**：导入 PDF / DOCX / Markdown 后，自动拆解四级认知卡片、微习惯与可执行行动，一键排入「今日工作台」 |
| **AI 回答空泛、爱说教、幻觉严重** | 通用 AI 没读过你的原始资料，只能靠泛化记忆自由发挥 | **源文件溯源（Source-Grounded RAG）**：生成知行合一指南前自动读取原文与助学提炼，紧贴原书框架输出适用场景、正反案例、流程图与分步动作 |
| **生成慢、转圈卡死、切页就中断** | 同步阻塞请求绑定 UI 生命周期，页面销毁即断连 | **L1 全局后台任务中心 + L2 SSE 真流式**：`<1.0s` 首字秒出、边生成边读；切页或退后台照常执行，顶部胶囊实时显示进度并自动落库 |
| **离线看不了导图、数据被云端锁死** | 依赖在线渲染与私有云数据库，导出困难 | **离线 Markmap + Obsidian 双向同步**：内置 D3 + Markmap 引擎零网秒开；Room 数据库与本地 `.md` Vault 双向同步，资产 100% 属于你 |

**LifeOS Mentor** 拒绝套壳臃肿：**纯原生 Kotlin + Jetpack Compose 自研冰雾液态玻璃 UI，R8 极速构建 APK 仅 `8.96 MB`，零账号登录、零云端锁定、支持自备 Gemini / DeepSeek / 任意 OpenAI 兼容模型（BYOK）。**

---

## 实测效果与对比

<div align="center">
  <img src="assets/benchmark-compare.png" alt="实测指标与横向对比" width="100%"/>
</div>

### 1. v1.1 工程与 AI 体验实测

> 测试环境：Android 真机 / 模拟器 + Gradle `assembleFast`（arm64 + R8 混淆压缩）与 `testDebugUnitTest` 实测。

| 优化维度 | 优化前 / 常规实现 | **LifeOS Mentor v1.1 实测** | 提升幅度 |
| :--- | :---: | :---: | :---: |
| **APK 安装包体积** | `31.39 MB`（未压缩 Debug 包） | **`8.96 MB`**（R8 `fast` 极速包） | **`-71.5%`** |
| **AI 生成首字响应（TTFT）** | `~18s`（整段阻塞白屏等待） | **`< 1.0s`**（SSE 流式逐字输出） | **`-94%`** |
| **切页 / 退后台任务存活率** | `0%`（页面关闭即中断重来） | **`100%`**（L1 全局队列后台落库） | **彻底不断连** |
| **离线导图原文锚点覆盖** | 依赖联网 / 易漏节 | **`100%`**（本地引擎零网秒出） | **零网络依赖** |
| **自动化质量保障** | 人工抽测 | **`63 / 63` 全绿**（单测 + UI 测试） | **0 失败 / 0 跳过** |

### 2. 与传统笔记 / 通用 AI 工具横向对比

| 对比维度 | **LifeOS Mentor** | 传统笔记 App（Notion / 语雀等） | 通用 AI 聊天 App |
| :--- | :---: | :---: | :---: |
| **安装包体积** | **`8.96 MB` 原生 Android** | ~120–200+ MB | ~80–150 MB |
| **从知道到做到闭环** | **完整 6 步闭环（导入→认知→行动→习惯→复盘）** | ❌ 只管记录与归档 | ❌ 聊完即散，无任务与习惯联动 |
| **AI 防幻觉机制** | **自动读取原文件 + 助学提炼溯源展开** | ⚠️ 多为泛化摘要 | ❌ 未绑定私有原文，易凭空编造 |
| **移动端后台与流式体验** | **L1 后台不断连 + L2 SSE 流式 + 自动降级** | ⚠️ 网络同步阻塞 | ⚠️ 切出界面易断连丢失 |
| **数据主权与隐私** | **Room ↔ Obsidian `.md` 双向同步 · 0 账号** | ❌ 私有云端强绑定 | ❌ 聊天记录托管云端 |

---

## 冰雾液态玻璃界面与核心特性

<div align="center">
  <img src="assets/ui-showcase.png" alt="冰雾液态玻璃实机界面全景" width="100%"/>
</div>

<br/>

<div align="center">
  <img src="assets/feature-deepdive.png" alt="源文件溯源指南与离线导图复习特写" width="100%"/>
</div>

<br/>

1. **源文件溯源的「知行合一」行动指南（拒绝 AI 空谈）**
   - 每张认知卡片一键生成实战指南时，引擎自动定位并读取原始文档段落与结构化助学笔记，紧贴原文术语与方法论展开。
   - 输出包含**适用触发场景、符号化流程图、分步可执行动作与具体正反案例**，剔除无用说教废话，看完就能在当天落地。

2. **L1 全局后台异步任务中心 + L2 SSE 真流式输出**
   - 行动指南生成与 AI 导师对话均采用 `stream: true` 真实 SSE 流式渲染，首字 `<1s` 出现；遇到不支持流式的中转节点时自动无缝降级。
   - 耗时任务由应用级 `CoroutineScope` 统一托管，支持瞬态网络错误自动退避重试；切出弹窗、切换 Tab 照常运行，顶部悬浮冰雾胶囊实时汇报进度，完成后自动写库并提醒。

3. **100% 离线 Markmap 导图助学 + 杂志级沉浸式复习页**
   - 内置 `D3 + Markmap` 离线渲染引擎，导入 **PDF / DOCX / TXT / Markdown** 后本地秒级生成可缩放思维导图与暗黑杂志风复习页，原文锚点覆盖率 `100%`，无需联网也不消耗额外 Token。

4. **读 → 想 → 做 → 练 → 复盘，全链路执行引擎**
   - **今日工作台**：推进进度环、首要行动、微习惯打卡、认知提醒一屏掌控。
   - **执行库长按管理**：行动库与习惯库均支持长按弹出冰雾液态玻璃操作面板（一键加入今日、修改 9 大人生领域、标记完成、Room 事务级彻底清理）。
   - **AI 导师流式教练**：自动携带当前文档、导图、认知卡片与待办上下文进行苏格拉底式追问与复盘，精彩结论一键沉淀回认知库。

5. **Room 数据库 ↔ Obsidian Vault 本地双向同步**
   - 每一篇笔记、认知卡片、行动与习惯都以标准人类可读的 Markdown 文件沉淀到本地 Vault，可直接用 **Obsidian** 打开编辑并双向同步，彻底告别平台锁定。

6. **自研冰雾液态玻璃视觉引擎（Ice-Mist Liquid Glass）**
   - 基于 Android 原生 Jetpack Compose 打造的冰雾透光卡片、水滴高光胶囊按钮与触感反馈；设置页支持实时调节玻璃透明度与模糊强度，兼顾通透质感与流畅帧率。

---

## 系统架构与数据闭环

```mermaid
flowchart LR
    A["导入资料 / 随手闪念<br/>PDF · DOCX · TXT · MD"] --> B["离线助学引擎<br/>Markmap 导图 & 杂志复习页"]
    A --> C["L1 后台 AI 任务中心<br/>四级认知卡片 & 行动拆解"]
    C --> D["源文件溯源 RAG<br/>L2 SSE 流式实战指南"]
    D --> E["今日工作台 & 执行库<br/>首要行动 · 微习惯 · 打卡"]
    E --> F["AI 导师流式复盘<br/>追问检验 → 沉淀新认知"]
    F -.-> C
    C <--> G[("本地 Room DB<br/>↔ Obsidian Markdown Vault")]
    E <--> G
```

> 更多模块详细设计与 Obsidian 专用 Mermaid 串联图，见 [`docs/LifeOS_Mentor_功能模块设计与串联图_Obsidian.md`](docs/LifeOS_Mentor_功能模块设计与串联图_Obsidian.md)。

---

## 快速开始

### 方式一：直接下载体验（推荐）
1. 前往 [Releases 页面](https://github.com/libaijinb/LifeOS-Mentor/releases/latest) 下载最新的 **`LifeOS-Mentor-v1.1.1-arm64-fast.apk`**（约 `8.98 MB`）。
2. 在 Android 手机或模拟器上安装并打开。
3. 前往右上角「设置」填入你自己的 **Gemini API Key** 或任意 **OpenAI 兼容接口**（如 DeepSeek、硅基流动等 `Base URL + Model + API Key`），即可开启全套 AI 闭环体验；不配置 Key 亦可免费离线使用本地知识库、Markmap 导图、复习页与行动打卡。

### 方式二：源码编译与测试
需要 **JDK 17+** 与 **Android SDK**：

```powershell
git clone https://github.com/libaijinb/LifeOS-Mentor.git
cd LifeOS-Mentor

# 运行全部 63 项单元测试与 Robolectric Compose UI 测试
.\gradlew.bat testDebugUnitTest --no-daemon

# 构建 8.96 MB R8 极速体验版 APK
.\gradlew.bat assembleFast --no-daemon
```

编译产物输出路径：`app/build/outputs/apk/fast/app-fast.apk`。

---

## 项目结构

```text
LifeOS-Mentor/
├── app/src/main/java/com/aistudio/lifeos/ktmbyr/
│   ├── ai/            # L1 后台任务中心、L2 SSE 流式客户端、源文件溯源 Prompt 与解析引擎
│   ├── data/          # Room 本地数据库、DAO、事务删除与 Obsidian Markdown 双向同步引擎
│   ├── study/         # 离线文档解析（PDF/DOCX/MD）、Markmap 导图与暗黑复习页生成器
│   ├── ui/            # 今日工作台、知识库/120Hz 导图、AI 导师流式对话、执行库与冰雾液态玻璃组件库
│   └── viewmodel/     # 单向数据流 StateFlow 状态管理
├── app/src/test/      # 63 项单元测试与 Robolectric UI 自动化回归测试
├── assets/            # README 展示图与新版 v1.1 图标
├── docs/              # 模块架构设计文档（支持 Obsidian 原生 Mermaid 渲染）
└── LICENSE            # MIT License
```

---

## 隐私与数据主权声明

- **零账号、零云端服务器**：App 不收集任何个人数据，无统计埋点、无广告、无后台偷偷上传。
- **BYOK（自带密钥）**：API Key 仅保存在你的设备本地，直接由客户端请求你指定的模型服务商。
- **文件永远属于你**：全部笔记与成长记录均同步为标准本地 Markdown 文件，随时可用 Obsidian 或任意文本编辑器带走。

---

如果这个 `8.96 MB` 的原生小工具帮你的笔记真正「活」了起来、让想法落到了行动上，欢迎点一个 **Star ⭐** 支持一下！
