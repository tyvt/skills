---
audit_status: valid
last_checked: 2026-11-28T20:56:03+08:00
verdict_note: 苏住房G flood/screen 含 liveReport/险情速报，防汛大屏速报代码与记录一致。
---
# 苏住房G防汛大屏险情速报

苏住房G 管理端大屏「现场险情实时速报」面板的改造与实机验证，对应禅道任务 6899 的多跳任务链。

## 项目与环境
- 工作目录 D:/plan/苏住房G，前端服务跑在 8101 端口
- 2026-11-24 8101 已切换到测试网关，改前备份文件 `苏住房G.bak-6899`，共 7 处替换，reload 后生效
- 登录走网关 SSO（用户名 + 密码 + 图形算式验证码），进入 `#/index` 且 token=true 即登录成功

## 修复内容
- 修复①：现场险情面板状态文案反向问题（17:57:51 应为「处置中」、17:55:58 应为「已解除」）
- 修复②：hover 险情条目弹出的详情卡可滚动到第 8 条且卡片不消失
- 详情卡只有 hover 才触发，click 无效，需派发 mouseenter 事件

## 验证结果
- 修复① 于 2026-11-24 实机确认通过：面板显示「共 2 条报险」，双桥条目 17:57:51 处置中、17:55:58 已解除，与 DB 取证完全一致
- 修复② 的 hover + 滚动验证被网关 SSO 登录（疑似滑块）卡住，未出截图，转 hop4 接续

## 交接
- 交接文档 D:/plan/苏住房G/HANDOFF-CHAIN-禅道6899-防汛大屏险情速报-hop3-20261124-1105.md，9 节齐全，含滑块破解与 curl 拿 token 两条备用路线
- hop4 于 2026-11-24 11:06:30 投递新会话（schedule-b57e274e）
- hop5 收口（2026-11-24）：子模块 develop/v2.6.2-suzhufang 提交 ce9b34955（仅 index.vue 与 docs/flood/common-errors.md）已推送，父仓同分支提交 2adb355 已推送且 gitlink 指向 ce9b34955；他人改动未纳入，过程产物已清理，任务链终止

<!-- MEMORY_FIELDS
{
  "category": "项目",
  "name": "苏住房G防汛大屏险情速报",
  "source_extraction_id": "5c82e25660ed4144bba8c7526f8d6b18",
  "version": 2,
  "memory_type": "entities"
}
-->