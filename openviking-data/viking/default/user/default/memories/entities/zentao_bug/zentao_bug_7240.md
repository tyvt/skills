# ZenTao Bug 7240
禅道缺陷 7240：2026-12-03 处理工作台「我的」页设计缺陷，要求个人信息手机号禁止编辑并移除「修改密码」入口。

## 需求与来源
- 链接 http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7240，类型 designdefect（设计缺陷），附 2 张截图。
- 两项需求：个人信息页手机号改为只读不可编辑；「我的」页删除「修改密码」入口。
- zt_action 无评论，长 steps 用分段子串读取（DBX 单元格 200 字上限）；按技能先读评论与截图再定位代码。

## 修复实施
- 计划评审 81/100、0 P0；P1 建议移除保存时手机号格式校验并保留原 `form.phone`（不写 `--` 占位），用户确认后实施。
- personal-info.vue：手机号改只读文本，从 handleSave 删除手机号 trim 与格式校验，仍提交原 `form.phone`。
- index.vue 删除「修改密码」入口与 handler，pages.json 删除路由并删除页面文件；grep 确认无悬挂引用。
- 共 4 处改动，项目为 uni-app；`build:h5` exit 0，dist 为最新构建。

## 验证与交接
- 测试环境 8182 服务最新 dist 并代理测试后端；agent-browser 登录（验证码 `0*9=?`→0）截图确认「我的」页已无「修改密码」。
- 触发 P0 成本交接：9 节文档 `D:/plan/物业手持B端/HANDOFF-CHAIN-禅道7240工作台我的功能优化-hop1-20261203-1705.md`，下一跳 `session-3786af61...` 于 17:05:46 投递。
- 未完成：个人信息页手机号只读截图、present/内嵌/用户确认、提交推送、禅道回写附图与产物清理。

<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7240",
  "source_extraction_id": "a4f64108b32a4cf8a52392c766d24317",
  "version": 1,
  "memory_type": "entities"
}
-->