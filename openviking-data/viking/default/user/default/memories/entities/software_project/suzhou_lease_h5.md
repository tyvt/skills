# Suzhou Lease H5
苏州市区租赁一件事H5 is a rental-service uni-app H5 project for Suzhou lease contract filing, registered in deploy-env with a local deployment used for property-verification development and served on nginx port 8202 with hash routing.

## Deployment
- Deploy registry: key `suzhou-lease-h5`, env `local`, port/port_base 8202, enabled, frontend `http://localhost:8202/`, backend gateway `http://127.0.0.1:8080`, dist_root `D:/repository/苏州市区租赁一件事H5/dist/build/h5`; local env has no `login_user`/`secret_ref` and `password_resolved` is false.
- On 2026-12-10, `query_env.py suzhou-lease local` returned not found, so the correct key is `suzhou-lease-h5`.
- Auto-generated nginx fragment `D:/nginx/conf/env-sites/苏州市区租赁一件事H5-local.conf` is named by display_name, not project key; it serves dist_root, listens on 8202, proxies API paths to gateway, and denies hidden files.
- `X-Forwarded-For` is cleared because the gateway WAF rejects `XFF=127.0.0.1` with 502, so the gateway uses the direct IP; `/api/v2.0/` and `/api/v3.0/` use identity rewrites keeping the prefix, while stripping it causes remote gateway 405; `/zhi2/`, `/zhi2-dev/`, `/zhi2-test/` proxy to gateway; SPA fallback uses `try_files $uri $uri/ /index.html`.
- Baseline and post-change `build:h5` on 2026-12-09 both exited 0 with `DONE  Build complete`; warnings covered missing Appid/uni statistics, uni-app update notice, Sass legacy JS API deprecation, uniCloud promotion. Dist rebuilt 2026-12-09 15:48 with G1 injection (5 matches in `index.html`), title 苏州市区租赁一件事; nginx was down on 2026-12-09 (`curl 8202 HTTP=000`), restarted with two processes to HTTP=200; `nginx -t` passed with prefix `D:/nginx` and config `D:/nginx/conf/nginx.conf`.

## Routes And Verification
- 12 pages under `pages/leaseContract/` with uni-app H5 hash routing: index (租赁备案首页), selectIdentity (选择申请身份), propertyVerify (产权核验), stepHouseInfo (房源信息), stepLeaser (租赁信息), stepTenantry (双方信息), stepAnnex (附件提交), detailLeaser (备案详情-出租方), detailTenantry (备案详情-承租方), certificate (备案证明), addPersonInfo (新增承租方), repeatRecord (重复备案提示).
- Verified at `http://127.0.0.1:8202/#/pages/leaseContract/propertyVerify` with agent-browser at 390px; uni-app H5 renders placeholder text in `.uni-input-placeholder` nodes, so styling `::placeholder` alone is insufficient; style `.uni-input-placeholder` with `color #5B606E` and `opacity 1`.
- Commands, builds, and full-directory searches must use orchestrate `{op:"full"}`; complex pwsh pipes in orchestrate execution often fail, and `op:"tool"` does not execute commands.
- agent-browser eval containing `||` or `$vm` often raises `SyntaxError`, and picker text search often reports not visible; switch certificate type manually or set `form.certType` in the DOM.

## UI Changes
- Lease contract headers use Tailwind utility classes with custom tokens (`bg-light-surface/95`, `border-light-outline-variant/30`, `px-page-margin`); on 2026-12-09, custom sticky navbar `<header class="sticky top-0 z-20 ...">` blocks were removed from 10 leaseContract pages, content-area `<header>` blocks were left intact, and grep of 12 files found 0 remaining `sticky top-0 z-20` navbar matches.
- On 2026-12-10, `@touchmove.stop.prevent` was initially added to modal masks in six leaseContract files to prevent background scrolling; touchmove-only was insufficient because desktop wheel/trackpad scrolling was not blocked, and with a modal open the wheel moved background scrollY from 100 to 353.
- On 2026-12-10, `@wheel.stop.prevent` was added to six overlays (touchmove=6, wheel=6), recompilation exited 0; changed files: `src/pages/leaseContract/index.vue`, `propertyVerify.vue`, `stepAnnex.vue`, `stepHouseInfo.vue`, `stepLeaser.vue`, `stepTenantry.vue`; one line per file, 6 insertions and 6 deletions.
- Role modal id is `role-select-modal`; draft confirmation modals use id `draft-confirm-modal` with `role="dialog"` and `aria-modal="true"`; masks use `fixed inset-0 z-50`.
- The change followed a plan that passed review with verdict pass, score 85, no P0 issues, then was human-confirmed through `plan_confirm` with "Confirm Implementation" on 2026-12-10.

<!-- MEMORY_FIELDS
{
  "category": "software_project",
  "name": "suzhou_lease_h5",
  "source_extraction_id": "1b2930961430444bb1cdb7a6eb3f65be",
  "version": 9,
  "source_extraction_ids": [
    "2cc548be2f76473a9f5676e6d152b9dd",
    "adbaf3165f5443798a902f8e15d2ceb7",
    "bd00b68faf754600acbed1b09bf7d831"
  ],
  "memory_type": "entities"
}
-->