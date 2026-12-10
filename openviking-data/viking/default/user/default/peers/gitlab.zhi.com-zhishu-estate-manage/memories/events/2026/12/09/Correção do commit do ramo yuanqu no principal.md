# Correção do 提交 do ramo yuanqu no principal
Em 2026-12-09, o usuário questionou por que o commit `1f283a68` (`feat(msg): 禅道1497公告已读未读-新增已读记录表与标记已读接口`, requisito do 园区) aparecia no checkout principal. Verificou-se que ele pertence apenas a `develop/v2.6.2-yuanqu-wg` e foi trazido ao branch principal pelo commit `092601d`; o rollback para `a417922` já o havia removido, restaurando o gitlink de `zhi2-property` para `797c6738`, confirmado também no commit enviado `e6f1e4f`. O usuário perguntou ainda se o empacotamento no GitLab usava apenas a分支 2.6.2 sem incluir requisitos do 园区, mas a verificaçãofinal ainda não foi respondida.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: Entering 'zhi2-property'
HEAD is now at 1f283a68 feat(msg): 禅道1497公告已读未读-新增已读记录表与标记已读接口
这个是园区的需求，应该在园区分支，怎么也带到这里面了
**assistant [peer=gitlab.zhi.com-zhishu-estate-manage]**: 你贴的是 `Entering 'zhi2-property'` 后 checkout 到园区提交 `1f283a68`。我先查清当前实际状态、这个提交的归属分支、以及父仓 gitlink 的历史——确认是历史遗留还是我回退时引入的。
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: [cwd: resolvedFrom="D:\\repository\\estate-manage"; cwdSource="workingDirectory"]
=== zhi2-property 当前状态 ===
worktree HEAD: 797c6738aa35b1a836418318ca848bc2e006c485
branch: ?? _review.json
=== 1f283a68 归属分支 ===
  develop/v2.6.2-yuanqu-wg
  remotes/origin/develop/v2.6.2-yuanqu-wg
=== zhi2-property 各分支 HEAD ===
develop/v2.6.2                 refs/heads/develop/v2.6.2
797c6738aa35b1a836418318ca848bc2e006c485
develop/v2.6.2-yuanqu-wg       1f283a68a52e1f77c2c2555261626363d4d769dd
develop/v2.6.2-yulin           refs/heads/develop/v2.6.2-yulin
d4283e00a8b3a889dad9b8a6aa0d0451540278b0
=== 父仓 gitlink 历史 ===
a417922    797c6738aa35b1a836418318ca848bc2e006c485
092601d    1f283a68a52e1f77c2c2555261626363d4d769dd
e6f1e4f    797c6738aa35b1a836418318ca848bc2e006c485
=== 提交信息 ===
1f283a68a52e1f77c2c2555261626363d4d769dd 2026-12-09 feat(msg): 禅道1497公告已读未读-新增已读记录表与标记已读接口

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhishu-estate-manage]**: 查清了，结论是:**这条园区提交已经不在主分支了，刚才的回退+推送正好把它清掉了。** 你贴的是回退前的日志。

**因果链：**
- `1f283a68`（禅道1497公告已读）只属于园区分支 `develop/v2.6.2-yuanqu-wg`，主分支 `develop/v2.6.2` 的 zhi2-property HEAD 是 `797c6738`。
- 它被带进主分支，是提交 `092601d`「同步14个子模块指针至最新(7418修复+**yuanqu-wg拉取**+公告已读+维修深链)」干的——那条提交把 14 个子模块指针一律更新成了各自园区分支的 HEAD，其中 zhi2-property 就是 `1f283a68`。这是指针同步时误把园区分支带进了主分支。
- 你贴的 `Entering 'zhi2-property' / HEAD is now at 1f283a68` 正是 CI #25047（当时跑的就是 092601d）里的那行。

**现状（已修复）：**
- 回退到 a417922 后，父仓 gitlink 恢复为 `797c6738`（主分支正确版本）。
- 已推送的 `e6f1e4f` 里 zhi2-property gitlink = `797c6738`，本地/远程一致。
- 当前工作区 zhi2-property HEAD = `797c6738`，园区提交 `1f283a68` 已移出主分支指针。

所以不用再动。如果你要的是**防止以后再犯**——即别让 `develop/v2.6.2` 的父仓指针再同步到 yuanqu-wg 分支——那是个独立的防护措施（比如同步脚本按子模块的实际分支过滤），需要的话我单独出方案。

<!-- MEMORY_FIELDS
{
  "event_name": "Correção do commit do ramo yuanqu no principal",
  "goal": "Corrigir commit do ramo yuanqu",
  "summary": "Em 2026-12-09, o usuário questionou por que o commit `1f283a68` (`feat(msg): 禅道1497公告已读未读-新增已读记录表与标记已读接口`, requisito do 园区) aparecia no checkout principal. Verificou-se que ele pertence apenas a `develop/v2.6.2-yuanqu-wg` e foi trazido ao branch principal pelo commit `092601d`; o rollback para `a417922` já o havia removido, restaurando o gitlink de `zhi2-property` para `797c6738`, confirmado também no commit enviado `e6f1e4f`. O usuário perguntou ainda se o empacotamento no GitLab usava apenas a分支 2.6.2 sem incluir requisitos do 园区, mas a verificaçãofinal ainda não foi respondida.",
  "ranges": "76-89",
  "source_extraction_id": "243c177938a445d086bd56a7dbb58996",
  "version": 1,
  "memory_type": "events"
}
-->