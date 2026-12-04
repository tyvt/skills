# zentao-analyzer
用于禅道缺陷根因分析的 DSH 技能。

## 根因流程
- 顺序：症状→真实数据→代码；2026-11-11 起规则5为阻塞项，读代码前须完成真实数据查询（schema 或样本行，如 ALL_TAB_COLUMNS 加固定单行样本 SQL，见 `references/dbx.md`）。
- 2026-11-24 起 codeerror 类 UI 缺陷写修复计划前须在目标环境用 agent-browser 复现；`zt_action` 无评论时分段读 `zt_bug.steps` 并查附件截图；codeimprovement 类无需强制复现，可用附件截图作证据。
- 2026-11-27 起重新激活已解决缺陷时，先读新评论确认旧修复失效原因，再查目标文件 git 历史定位重新引入提交；旧修复已有恢复机制（如 `syncSelectedHouseHighlight`）时优先复用。

## 数据与复现
- 2026-12-01 缺陷7153：网页需登录时先用 DBX 查「新禅道」；参考路径受限但可按已知 workflow 查 bug/comments/steps；DBX 单元格上限200字符，长 steps 分片读。
- 截图缓存 `D:\禅道附件\bug\<bugID>\`；DBX 连接名「新禅道」，参数 `sql` 与 `connection_id`/`connection_name`；2026-11-26 查 `zt_action`/`zt_bug` 前须 describe（列名不同）。
- 2026-11-25 登录复现受算术验证码与登录 POST 未触发限制时记「登录失败」退出；按技能规则非阻塞，转代码加截图证据；2026-11-26 devel 任务无需浏览器复现，用 `index.php?m=task&f=view&id=<id>` 定位，查 `zt_task` 与 `zt_action` 评论，任务表无 steps 列。

## 脚本与浏览器
- 2026-11-24 行号脚本编辑大文件易引入语法错误（重复方法/项、缺括号）；还原后用精确字符串替换加断言更稳；缩进20空格而非21，块插入须消费锚点行否则死循环。
- 2026-11-26 完整任务流程：计划文件、todo 检查门、计划评审打分、用户确认（`approved_sha256`）、实现、构建、前端验证门（带时间戳截图证据）、禅道回写。
- 2026-11-26 浏览器复现：`data-testid="login-submit"` 被 span 遮挡可 JS 直点；侧栏折叠/展开用 `.hamburger-svg`；注册表 `frontend_url` 可能过期需探测端口；截图识别可能误读标题遮挡需精确裁剪；元素 DOM 几何无重叠时查父容器固定高度/overflow。
- 2026-11-30 agent-browser CLI 输出后进程挂起（CDP 保活），`timeout` 会在输出刷新前杀进程，需后台运行并用 job_output 收集；误杀浏览器进程树后重开会话；另一会话命令静默退出0且无截图则判工具不可用，按验证门不提交/推送/禅道回写。
- 2026-12-01 `.cmd` 包装器在 MSYS Bash 下吞输出、原生 `.exe` 正常；守护进程使 shell 保持附着、会话无法跨 `ops_bash` 存活，需单条 shell 串联 open+wait+snapshot；`/code` 验证码与登录 API 可达，token 可注入 localStorage `user`，完整复现缺真实 complexId（区域 A/B）；缺陷7153中 snapshot 返回后进程仍附着需查状态，验证码 `0/6=?`→0，`network requests` 可计数，成本受限时转静态证据。
- 2026-12-03 姑苏维修资金网关在 agent-browser 报 `net::ERR_BLOCKED_BY_CLIENT`（本机扩展或策略拦截，换端口与白名单无效），curl 可访问但登录接口要验证码（`{"code":500,"msg":"验证码不能为空"}`）拿不到 token；DBX「苏住房测试」`T_MF_OPENACC` 查不到该站点 id=64 数据时无法核对真实树节点字段。

## 交接与关联
- 2026-11-30 P0 成本交接边界：记录精确时间、写9节交接文档、重算新 DTSTART、约15秒后排下一跳、验证新会话在 DSH 会话列表顶部、停止当前会话；2026-12-01、2026-12-03、2026-12-04 再次按此边界执行。
- 2026-12-01「验证新会话置顶」因工具集无查询/纠正排序能力（`ops_discover_tools` 无匹配）无法执行。
- 与 dsh-cost-meter、agent-cost-hygiene 同属一批降本优化。
- 2026-11-29T11:43:02+08:00 审计状态 valid：描述与 skills 目录成本计量及技能文档记录现状一致，无相互矛盾证据。

<!-- MEMORY_FIELDS
{
  "category": "skill",
  "name": "zentao_analyzer",
  "source_extraction_id": "df506fd1edac4aebb18073ba1ceac2a4",
  "version": 17,
  "memory_type": "entities"
}
-->