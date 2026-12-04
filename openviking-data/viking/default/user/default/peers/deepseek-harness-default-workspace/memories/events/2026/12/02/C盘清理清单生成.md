# Summary
2026-12-02 用户要求先列C盘清理清单再决定是否清理。只读扫描显示C盘约150GB、已用137.24GB、剩余12.76GB（较上次清理后28.4GB回落），%TEMP%约13.9GB为主要增量；本次只清点未删除任何文件。助手建议按序清理agent-browser-chrome残留（约7.7GB）、WinGet/cjbwg-old-repo/Playwright残留（约3.2GB）、dsh-workspace-changes（保留最新2个），预计可回到26～28GB，并明确不动.dsh会话/附件、WXWork和系统目录；方案待用户确认后执行。
# 2026-12-02 (Wednesday) ChatLog:
**user [peer=deepseek-harness-default-workspace]**: C盘清理，先列清单
**assistant [peer=deepseek-harness-default-workspace]**: 正在检索历史清理记录，并扫描 C 盘占用以生成清单。
**assistant [peer=deepseek-harness-default-workspace]**: PowerShell 中的 `$` 被 shell 展开，改用脚本文件扫描。
**assistant [peer=deepseek-harness-default-workspace]**: 上次写扫描脚本被误拦截。改用 Bash 调用 PowerShell 单引号脚本，只读扫描并出清单。
**assistant [peer=deepseek-harness-default-workspace]**: **结论：** C 盘约 **150 GB**，已用 **137.2 GB**，剩余 **12.8 GB**（较上次清理后 28.4 GB 又回落）。主要增量仍在 `%TEMP%`（约 **13.9 GB**），**只清点，未删除任何文件**。

---

## 盘况

| 指标 | 数值 |
|---|---|
| 剩余空间 | **12.76 GB** |
| 已用空间 | 137.24 GB |
| `C:\Users\Administrator` 大头 | `AppData` **45.1 GB**、`Documents` **6.6 GB**、`.workbuddy` **3.3 GB** |

---

## 高优先级 · 可安全清理（预计约 **12～15 GB**）

| 项目 | 位置 / 规模 | 大小 | 说明 |
|---|---|---|---|
| 浏览器自动化残留 | `%TEMP%\agent-browser-chrome-*` **233 个** | **7.71 GB** | 关掉在跑的 browser 会话后可整批删 |
| Winget 安装残留 | `%TEMP%\WinGet\...`（含 Ollama 0.40.13 包） | **1.56 GB** | 安装临时目录 |
| 旧仓库克隆 | `%TEMP%\cjbwg-old-repo` | **0.81 GB** | 临时 clone，确认无用可删 |
| Playwright 下载包 | `playwright-download-*` **11 个** | **0.48 GB** | 可重下 |
| Playwright profile | `playwright_chromiumdev_profile*` **211 个** | **0.33 GB** | 遗留 profile |
| TEMP 根散文件 | 各类 zip / spill / 编译缓存等 | **~1.0 GB+** | 按名称/时间筛删 |
| dsh 工作区快照 | `dsh-workspace-changes-*` **487 个** | **0.13 GB** | 体积小但目录多，可保留最新 2 个其余删 |

**说明：** `npm-cache` 目前仅 **~0.2 GB**（上次已清过）；`dsh-workspace-changes` 目录数多了但单个变小，回收不如浏览器残留明显。

---

## 中优先级 · 需你确认

| 项目 | 大小 | 说明 |
|---|---|---|
| `Documents\WXWork` | **6.30 GB** | 企业微信资料，建议在客户端里清理 |
| `.dsh\sessions` | **1.11 GB** | 会话历史，删了不可恢复 |
| `.dsh\dsh-ops` | **0.76 GB** | OPS 数据 |
| `.dsh\attachments` | **0.71 GB** | 附件 |
| `.m2` / `.cache` / `pnpm-cache` | **0.54 / 0.29 / 0.27 GB** | 构建缓存，清了会重下 |
| `.workbuddy` / `.bun` / Downloads | **3.3 / 2.8 / 3.2 GB** | 工具与下载，按用途自查 |

---

## 不要手动乱删

| 项目 | 大小 | 正确做法 |
|---|---|---|
| `C:\Windows\WinSxS` | **8.77 GB** | 仅 `Dism /Online /Cleanup-Image /StartComponentCleanup` |
| `Program Files` 等 | — | 走「应用卸载」 |

---

## 建议执行顺序（若你确认要清理）

1. **agent-browser-chrome-***（约 **7.7 GB**）
2. **WinGet + cjbwg-old-repo + Playwright 残留**（约 **3.2 GB**）
3. **dsh-workspace-changes-***（保留最新 2 个，约 **0.1 GB** + 减负目录数）

预计可用空间可回到约 **26～28 GB**（与上次三类清理量级接近）。

---

你确认后我可以按上述顺序执行：每批只做 `%TEMP%` 路径校验 + 列目录后再删，**不动 `.dsh` 会话/附件、`WXWork`、系统目录**。若要加进清理项（例如 `.workbuddy`、Downloads 里某类文件），说一下范围即可。

<!-- MEMORY_FIELDS
{
  "event_name": "C盘清理清单生成",
  "goal": "列C盘清理清单",
  "summary": "2026-12-02 用户要求先列C盘清理清单再决定是否清理。只读扫描显示C盘约150GB、已用137.24GB、剩余12.76GB（较上次清理后28.4GB回落），%TEMP%约13.9GB为主要增量；本次只清点未删除任何文件。助手建议按序清理agent-browser-chrome残留（约7.7GB）、WinGet/cjbwg-old-repo/Playwright残留（约3.2GB）、dsh-workspace-changes（保留最新2个），预计可回到26～28GB，并明确不动.dsh会话/附件、WXWork和系统目录；方案待用户确认后执行。",
  "ranges": "0-28",
  "source_extraction_id": "c3dbb5ce2eae4de4ae726b7cb436296a",
  "version": 1,
  "memory_type": "events"
}
-->