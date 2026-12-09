# Summary
On 2026-12-09 at hop20, deleting building 粥粥2幢 from draft fund plan YKJH20261209001 (粥粥花园) succeeded and persisted after reload, but the reselect dialog's selectListByFundPlan returned total=0/rows=[], so the same building could not be selected again; the root cause was undetermined, with traffic landing and fix effectiveness pending.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: ...代理链路（hop19 修复后）POST `/api/v3.0/code` 经 8098 = 200；真机登录成功——已验证。
45 | - 【hop20 核心症状】删除 `粥粥2幢` 成功落库（reload 后行消失）；重选弹窗 `selectListByFundPlan` 返回 `total=0`/`rows=[]`，粥粥2幢无法再次选择——**症状已复现，根因未定性（流量落地/修复生效待查）**。
46 | - 禅道回写/提交：未执行。...

<!-- MEMORY_FIELDS
{
  "event_name": "reselect_symptom_reproduced",
  "goal": "Record reproduced bug",
  "summary": "On 2026-12-09 at hop20, deleting building 粥粥2幢 from draft fund plan YKJH20261209001 (粥粥花园) succeeded and persisted after reload, but the reselect dialog's selectListByFundPlan returned total=0/rows=[], so the same building could not be selected again; the root cause was undetermined, with traffic landing and fix effectiveness pending.",
  "ranges": "24-25",
  "source_extraction_id": "ab2527f558774bde918a20a6a2fd63ff",
  "version": 1,
  "memory_type": "events"
}
-->