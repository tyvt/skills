---
name: glab-cross-repo-issue-create
description: 在 deck 绑定仓与 GitLab 目标仓不一致时，用 glab 创建/更新跨仓 issue、写阻塞注释并回写本仓 deck 票评论；当需要给后端或其他项目开 GitLab 票、批量开票、或把链接写进另一仓 issue 正文时使用。
whenToUse: 本工作区 deck 无法跨仓挂原生阻塞边；开票或改正文前要先确认 glab 登录与旗标；更新 issue 正文必须保留原值并避免把路径当正文写入。
---

# glab 跨仓开票与正文更新

## Steps

1. **确认工作区与目标仓**
   - 用 `deck_context`（或等价方式）确认当前 deck 绑定的是哪一仓。
   - 明确 GitLab 目标项目路径（如 `zhi/v3/szfc-mgmt/be`），与 deck 绑定仓不同时走本技能，不要指望 deck 跨仓挂阻塞边。

2. **确认 glab 可用与登录**
   ```powershell
   $g = Get-Command glab -ErrorAction SilentlyContinue
   if ($g) { $g.Source; glab --version } else { Write-Output "glab NOT INSTALLED" }
   ```
   ```powershell
   $env:GITLAB_HOST = 'gitlab.zhi.com'   # 按实际 GitLab 主机替换
   glab auth status 2>&1 | Select-Object -First 20
   ```
   未登录则先完成 `glab auth login`，再继续。

3. **（可选）列出目标仓可用标签**
   ```powershell
   $env:GITLAB_HOST = 'gitlab.zhi.com'
   glab label list -R <group/project/path> 2>&1 | Select-Object -First 25
   ```
   建票时用已存在的 `-l` / `--label` 名称，避免随意拼标签名。

4. **正文写入本地临时 Markdown**
   - 在工作区（或 `D:\plan\...` 等可写目录）写 `tmp-issue-<short-name>.md`，UTF-8，含目的、背景、依赖链接、分支约定等。
   - 多张票则一张 md 对应一张 issue。

5. **创建 issue（非交互）**
   - 旗标不确定时先查帮助，再执行一次：
     ```powershell
     glab issue create --help 2>&1 | Select-String -Pattern '^\s+(-|--)(t|d|label|l|description)' | Select-Object -First 20
     ```
   - 成功模式（glab 1.x）：
     ```powershell
     $env:GITLAB_HOST = 'gitlab.zhi.com'
     glab issue create -R <group/project/path> `
       -t "<标题>" `
       --description-file "D:\path\to\tmp-issue-foo.md" `
       -l ready-for-agent
     ```
   - **不要**使用 `-F`（会报 `unknown shorthand flag: 'F'`）。
   - **不要**仅用 `-m` 充当正文（非交互模式会要求 `--title` 与 `--description` / `--description-file` / `--template` / `--attach`）。
   - 记录命令输出中的 issue URL。

6. **跨仓阻塞关系：用 note，不用 deck 阻塞边**
   ```powershell
   glab issue note -R <目标仓> <issue_iid> -m "阻塞关系：本票阻塞 <前端实施票 URL>。前端不得在本票上线前合并。"
   ```
   对每张需要声明依赖的后端票各写一条 note。

7. **回写本仓 deck 票（评论）**
   - 用 `deck_issue_patch`（或本仓 deck 工具）在**当前绑定仓**的实施票上追加评论：列出后端票链接，并说明 deck 无法跨仓挂原生阻塞边、以评论记录。

8. **更新另一仓 issue 正文（保留原值）**
   - 更新前备份：
     ```powershell
     cd '<绑定仓本地路径>'
     $o = glab issue view <iid> -F json 2>&1 | Out-String | ConvertFrom-Json
     $original = $o.description
     # 将 $original 另存为本地文件或变量，供对比
     ```
   - 在本地编辑完整新正文（含原意 + 新增链接），保存为 md 文件。
   - 提交更新时**只**用 `--description-file` 指向该 md；**绝不**把文件路径当作 `--description` 的字符串参数（否则票面会变成路径文本，原正文丢失且 GitLab 侧常无版本可回滚）。
   - 更新后回读校验：
     ```powershell
     $o2 = glab issue view <iid> -F json 2>&1 | Out-String | ConvertFrom-Json
     $d = $o2.description
     # 断言：$d 不是 *.md 路径字符串；长度与 $original 同量级（除非刻意精简）
     ```

9. **清理临时文件**
   ```powershell
   Remove-Item -Force "D:\path\to\tmp-issue-*.md"
   ```
   开票/更新链结束后删除步骤 4 的临时 md，避免残留含内部链接的正文草稿。

## Pitfalls

| 现象 | 原因 | 做法 |
|------|------|------|
| `unknown shorthand flag: 'F'` | 误以为 `-F` 是 description 文件 | 使用 `--description-file <path>` |
| 非交互缺少 title/description | 只用 `-m` 或未传正文文件 | `-t` + `--description-file`（或 `--description "-"` 开编辑器，脚本链优先文件） |
| 票面正文变成 `C:\...\fe12-desc.md` | `glab issue update --description <文件路径>` 把路径当字面量写入 | 一律 `--description-file <path>`；更新前 `view -F json` 备份 |
| 误以为已挂 deck 阻塞边 | deck 工具链不跨仓 | 目标仓 `glab issue note` + 本仓票评论 |
| 标签创建失败 | 标签名不在目标项目 | 先 `glab label list -R ...` |
| 连错 GitLab | 未设 `GITLAB_HOST` | 与 `glab auth status` 显示的主机一致 |

## Verification

- `glab auth status` 对目标 host 显示已登录。
- 每张新建票：命令输出含 `/-/issues/<iid>` URL；`glab issue view <iid> -R <repo>` 正文与临时 md 一致（非路径字符串）。
- 阻塞：目标仓 issue 上存在说明前端/实施票依赖的 note；本仓 deck 票有对应评论与链接。
- 正文更新：`view -F json` 前后 description 长度合理、内容含预期链接、不等于临时文件路径。
- 工作区无遗留 `tmp-issue-*.md`（除非用户要求保留草稿）。

## Related

- 本仓 deck 开票/分诊（不跨仓）：见 `deck-issue-triage` 等 deck 技能。
- 长会话交接：见 `session-handoff`。
