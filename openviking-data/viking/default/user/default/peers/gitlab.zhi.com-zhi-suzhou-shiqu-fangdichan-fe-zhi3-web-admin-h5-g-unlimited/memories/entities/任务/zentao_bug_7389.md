# 禅道缺陷 7389 法定代表人脱敏电话校验
B 端机构基本信息「变更编辑」保存时，对未改动的后端脱敏法定代表人联系电话误做明文手机号格式校验；2026-12-10 已修复并提交子模块与父仓，正在禅道回写 resolved/fixed。

## 缺陷与根因
- 禅道 bug 7389 属苏州市房地产监测 V3 项目；product=7、project=200、execution=201、openedBy=zhunan。
- 现象：B 端机构基本信息页「变更编辑」保存时，法定代表人联系电话仍带后端脱敏值（如 135****2217），未改动却被按明文手机号格式校验，提示「请输入正确的法定代表人联系电话」。
- 交接文档 `D:\plan\苏州市房地产监测V3\HANDOFF-CHAIN-bug7389-phone-masked-validation-hop8-20261210-1824.md`（hop8）。
- 干扰项：保存时若只报「请选择加盟品牌」，选「无」后再保存；与电话 bug 无关。

## 修复与验证
- 修复：`zhi2-web-admin` 的 `src/views/toB/agencyRecord/detail.vue` 增加 `contactPhoneValidator`，字段值与 `originForm`/`beforeForm` 原值一致时跳过格式校验（与 `companyRecordAgency/change/detail` 口径一致）。
- 子模块 `8cbb1b214` 提交 `fix(toB): skip phone format validation for unchanged masked legal person phone`；父仓 gitlink 已更新。
- 验证：本地 8098（dist，代理 9002），机构 `91110000375690917W`；菜单 经纪机构管理 → 机构基本信息 → 变更 → 编辑，脱敏电话未改点保存无联系电话误报，提示「操作成功」；截图 fileID 26743（png）。

## 回写与环境坑
- 回写走 `mcp_gateway server=dbx`（连接「新禅道」）事务：UPDATE `zt_bug` 为 status=resolved/resolution=fixed/resolvedBuild=trunk/resolvedBy=tiany/assignedTo=openedBy，INSERT `zt_action`（14 列、files='26743'），UPDATE `zt_file` 挂 bug/7389，复核后 commit；禁止 commit 前删除验证截图。
- 2026-12-10 新会话接续 hop8：已开 DBX session 并 begin transaction，UPDATE zt_bug 影响 1 行；会话内未见 commit 完成确认。
- 环境坑：浏览器机构登录验证码 vision 易超时，用 HTTP `loginOnce` + `sessionStorage Admin-Token` 再进 `#/index`；B 端机构基本信息路由为 `#/jjjg/companyRecord`，非裸 `#/toB/agencyRecord/detail`。
- 父仓 rebase 子模块冲突时取子模块 `8cbb1b214` 指针。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "任务",
  "name": "zentao_bug_7389",
  "source_extraction_id": "2e1fd1387c7e42dbb890e162c8a60d24",
  "version": 1,
  "memory_type": "entities"
}
-->