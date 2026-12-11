# extract_decisions.py
scripts/memory-pipeline/extract_decisions.py 是 Phase2 决策与分类记忆提取脚本，路径为 D:\repository\skills\scripts\memory-pipeline\extract_decisions.py。

## 入口与分类
- main() 提供 --check、--selftest、--only、--dry-run、--wait、--limit 与 --cat。
- --cat 白名单为 bug_fix、bug_root_cause、config、deploy_env、decision，逗号分隔；parse_cat_filter 对非法值抛 ValueError。
- state 关键键为 done_sha、decisions、category_done、category_keys；非 dry-run 会保存 state 并用 verify_written 回读 pending_uris。

## 发现与去重
- discover(only) 子模块优先：展开有 .git 的子模块；无子模块或配置 import_no_submodule_repo 时导入主仓，并排除 exclude_dirs 与 exclude_patterns。
- only 可按子模块 name 或 group/name 过滤。
- is_decision 先套 SKIP 跳过模式，再用 EN 与 ZH 关键词做候选召回；classify_categories 负责分类。
- dedup_key 将 subject 与 body 小写、去标点、去停用词后按词集 sha1 取前 16 位。

## 文件与自检
- _changed_files 用 `git show --stat --format=` 列变更文件，取前 12 个；rename 取新路径，空格路径保留，空输出或异常回退空串并告警。
- selftest 覆盖原六项、三类召回、禅道 id、跨类隔离、decision 键不变、分类字段、state，以及 v3 的 rename、白名单、cats 双路、pending、timeout、回读。
- 2026-12-11 dry-run 流程打印每仓 written/skipped 与 summary；继续扩量优先对 bug_fix、config、deploy_env 找 backlog。

## 当前流程
- 小批量写入建议：锁清后运行 `python extract_decisions.py --cat bug_root_cause --only <仓> --wait --limit 7`，记录 pending_uris 与 state 中新 category_keys。
- 写入后运行 `python recall_diagnose.py --json`，可选运行 changed_files_ab.py 与子树 reindex；reindex 避开 -G，超时则只验收 find。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "脚本",
  "name": "extract_decisions",
  "source_extraction_id": "afa60056817a4265993edac1b932f133",
  "version": 1,
  "memory_type": "entities"
}
-->