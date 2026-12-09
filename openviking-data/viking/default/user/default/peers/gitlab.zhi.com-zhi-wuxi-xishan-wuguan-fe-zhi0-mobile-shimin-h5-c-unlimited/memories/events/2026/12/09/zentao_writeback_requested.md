# Summary
On 2026-12-09, the user requested writing the completed backend fix results back to ZenTao bug 7418. The assistant began loading the zentao-analyzer skill to read bug details and comments but hit a PATH_RESTRICTED error accessing the skill directory; the writeback was not completed in this session.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7418
回写到这个bug里面
**assistant [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: 收到，回写到禅道 bug 7418。这是纯后端改动（无前端 UI 产物，不触发前端验证门截图那套），代码已提交推送完成，按你明确指示直接回写。先加载 zentao-analyzer skill 并读取 bug 详情与既有 comment（后端改动记录可能在 comment 里）。
**user [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: <skill_content name="zentao-analyzer">
<skill_resources>
Base directory for this skill: C:\Users\Administrator\.dsh\skills\zentao-analyzer
Resolve relative paths mentioned by this skill against the base directory before using them. Load referenced resources only as needed.
</skill_resources>

<skill_instructions>
# 禅道分析与回写

只读本文件。下面每一行的细节文件，进入该子场景才 read 一份。

1. **环境**：只操作新禅道 `http://zentao-biz.zhi.com`。查询/回写走 MCP `dbx`（连接名「新禅道」）。老禅道库禁止写（ID 空间重叠）。
2. **先读备注**：开工第一步读 `zt_action` 的 comment。后端接口变更在备注里，只看 steps 会整轮作废。查询与回写→ `references/dbx.md`。
3. **看图/取图** → 附件**统一落 D 盘 `D:\禅道附件\<类型>\<id>\`（不落项目目录）**，本地优先复用。下载走缓存模式：先 DBX 查 `zt_file` 拿 `id,title`，再 `python zentao-analyzer/zentao_file.py --object-type <bug|task|story|requirement> --object-id <id> --titles "id:title,..." <fileID...>`（批量用 `--sync-object id1,id2`；**在仓库根 cwd 执行**）。stdout `OK/CACHE_HIT <绝对路径>` 直接喂 `analyze_image`，命中不发 HTTP。账号密码在 `credentials.py`，**不问用户、不裸 `Invoke-WebRequest`、不用 vision 读内部 URL**。看图默认用 `mcp__magpie-vision__analyze_image` 文字描述，不要 `read_image`。列宽/显隐/单字段不读截图。细节见 `references/attach.md`。
4. **先看截图提取页面标识，再定位**：截图里若有「编号 / 菜单名 / 页签」等标识（如 `BASQ202611110001`），先 `analyze_image` 提取出来，直接 grep 该编号/菜单名定位到具体 record，别先绕 `institutionRegister` 之类的接口名走 10+ 步（事故见 `CASES.md` bug6401 同类）。**定位页面**：按截图菜单名/按钮文案反查路由（查 DB `SYS_MENU.menuFilePath` 或 `openviking search "<菜单名>"`，映射 `src/views/<path>`，见下方定位三步曲第 1 步），禁止按方法名猜；改完在目标模块内 grep 旧接口路径，禁止全 `src` grep。grep 命中超过 20 条只取文件列表，不回灌全文。
5. **bug 类型先用 agent-browser 复现（失败不阻断）**：仅当工单 type=bug 且属浏览器可复现问题时，在写修复计划**之前**用 `agent-browser` 实机复现取证，用完整证据直接定位代码问题。地址查找顺序：先部署配置、再项目 `.env` 访问地址，按项目实际端口/地址打开，**不写死端口或键名**；先 `agent-browser skills get core` 载入用法，再按禅道 steps 操作，用 a11y 快照 / `@eN` refs 锁定页面 + 组件 + 接口。截图/录屏证据落 `$env:TEMP\zentao-<id>\`（不落项目目录，用完按 AGENTS.md「过程产物清零」删）。把复现结论写进计划的「现状与证据」，至少含五类字段：现象 / 页面 / 组件 / 接口 / 证据路径。失败出口（与 AGENTS.md 同一句）：站点不可达 / 登录失败 / browser 不可用 / 非浏览器可复现 → 注明原因后走原流程，不阻断写计划。本步为只读复现、先于写计划，**不替代修复后回写硬门与 AGENTS 前端验证门**。
6. **先取数再读代码（阻塞）**：字段名、枚举、接口返回不确定时，先查一条真实数据（表结构或一行样本，见 `references/dbx.md`），没拿到结果之前不读业务代码、不推演字段长什么样。**`getTrueInfo` 的 fieldName 是后端映射名，不是页面字段名**（`idNumber→legalPersonIdNumber`、`phone→contactPhone`）；未知映射时不要猜，改调 `getCompanyRecordDetail(companyRecordId)` 拿整条记录，但**先确认 `companyRecordId` 真在 detail 接口返回里**（`grep companyRecordId` 或在返回对象上打印），否则修复是 no-op。
7. **信息不足**：查父任务（`parent`）与 `zt_storyspec.spec`；跨项目用 `git log --grep`。
8. **开工** → `references/worktree.md`。用户指定落点是硬约束。临时文件一律落**项目外**临时目录（Windows `$env:TEMP\zentao-<id>\`，其他 `${TMPDIR:-/tmp}/zentao-<id>/
[token-guard] skill 正文已截断。只保留前 2500 字，按已给出的步骤执行，不要为了补全文再整篇重读。
**assistant [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: 按 skill：先读 `references/dbx.md` 拿到查询/回写的具体命令，再读 bug 7418 详情与 `zt_action` comment（后端接口变更在备注里）。
**user [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom=D:\repository\无锡锡山业主决策H5; cwdSource=workingDirectory.]
rejected: PATH_RESTRICTED
[Notice: effectState=none; retry=never; phase=preflight.]
Next: Inspect the real path and linked/special components; do not bypass no-follow protection.
inspect_local_file: Links, reparse points and special objects are not traversed; inspect the target path for the offending entry
**assistant [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: skill 目录是链接，直接路径被拒。改形态：用 glob 定位 dbx.md 真实路径。

<!-- MEMORY_FIELDS
{
  "event_name": "zentao_writeback_requested",
  "goal": "Write results to ZenTao bug",
  "summary": "On 2026-12-09, the user requested writing the completed backend fix results back to ZenTao bug 7418. The assistant began loading the zentao-analyzer skill to read bug details and comments but hit a PATH_RESTRICTED error accessing the skill directory; the writeback was not completed in this session.",
  "ranges": "60-85",
  "source_extraction_id": "dbf9a965fa384a82a239c8b765f0809e",
  "version": 1,
  "memory_type": "events"
}
-->