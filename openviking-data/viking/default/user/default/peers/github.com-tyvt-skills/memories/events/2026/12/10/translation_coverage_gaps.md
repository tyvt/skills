# 摘要
On 2026-12-10, a coverage check found that the 235 deduplicated URI writebacks did not cover the server's full memory tree: agent_browser.md had nine gitlab peer-space copies, four sampled copies were still English, OpenViking Memory Server retained an English H1, 84 events and 61 peer preferences remained skipped, and injected abstracts could stay stale.
# 2026-12-10 (Thursday) ChatLog:
**assistant [peer=github.com-tyvt-skills]**: All 234 entity writebacks finished (235 total, including the 11 gaps). Now checking a translated sample and the skipped files to see what the browser is actually showing.
**user [peer=github.com-tyvt-skills]**: Found 9 file(s):
  viking://user/default/peers/gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited/memories/entities/tool/agent_browser.md
  viking://user/default/peers/gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited/memories/entities/browser_automation_tool/agent_browser.md
  viking://user/default/peers/gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited/memories/entities/software_tool/agent_browser.md
  viking://user/default/peers/gitlab.zhi.com-zhi-suzhou-taicang-wuguan-fe-zhi1-web-admin-h5-g-unlimited/memories/entities/browser_tool/agent_browser.md
  viking://user/default/peers/gitlab.zhi.com-zhi-suzhou-taicang-wuguan-fe-zhi1-web-admin-h5-g-unlimited/memories/entities/software_tool/agent_browser.md
  viking://user/default/peers/gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited/memories/entities/cli_tool/agent_browser.md
  viking://user/default/peers/gitlab.zhi.com-zhi-wuxi-huishan-wuguan-fe-zhi1-web-admin-h5-g-unlimited/memories/entities/tooling/agent_browser.md
  viking://user/default/peers/gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited/memories/entities/browser_automation_cli/agent_browser.md
  viking://user/default/peers/gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited/memories/entities/tool/agent_browser.md
**user [peer=github.com-tyvt-skills]**: No files found matching: **/opendota_api_notes.md
**assistant [peer=github.com-tyvt-skills]**: Key finding: the translated `agent_browser.md` copies live in **gitlab peer spaces**, not the current peer or your own space. Verifying with two direct reads.
**user [peer=github.com-tyvt-skills]**: # agent-browser
agent-browser is the browser automation CLI used by the zhi3 verification workflow on this machine.

## Installation and Config
- CLI version is `agent-browser 0.43.0` and the executable used in the session was `D:/nvm/nodejs/agent-browser.cmd`.
- `C:\Users\Administrator\.agent-browser\config.json` had `executablePath` set to `C:\Program Files (x86)\Microsoft\Edge\Application\msedge.exe` and `ignoreHttpsErrors` set to true.
- Doctor checks passed for CLI version, home and state directories, config JSON, and ffmpeg/libvpx/libx264 encoders; no encryption key and no external browser-provider API keys were set.

## Browser Discovery
- Doctor reported no Chrome binary found and Chrome for Testing CDN unreachable, so browser launch tests failed; stale daemon files were cleaned.
- Running browser processes were traced to `D:\ungoogled-chromium\App\chrome.exe`.

## Usage Constraints
- Snapshot commands hung and sessions became wedged when CLI commands were split across parent bash jobs.
- A browser daemon died when its parent bash command ended; opening, waiting, snapshotting, and follow-up steps must run in one bash invocation or a single background job.
**user [peer=github.com-tyvt-skills]**: ---
audit_status: valid
last_checked: 2026-11-28T06:16:07+08:00
verdict_note: 元信息记忆：OpenViking服务及D-/repository/OpenViking仓真实存在，start-server.bat/ov.conf架构描述与现状一致。
---
# OpenViking Memory Server
OpenViking 是 agent 本地部署的记忆与向量数据库服务，嵌入依赖 Ollama。

## 基本构成
- 主进程 openviking-server.exe，由 start-server.bat 以 --config ov.conf 启动
- 嵌入走 Ollama（端口 11434）；server 监听端口 1933，/health 返回 200 healthy
- 记忆 md 文件位于 data/viking/default/user/default/，向量在 data/vectordb/，另有 backend_meta.json

## 运维关系
- 由 watch-openviking.ps1 看门狗监控并自动重启
- 由 run-openviking-snapshots.ps1 每日备份到 skills/openviking-data/，原始数据在 data/vectordb/
**user [peer=github.com-tyvt-skills]**: === viking://user/default/peers/gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited/memories/entities/browser_automation_tool/agent_browser.md ===
# agent-browser
A browser automation CLI used for login, navigation, snapshots, and screenshots during local H5 UI validation.

## Session Behavior
- When the daemon is not running, each command starts a new instance, so page state, focus, and refs do not persist across calls.
- Use one persistent daemon instance for multi-step flows to preserve login and navigation state.

## Diagnostics

=== viking://user/default/peers/gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited/memories/entities/software_tool/agent_browser.md ===
# Agent Browser CLI
The agent-browser CLI provides browser automation commands, including network interception, mocking, monitoring, and HAR export.

## Core Commands
- `read [url]` fetches agent-readable text, `eval <js>` runs JavaScript, and `network <action>` invokes network interception and monitoring.
- `route <url> [options]` intercepts requests matching a URL pattern; `unroute [url]` removes one route, or all routes when no URL is supplied.
- `pushstate <url>` performs SPA client-side navigation and auto-detects `window.next.router.push`, triggering an RSC fetch on Next.js.

