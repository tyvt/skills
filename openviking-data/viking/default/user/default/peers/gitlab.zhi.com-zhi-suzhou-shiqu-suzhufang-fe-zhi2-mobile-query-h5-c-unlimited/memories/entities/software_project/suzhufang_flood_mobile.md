# Suzhou Housing Flood-Control C-End Mobile（记录）
The Suzhou Housing Flood-Control C-End Mobile project is a uni-app Vue3 H5 mobile query app for Suzhou housing flood prevention (苏住房防汛C端), including property-management monthly reports and the shuzhi dashboard.

## Identity and Tooling
- Package `suzhufang-flood-mobile@0.1.0`; repo `zhi/suzhou/shiqu/suzhufang/fe/zhi2-mobile-query-h5-c-unlimited`; local directory `D:\repository\苏住房防汛C端`.
- Tooling: uni-app (`uni build`), Vitest, Node v22.23.4, NPM 10.9.9, bun@1.4.4, Node engine >=22.12.0, and frozen `bun.lock`.
- Missing `vue-tsc`/`uni` entries require dependency installation before typecheck/build.
- Package scripts: `build`=`uni build --outDir ./dist`, `build:h5`=`uni build --outDir ./dist`, and `build:mp-weixin`=`uni build -p mp-weixin --outDir ./dist-mp-weixin`.

## CI and Tests
- Default branch was dev (commit 828c2619 as detached HEAD), using the dev profile via `/home/gitlab-runner/scripts/nodejs-build.sh` and gitlab-runner 16.9.0 (`zhi-runner-pre`).
- Tests included `tests/request.test.ts`, `tests/photos.test.ts`, `tests/counter.test.ts`, and `tests/flood.test.ts` (20 cases).
- H5 used a custom tabBar with 首页/工作台/住房服务/我的.

## Work Ownership
- The Lead assigned tasks and build coordination; the data-builder edited the data page in the same worktree/shared dist and had to be notified before builds.
- An earlier split assigned tab-aligner to workbench/build and the agent to the shuzhi dashboard; the AI assistant implemented `src/pages/mine/index.vue`.

## Separate Cards
- Deployment, auth/API, monthly report, UI style, build/handoff, and verification-run details are recorded in separate project entity cards.

<!-- MEMORY_FIELDS
{
  "category": "software_project",
  "name": "suzhufang_flood_mobile",
  "source_extraction_id": "0986387b88864528bc28e564b91679e1",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "version": 7,
  "memory_type": "entities"
}
-->