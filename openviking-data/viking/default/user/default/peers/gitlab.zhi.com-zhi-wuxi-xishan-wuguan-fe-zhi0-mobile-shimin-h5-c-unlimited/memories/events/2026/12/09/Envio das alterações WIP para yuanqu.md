# Envio das alterações WIP para yuanqu（记录）
Em 2026-12-09, o usuário corrigiu que as funcionalidades WIP em zhi2-maintenance e zhi2-property deviam ser enviadas ao ramo yuanqu e confirmou commit e push para origin/develop/v2.6.2-yuanqu-wg, após sincronização com o remoto.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: 这写功能都应该提交到yuanqu分支上啊
...
**assistant [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: 构建仍在后台跑（已编译到 autonomy-server，含这些 WIP 代码，构建结果会反映它们能否编译通过），不受git操作影响。

先把你说的"这些功能"对齐清楚：我排查到的两处 WIP 就是
- **zhi2-maintenance**：C端「按维修项目查询可选维修申请（公告深链）」新接口
- **zhi2-property**：禅道1497「公告已读未读」

它们当前检出的分支**就是 `develop/v2.6.2-yuanqu-wg`**（yuanqu 工作组分支），只是还没 commit，且落后远端 5/3 个提交（所以我刚才 ff-only 拉取跳过了它们）。

提交是不可逆动作，且这两处是别人写的代码，我需要你拍板两点再动手：
**user [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: {"answers":[{"id":"commit_scope","selected":["是，两处都提交（推荐）"]},{"id":"push_or_not","selected":["commit 并 push 到 origin/develop/v2.6.2-yuanqu-wg"]}]}
**assistant [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: 明白：两处都提交，先同步远端最新再 commit，然后 push 到 `origin/develop/v2.6.2-yuanqu-wg`。

这两处都落后远端（maintenance 落后5、property 落后3），且有未提交 WIP。安全顺序是：先确认远端新增提交没碰这些 WIP 文件 → 用 rebase 或 stash+pull 把本地基线追平 → commit → push。先查远端那几个提交改了哪些文件，确认不冲突。

<!-- MEMORY_FIELDS
{
  "event_name": "Envio das alterações WIP para yuanqu",
  "goal": "Enviar alterações WIP",
  "summary": "Em 2026-12-09, o usuário corrigiu que as funcionalidades WIP em zhi2-maintenance e zhi2-property deviam ser enviadas ao ramo yuanqu e confirmou commit e push para origin/develop/v2.6.2-yuanqu-wg, após sincronização com o remoto.",
  "ranges": "51,58-60",
  "source_extraction_id": "51db0d1acaee488c8931a3606a4af76a",
  "version": 1,
  "memory_type": "events"
}
-->