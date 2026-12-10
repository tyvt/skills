# 8150 Flood-Control Consumer H5（记录）
A uni-app consumer-facing mobile query H5 application for flood control (防汛 C 端), identified as repository 8150.

## Description
- A uni-app based consumer-facing (C 端) flood-control H5 mobile query application, referred to as repo 8150.
- The responsible peer handles task allocation and build work for this H5 project.

## Page Structure
- `portal/detail/index.vue` is the rich-text article detail page used for 学习园地 (Learning Garden), 公告 (Announcements), 消息 (Messages), and 任务 (Tasks); the target article renders here.
- `src/pages/detail/index.vue` is the work-order (工单) detail page, not the article detail page.

## Visit Tracking
- As of 2026-12-02, the whole 8150 repo contained no visitLog or visit-tracking (埋点) code.
- A pending code-change task is to add visit tracking (a `recordVisit` call) to the article detail page.
- Visit tracking is to be ported from the 8185 reference implementation.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "category": "software_project",
  "name": "8150_flood_h5",
  "source_extraction_id": "0d2096f00a674470b92eeecd4fa46eef",
  "version": 1,
  "memory_type": "entities"
}
-->