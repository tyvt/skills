# extract_decisions.py
extract_decisions.py 是多仓库记忆提取管道中负责从仓库提交抽取决策、分类记忆并写入记忆的脚本。

## 位置与状态
- 路径为 `scripts/memory-pipeline/extract_decisions.py`。
- 2026-12-12 已提交 commit 446f0c6eb，提交信息为“fix(memory-pipeline): 清洗无正文 commit 的 parts[3] 并补全 skipped 归因(SKIP_REASONS)”。
- 修复共 +49/-2 行，并已推送到 main。

## 关键行为
- 2026-12-12 新增模块级 SKIP_REASONS={dup,check_fail,write_failed,no_signal}，process_repo 入口按仓清零。
- 解析改为 len(parts)<3 才丢弃、len==3 补空 body、parts[3].rstrip("\x1f")。
- 各跳过点补 SKIP_REASONS 记账，并在两个 return 前断言 skipped 等于各原因合计。
- main() 每仓打印 reasons=dup/check_fail/write_failed/no_signal。

## 参数行为
- `--limit` 参数默认值为 20；真实写入时每个仓库上限为 20 条。
- dry-run 会绕过 limit 限制，候选数可达 583。

## 已知注意点
- 实测为四段输入中空正文 parts[3] 经 strip 后为空，len==3 才是真实分支，不用“3 段 split 缺陷”说法。
- rec.strip() 会剥掉尾部 "\x1f"，因为 "\x1f".isspace() 为真。
- dedup_key 过滤单字符词，selftest 区分 subject 必须用多字符 Charlie/Delta。
- 同一时刻不得启动第二个该脚本。

<!-- MEMORY_FIELDS
{
  "category": "脚本",
  "name": "extract_decisions_py",
  "source_extraction_id": "708f3d3170d84cb7a9efa1736a1f3083",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "entities"
}
-->