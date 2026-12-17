# Spill 文件与 bodyDigest

## 何时发生

`deck_issue_get` 返回提示正文或评论过长，完整内容在 **spill 文件路径**（工具回执中给出）。

## 正确取数

1. **禁止**用裸 `grep` / 广域搜索探索 spill（易触发 agent-guard 探索门禁）。
2. 用 `read` **定点**读取：已知偏移、行号范围或工具提示的片段位置。
3. 若需结构化字段（comments、body、digest）：
   - 用 **pwsh** 读取 spill 中**包含完整 JSON 的那一行**（或连续行拼接后解析）。
   - `ConvertFrom-Json` 失败时：检查是否取错行号、是否截断；修正行号后重试，**不要**放弃或把整文件塞进上下文。

## bodyDigest 用于 patch

- 每次 `deck_issue_patch` 修改 `body` 前，以**该次 patch 之前最近一次成功读票**得到的 `bodyDigest` 为准。
- 若读票后他人又改过正文，需重新 `deck_issue_get` 再 patch。

## 验证自检

- 能指出：comments 从哪次 read/JSON 解析得来。
- 流程描述中不出现「对 spill 目录 grep 盲搜」。
