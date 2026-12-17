---
name: deck-issue-handoff-closeout
description: 本技能在接续 handoff 时同步既有 deck issue 正文分诊状态终态，用 body digest 乐观锁 patch、回读、上报并收口；当用户说“接续 handoff”“同步 issue 正文”“正文待拍板”“收口分诊”时使用。
whenToUse: 交接文档未完成项集中在既有 deck issue 正文仍写“待拍板”，且标签和 Agent Brief 已是 bug + ready-for-agent；不用于初始分诊、业务代码修复、禅道回写、重发 Brief 或排下一跳。
---

# Deck Issue Handoff Closeout

## Steps

1. 直读交接文档，确认 `hop`、未完成项、完成判定。`<...>` 为运行时实参。调用：`pwsh(description=读取交接文档全文 command=Get-Content -LiteralPath '<HANDOFF_DOC_ABS>' -Encoding UTF8 -Raw)`。不要用 `orchestrate full` 的 `python -c` 打印文件。
2. 取上下文和票：`deck_context`；`deck_issue_get(key=<票键> body=full blocking=false)`。核对 Agent Brief 时追加 `comments=<N>`（最大 200）；评论默认 0 不代表未发，`blocking=false` 时“阻塞别人”空值不代表 0。
3. 取 digest：优先用回执 `body.digest`/`data.body.digest`；若只有 spill，先 `grep(pattern=digest path=<SPILL_ABS>)`，再只解析 JSON 行：

```powershell
$lines = Get-Content -LiteralPath '<SPILL_ABS>' -Encoding UTF8
$jsonLine = $lines | Where-Object { $_ -like '{"data"*' } | Select-Object -First 1
$obj = $jsonLine | ConvertFrom-Json
'DIGEST=' + $obj.data.body.digest
'BODYLEN=' + $obj.data.ticket.body.Length
```

4. 保存并读取正文：

```powershell
Set-Content -LiteralPath '<OLD_ABS>' -Value $obj.data.ticket.body -Encoding UTF8
Get-Content -LiteralPath '<OLD_ABS>' -Encoding UTF8 -Raw
```

核对幂等键和待拍板段存在。
5. 只对分诊状态段做字面替换，保留幂等键、来源链接和其他段落。已证实替换：

```powershell
$b=Get-Content -LiteralPath '<OLD_ABS>' -Raw -Encoding UTF8
$b=$b.Replace('- **真实状态**：`bug` + `needs-triage`；诊断完成，待维护者拍板；未改业务代码、未转终态、未关闭。','- **真实状态**：`bug` + `ready-for-agent`；诊断完成并已分流终态；未改业务代码、未关闭。')
```

同法把分类结论、Q1/Q2、回复后动作等旧待拍板表述改为终态；不要按记忆补句或改标签、评论、业务代码、禅道。
6. 写新正文并检查：`Set-Content -LiteralPath '<NEW_ABS>' -Value $b -Encoding UTF8`；`read(file_path='<NEW_ABS>')`；确认 `needs-triage`/待拍板归零、幂等键未变。
7. 带当前 digest 乐观锁 patch：`deck_issue_patch(key=<票键> body=<NEW_ABS 正文全文> digest=<DIGEST>)`；字段名按工具当前 schema。stale/mismatch 时重新取票和 digest，不强推。
8. patch 回读：看回执 `ticket.body`，必要时 `deck_issue_get(key=<票键> body=full blocking=false)`。必须确认 `bug + ready-for-agent`、分诊段终态、旧表述已无、幂等键未变；Brief 已终态则不重发。
9. 上报收口：`deck_issue_report(key=<票键> note=接续 <hop>：同步 issue #<票键> 正文分诊状态为终态，完成上报。)`。备注只回显不进路线；未完成项清零则不排下一跳。
10. 清理临时文件：`pwsh(description=清理本会话临时正文文件 command=Remove-Item -LiteralPath '<OLD_ABS>','<NEW_ABS>' -Force -ErrorAction SilentlyContinue; Write-Output cleaned)`。

## Pitfalls

- 整文件 `ConvertFrom-Json` 会被工具提示正文打断；先筛 JSON 行。
- `orchestrate full` 的 python -c 因绝对 workdir/安全参数校验失败；用 `Get-Content -LiteralPath -Raw`。
- 只搜嵌套 `body.digest` 可能漏顶层 digest；用 `data.body.digest`。
- 精确替换而非整篇重写；不改业务代码、不提交、不回写禅道、不重发已存在 Brief。
- patch 回读通过前不 report；清零后不排下一跳。

## Verification

- 交接文档、`deck_context`、`deck_issue_get`、digest 均已取得。
- 新正文只改分诊状态段，幂等键保留，旧待拍板表述为 0。
- patch 回读显示 `bug + ready-for-agent`；`deck_issue_report` 成功；临时文件已清理；无下一跳。
