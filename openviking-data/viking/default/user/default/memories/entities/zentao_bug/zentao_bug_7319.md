# 禅道缺陷 7319
禅道缺陷 7319 是苏住房防汛C端首页「双晒公示」完成率为 0 时环形图出现小绿点的问题，2026-12-07 hop1 交接后修复与实机验证已通过，禅道回写、提交推送与清理仍在进行。

## 问题与目标
- 禅道链接 http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7319；用户原话「为0不要显示环形图里面的小绿点」。
- 现象：完成率为 0 时环形图 12 点位置出现绿色小点；验收为 0 值不显示彩点/绿点、保留灰色轨道与 0% 文案、>0 进度段正常显示。
- 元数据（2026-12-07 查询）：status=active、openedBy=lichandan、assignedTo=tiany、product=9、project=141、execution=142；附件 D:\禅道附件\bug\7319\file26067_image.png（问题）、file26068_image.png（期望）。

## 根因与修复
- 根因：`stroke-dasharray="0, 100"` 配合 `.donut-seg { stroke-linecap: round }`（`src/pages/home/index.vue:810`），0 长度段被渲染成圆点。
- 修复：`src/pages/home/index.vue` 三处环形图共 6 段加 `v-if="值>0"`（行 463/464/465、529/530、644），diff 干净 6+/6-；范围经 P1 建议由完成率一处扩为三处（用户确认推荐方案）。
- 计划：`D:\plan\苏住房防汛C端\session-5be56f78-08cb-41f4-83f8-5b36c0b53f3c.md`，plan_review v2 PASS 92/100，approved_sha256=d9fe9e589cd897050e988eb688e603591cf4ae36314b05f38d75f1db7a344b31。

## 验证与证据
- 基线 `npm run build` EXIT=0、16 条 sass 告警；修复后 EXIT=0、告警 16 条与基线一致。
- 复现走 agent-browser 本地 8150 `#/pages/home/index`，会话 `bug7319-4382d7d38d88`，token 注入 `sessionStorage(flood-token-v1)`；旧态 15 段全 0。
- 实机验证：cache-bust `?v=7319fix2` 加载新 JS `index-a4xZwpBt.js`，DOM `totalSeg=0 zeroSeg=0 tracks=12 rateTexts=10 rate0=10`，analyze_image 确认三环无彩点、轨道+文案保留。
- 截图 `...\Temp\bug7319-verify-20261207-170300.png` 已入会话并经用户确认「验证通过，提交并回写」；证据图已上传禅道 fileID=26077（png）。

## 交接状态与待办
- chain_id=bug7319-donut-zero-dot、hop=1；交接文档 `D:\plan\苏住房防汛C端\HANDOFF-CHAIN-bug7319-donut-zero-dot-hop1-20261207-1703.md`（61 行）；触发因本会话等效成本 1.01M 越过 1.00M mid 档位。
- 本跳进度（2026-12-07）：已重跑 `zentao-resolve.mjs` 生成新 SQL（comment 仅一张 `<img src="{26077.png}">`），查得现状 openedBy=lichandan/product=9/project=141/execution=142，已开新禅道事务 session `mcp-session-e809dbec-8c8e-4c93-a8ee-75a74e376674`，准备 begin。
- 待办：① 禅道回写事务（UPDATE zt_bug resolved/fixed/指派 lichandan/resolvedBy=tiany → INSERT zt_action 14 列含图 26077 → UPDATE zt_file objectID=7319 → 复核 → commit → close）；② dev 提交推送；③ 清理 `$TEMP\zentao-7319\` 等产物；④ 收尾 job_list。
- 完成判定：禅道 resolved/fixed 且 comment 含图 26077、代码已提交推送、产物已清理；证据图须先入禅道再删本地产物。
- 坑：勿重跑已完成项；8150 缓存旧 JS 须 cache-bust；agent-browser eval 用 IIFE；回写只走新禅道、每步带 connection_name 与 session_id、comment 走 `--comment-file`。

<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7319",
  "source_extraction_id": "0c7e9559ff1941ed944f9ef45d67c7ae",
  "version": 1,
  "memory_type": "entities"
}
-->