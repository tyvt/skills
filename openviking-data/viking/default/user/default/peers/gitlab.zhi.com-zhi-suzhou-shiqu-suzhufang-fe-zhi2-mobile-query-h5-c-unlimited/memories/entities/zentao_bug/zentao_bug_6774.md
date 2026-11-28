# 禅道 Bug 6774
苏住房防汛 C 端「汛前检查」角色化文案缺陷：政府角色应显示「派出巡查组」，物业角色保留「出动人员(人次)」；2026-11-28 完成改码、构建与双角色实机截图验证，但确认弹窗中断导致未提交、未推送、未回写，已按 P0 硬交接（chain_id=禅道6774汛前检查角色文案，hop=1/10）。

## 需求与角色判定
- 禅道链接 http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=6774；该缺陷曾两次重新打开、需求逐步演进。
- 文案按角色区分：政府角色（街道/社区/区县/市）显示「派出巡查组」，物业人员保留「出动人员(人次)」。
- 角色信号为 `roles[].roleKey` 含 `wyqy`/`wyqygly` 标记为物业（B 端）；`admin` 属政府（G 端）。
- 复现：政府角色账号原显示「出动人员(人次)」，与期望「派出巡查组」不符。

## 修复与验证
- 排查确认没有其他文件硬编码该文案；基线构建成功后获用户批准，应用角色化文案改动并重新构建，构建通过。
- 政府角色实机显示「派出巡查组」，物业角色保留「出动人员(人次)」，两分支均通过。
- 双角色全页截图证据：`C:/Users/Administrator/AppData/Local/Temp/zentao-6774/verify-government-20261128-123744.png` 与 `verify-property-20261128-123718.png`，已附于会话。
- 本地部署由 `防汛C端.conf` 监听 8161/8162 直读 `dist`。

## 交接与遗留
- 验证确认弹窗被中断，故未提交、未推送、未回写禅道；截图保留待下一跳使用。
- 已按 P0 硬交接停手；交接文档 `D:/plan/苏住房防汛C端/HANDOFF-CHAIN-禅道6774汛前检查角色文案-hop1-20261128-1247.md`（9 节）。
- 下一跳新会话已排定 `2026-11-28 12:48:19 +08:00`，位于会话列表第一条；chain_id=禅道6774汛前检查角色文案，hop=1/10。
- 已清理 `.task-state` 构建产物并停止遗留浏览器后台任务。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "category": "zentao_bug",
  "name": "zentao_bug_6774",
  "source_extraction_id": "8828066e086a42f8bf06f267bbc2c8dc",
  "version": 1,
  "memory_type": "entities"
}
-->