=== viking://user/default/peers/gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited/memories/entities/tool/agent_browser.md ===
# agent-browser
agent-browser is a CLI browser-automation tool that drives Chrome/Edge over CDP; version 0.43.0 was used in this harness.

## Session Management
- Use a named session with `--restore` on every command; the default unnamed session relaunches and drifts, causing session loss.
- On first run `--restore` may print `restore: missing` because no saved state exists yet; the named session still renders pages correctly.

## Process And Output Handling
**user [peer=github.com-tyvt-skills]**: Found 1 file(s):
  viking://user/default/peers/gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited/memories/entities/缺陷任务/zentao_bug_6379.md
**user [peer=github.com-tyvt-skills]**: # 禅道Bug 6379 经纪机构服务方案收费类型与标准必填
Bug 6379：苏州房地产客测环境，经纪机构-经纪服务方案，收费标准和收费类型更改为必填；zhunan 提交、tiany 处理并修复。

## 基本信息
- 提交人：zhunan；处理人：tiany（助手代理分析）
- 产品：product 7，项目：project 200，执行：execution 201
- 状态：2026-11-09 回写 status=resolved、resolution=fixed、resolvedBy=tiany、resolvedBuild=trunk、assignedTo=zhunan（开单人待客测回归）
- 禅道链接：http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=6379

## 现象与根因
- 路径：经纪机构管理→服务方案→编辑服务方案弹窗（CompanySchemeDialog.vue）
- 截图确认：服务方案名称/机构名称/服务内容有红色 `*`，收费类型、收费标准无必填标记
- 根因：chargeType 完全无 required 规则；chargeStandard 仅有格式 validator 无 required 规则
- 文件：zhi2-web-admin/src/views/company/companyScheme/components/CompanySchemeDialog.vue（rules 第 167–171 行）

## 修复与验证
- chargeType 新增 `{ required: true, message: '请选择收费类型', trigger: 'change' }`
- chargeStandard 新增 `{ required: true, message: '请输入收费标准', trigger: 'blur' }`（保留原格式校验）
- 验证：ESLint 通过（exit 0）；生产构建成功（vite-build.mjs，EXIT=0，仅 Sass 弃用告警）
- 部署：本地 nginx 8098（站点 root 即 dist），构建产物 chunk 含 `chargeType:[{required:!0,...}]` 与 `chargeStandard:[{required:!0,...}]`
**assistant [peer=github.com-tyvt-skills]**: 结论：今天的翻译只写了 **235 个去重后的 URI**，而插件文件系统浏览器展示的是**服务端全量 `viking://` 树**（所有 user space + 所有 peer space），所以你看到的"很多"仍是原文——不是没生效，是覆盖率问题。

**读的位置**（前面已确认）：[profile-inject.mjs:458-469](<C:/Users/Administrator/.dsh/profiles/web/node_modules/@openviking/dsh-memory-plugin/shared/profile-inject.mjs#L458-L469>) 通过本机 1933 服务列 `viking://user/default/memories/` 与 `viking://user/default/peers/<peer>/memories/`；列表只取 `abstract` 截 200 字（:135-151），点开文件才读正文。

**今天的实际范围**：
- `foreign_memory_scan.md`：6000 个文件里 381 个无中文——234 个 `entities/` + 84 个 events + 61 个 peer preferences。
- `entity_translation_scope.md`：**只翻 234 个 entities**，events 按"原始日志不可改写"跳过，preferences 以"上次已处理"跳过。
- `记忆翻译写回进度更新.md` / `final_writeback_completed.md`：翻译 235 条、写回 `total_log=235`、11 篇缺口全部补写成功。

**为什么浏览器里还是英/葡语**，实测到三类漏网：
1. **重复副本没覆盖**：`agent_browser.md` 在 peer 空间有 9 份（zhi3、suzhufang、taicang、wuguan、xishan…），抽查 4 份**仍全英文**；写回是按 slug 一条，不是每份副本。对照 `zentao_bug_6379.md` 已全中文，说明写回本身有效，只是没铺到全部副本。
2. **标题没纳入翻译**：`viking://user/default/memories/entities/program/openviking.md` 正文已中文，但 H1 还是 `# OpenViking Memory Server`——当天口径是"正文纯外文"才翻，标题不算。
3. **跳过区照旧**：84 个 events（英/葡原文）+ 61 个 peer preferences 在浏览器里直接可见；另外注入块用的是 `abstract`，正文改写后摘要可能仍是旧语言。

要彻底清干净，得按**全量文件（含所有 peer 副本、标题、abstract）**重新扫一遍再写回，口径和今天的 235 条不同。需要的话我可以按这个口径重跑。


<!-- MEMORY_FIELDS
{
  "event_name": "translation_coverage_gaps",
  "goal": "Identify coverage gaps",
  "summary": "On 2026-12-10, a coverage check found that the 235 deduplicated URI writebacks did not cover the server's full memory tree: agent_browser.md had nine gitlab peer-space copies, four sampled copies were still English, OpenViking Memory Server retained an English H1, 84 events and 61 peer preferences remained skipped, and injected abstracts could stay stale.",
  "ranges": "46-104",
  "source_extraction_id": "b3ca3c63ea074be2b48906e0e6eb9fd6",
  "version": 1,
  "memory_type": "events"
}
-->