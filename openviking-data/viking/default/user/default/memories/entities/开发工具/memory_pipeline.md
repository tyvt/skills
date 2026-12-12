# memory-pipeline 决策记忆提取脚本
位于 D:\repository\skills\scripts\memory-pipeline 的脚本集，用于从代码仓库增量提取决策记忆并写入 OpenViking。

## 核心脚本与参数
- extract_decisions.py 为 Phase2 决策记忆提取入口，用法 python extract_decisions.py --only <repo> --wait 或 --wait --limit 20。
- 参数：--check 自检配置与关键词不写、--selftest 纯函数单测、--only 只处理指定仓（name 或 group/name）、--dry-run 只打印将写命令、--wait 实际执行写入、--limit 每仓最多决策数（默认 MAX_PER_REPO）、--cat 按类过滤（逗号分隔，默认全类）。
- --cat 可选分类为 bug_fix、bug_root_cause、config、deploy_env、decision。
- 每仓经 process_repo 处理后按仓 _state_save 保存状态，并对 pending_uris 执行 verify_written 校验落库。

## 写入机制
- 去重依赖 extract_state.json 的 done_sha 列表，该文件约 939 行。
- _write_with_retry 调用 ov(["write", uri, "--from-file", tmp])，明确不带 ov 的 --wait，以规避服务端语义处理导致的假超时，落库由 verify_written 校验；写入失败重试 3 次、间隔 2 秒。
- 脚本自身的 --wait 仅表示"实际执行写入"开关，与 ov 命令的 --wait 不是同一层；用户要求"正常 write、不加 wait=true"。
- write_memory.py 的 URI_PREFIX 为 viking://user/default/memories/entities/decisions/，写入前校验 frontmatter 必需字段 decision_id、source_repo、commit_sha、created 并做脱敏扫描；ov CLI 走非 memory_store，不触发会话抽取链路。

## 关键文件与既定结论
- 关键文件包括 extract_decisions.py、write_memory.py、extract_state.json、changed_files_ab_report.json、recall_anchors.json。
- 管道落点计划已 approved；扩量方向为 bug_fix / bug_root_cause / config / deploy_env 四类，不做 decision retrofit。

<!-- MEMORY_FIELDS
{
  "category": "开发工具",
  "name": "memory_pipeline",
  "source_extraction_id": "59deebaa2a8f429085c5565d5f270ff2",
  "version": 1,
  "memory_type": "entities"
}
-->