# 禅道缺陷 7192 表决详情楼幢号模糊搜索
锡山物管业主自治模块后端 zhi2-autonomy（父仓 estate-manage）的表决详情页「决策范围」楼幢号不支持模糊搜索；2026-12-03 已修复并推送子模块与父仓，实机验证与禅道回写未做。

## 缺陷与验收
- 禅道 bug 7192：《【锡山物管】业委会选举表决详情，楼幢号不能模糊搜索》。
- 验收口径：表决详情页（正确 ID `2128083461511606272`）「决策范围」楼幢号输入 `10` 能模糊搜到 10幢，与申请详情页一致；原要求 agent-browser 实机截图、用户确认后提交推送，并回写禅道 7192（含图）。
- chain_id=`bug7192-表决详情楼幢号模糊搜索`；上一跳 hop10 达 maxHops=10 判定链路终止，2026-12-03 用户授权继续，随后又指令跳过实机验证、仅提交推送。

## 修复与交付
- 根因：`DecisionRangeMapper.xml` L133/L321 使用 `upper(police_no) = ...` 精确匹配，应改为 `like concat`。
- 子模块 `zhi2-autonomy`：`DecisionRangeMapper.xml` L133/L321 将 `=` 改为 `like concat`；提交 `a3c6c6ee` 推送 `origin/develop/v2.6.2`，远端 SHA 一致。
- 父仓 `estate-manage`：gitlink 更新至 `a3c6c6ee`，提交 `4cec1fe6` 推送成功，远端 SHA 一致；提交仅 `git add` 目标文件。
- mapper 为 mybatis 资源文件，沿用改后 compile rc=0 基线未重跑编译；提交前发现 `target/zhi2-autonomy-server.jar` 仍是旧代码（精确匹配）、仅 `target/classes` 是 like 修后版，jar 从未重打包；已临时替换 jar 内 mapper 供本地验证，jar 位于 target 产物目录未纳入提交，源文件已提交。

## 联调环境与验证阻塞
- 修后 jar 在本地 9606 启动成功（Nacos 192.168.1.110:18848 连通，UTF-8 且 `register-enabled=false` 禁注册以防污染 dev 命名空间）；接口路径为 `/v2.0/autonomy/decisionRange/page`（无 /api 前缀）。
- 本地数据源 `192.168.1.110:15236/ZHISHU_AUTONOMY`（Nacos 共享 druid 配置，test/dev profile 同库）查不到目标表决 `2128083461511606272`：decisionRange `policeNo=10` 与全量均 total=0，带 Authorization Bearer token 亦然，decision 详情报「未查询到表决信息」。
- 网关 `172.10.6.1:8080` 有 1009 行含 10幢但跑旧代码，actuator/env 未暴露无法读其配置；新代码与有数据环境凑不到一起，无法产出「10幢」验证图。
- 未做：实机验证/截图、禅道 7192 回写（无图按前端验证门禁止回写，纯文字回写需用户另行授权）；本跳临时产物（jar 修补脚本/启动脚本/日志）已删、本地后端 job 已停，保留 hop9 证据文件。

<!-- MEMORY_FIELDS
{
  "category": "任务",
  "name": "zentao_bug_7192",
  "source_extraction_id": "27fb48cd511c4483b09744e9132ca043",
  "version": 2,
  "memory_type": "entities"
}
-->