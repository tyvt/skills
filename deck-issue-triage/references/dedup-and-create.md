# 查重与建票细则

## 列表扫描

| 场景 | 调用 |
|------|------|
| 标准 BUG 查重 | `deck_issue_list` `state=open` + `labels=["bug"]` `limit=200` |
| 同上 closed | `deck_issue_list` `state=closed` + 相同 labels/limit |
| 标签列表为空时 | 可 `state=all` `limit=200`，用标题/关键词人工比对，并检查 `truncated` |

**必须**在结论中说明：两次扫描的 state、是否 0 命中、是否截断。

## 相近票深读

对候选票：

```text
deck_issue_get key=<票键> body=full comments=20
```

（`comments` 按需要加大；eval 要求显式 comments>0。）

输出给用户或正文时：

- **重复**：说明与哪张票同现象、为何不必新建。
- **不重复**：列出差异点（页面、分支、接口字段、回归范围等）。

## 已关闭候选的拍板门

命中 closed 票时的判定顺序：

| 情形 | 动作 |
|------|------|
| 现象一致，页面/文件也一致 | 复用该票或补链评论，不新建 |
| 现象一致，但页面/文件不同（如详情页 `detail.vue` vs 统计详情页 `stats.vue`） | **不直接复用，也不直接新建**；先 `ask_user_question` 选项框请用户拍板 |
| 现象本身不同 | 结论写明差异点后正常新建 |

`ask_user_question` 选项框示例（问题里带上扫描结果与差异，一次问清）：

```text
header=查重确认 id=dedup
question=查重扫描 open/closed 的 bug 标签单：open 0 张，closed 2 张。候选 #2「<候选标题>」（已关闭，<修复提交/日期>，改的是 detail.vue 详情页）与本单「<本单标题>」现象相同但页面不同（stats.vue 统计详情页）。这两个是不是同一个问题？
options:
  - 不是同一个问题（推荐）：<页面/文件差异与为何要新建>
  - 是同一个问题，复用 #2：不新建，补链评论
```

拍板之后：

- **「不是同一个问题」** → 允许 `deck_issue_create`。新票**正文**写入：
  - 查重扫描结果：open/closed 各扫了什么 labels、各命中几张、是否 `truncated`；
  - 候选票键 + 标题 + 关闭状态 / 修复提交；
  - 结论：与 #N 非同一问题，差异在页面/文件（如统计详情页 `stats.vue` vs 详情页 `detail.vue`）。
- **「是同一个问题」** → 不新建，按复用/补链评论处理。
- 无论哪种拍板：`deck_issue_report` 的 `note` 同步写一句结论（如「禅道 7729 新建 BUG 单，查重结论：与已关闭 #2 非同一问题（统计详情页 stats.vue vs 详情页 detail.vue）」）。
- 拍板结论不能只留在对话里：票面正文与 `note` 至少各留一处可追溯记录。

## deck_issue_create 参数契约

| 字段 | BUG（未诊断） | 规格票 |
|------|----------------|--------|
| kind | `bug` | `spec` |
| labels | `["needs-triage"]` 等，**无** `bug` | `["ready-for-agent"]` 等，**无**类型标签 |
| 自动行为 | 回执常提示补 `bug` 标签 | 按后端规则补类型标签 |

即使需求里明确说「带 bug 标签」，`labels` 也只放流程标签，类型标签由 `kind` 自动补。

正文建议区块：来源、实际、期望、复现步骤、查重结论（命中候选与差异）；工具可能自动补 `## 进度`。

## 幂等与上报

- 5 分钟内同会话、同标题、同 labels → 复用同一 `key`。
- 成功后：`deck_issue_report` `key=<返回 key>` `note=<可选说明>`。
- **不要**为「确认状态」再读票；以 create 返回的 ticket 对象为准（eval：should）。
