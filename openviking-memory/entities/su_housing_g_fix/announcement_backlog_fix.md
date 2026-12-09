# ZenTao 7106 announcement and backlog fix
苏住房G property handheld B-end fix for ZenTao 7106: the announcement publish unit rendered the literal "发布单位", and clicking back caused a 404 on /property/backlog/statistics.

## Problem and scope
- Symptom 1: the announcement publish unit displayed the literal placeholder "发布单位" instead of a real value.
- Symptom 2: clicking back hit /property/backlog/statistics and returned 404.
- Repo is the property handheld B-end; both symptoms were in scope; frontend and backend changes were authorized, with backend limited to SysMsgListVo.

## Changes landed
- Backend: added a publishUnit field to common-framework SysMsgListVo (Lombok @Data already present).
- Frontend announcement/index.vue:156: replaced the "发布单位" fallback with "-".
- Frontend home/index.vue: removed the dead getBacklogStatistics call (original lines 329-339) and its unused import; kept applyBacklogStatistics defined.
- No count-initialization edit was needed: resetBacklogStatistics already sets "--" (line 311) and pendingItems initializes to "--" (lines 160/167).

## Verification and status
- Frontend build passed before and after edits; grep confirmed no remaining backlog request.
- Backend compile showed 48 pre-existing "cannot find symbol" errors from stale offline API jars; a stash comparison confirmed SysMsgListVo/publishUnit is not implicated.
- bootstrap.yml is a pre-existing dirty file and was excluded from commits.
- Frontend visual verification was blocked by captcha uuid/image mismatch plus server 500/400 responses, so no token, screenshot, or user confirmation was obtained; commit, push, and ZenTao 7106 write-back remain pending, with work handed off at hop 3 of the 禅道7106小区公告返回404 chain on 2026-11-30 (branch develop/v2.6.2-suzhufang).

<!-- MEMORY_FIELDS
{
  "category": "su_housing_g_fix",
  "name": "announcement_backlog_fix",
  "source_extraction_id": "673289eada504630aef7fa4128235304",
  "version": 1,
  "memory_type": "entities"
}
-->