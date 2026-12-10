# Suzhou Lease H5（记录）
苏州市区租赁一件事H5 is a rental-service uni-app H5 project for Suzhou lease contract filing, registered in deploy-env with a local deployment used for property-verification development and served on nginx port 8202 with hash routing.

## Deployment
- Deploy registry: key `suzhou-lease-h5`, env `local`, port and port_base 8202, status enabled, frontend `http://localhost:8202/`, backend gateway `http://127.0.0.1:8080`, dist_root `D:/repository/苏州市区租赁一件事H5/dist/build/h5`; local env has no `login_user` or `secret_ref`, and `password_resolved` is false.
- On 2026-12-10, `query_env.py suzhou-lease local` returned not found, so the correct project key is `suzhou-lease-h5`.
- The auto-generated nginx fragment is `D:/nginx/conf/env-sites/苏州市区租赁一件事H5-local.conf`, named by display_name rather than project key; it serves the dist root, listens on 8202, proxies API paths to the gateway, and denies hidden files.
- `X-Forwarded-For` is cleared because the gateway WAF rejects `XFF=127.0.0.1` with 502; the gateway then uses the direct IP. `/api/v2.0/` and `/api/v3.0/` use identity rewrites that keep the prefix, while stripping it makes the remote gateway return 405; `/zhi2/`, `/zhi2-dev/`, and `/zhi2-test/` proxy to the gateway, and SPA fallback uses `try_files $uri $uri/ /index.html`.
- Baseline and post-change `build:h5` on 2026-12-09 both exited 0 with `DONE  Build complete`; warnings covered missing Appid/uni statistics, a uni-app update notice, Sass legacy JS API deprecation, and a uniCloud hosting promotion. The dist was rebuilt on 2026-12-09 15:48 with G1 injection (5 matches in `index.html`), page title 苏州市区租赁一件事; nginx was down on 2026-12-09 (`curl 8202 HTTP=000`), restarted with two processes to HTTP=200, and `nginx -t` passed with prefix `D:/nginx` and config `D:/nginx/conf/nginx.conf`.

## Routes And Verification
- The app has 12 pages under `pages/leaseContract/` with uni-app H5 hash routing: index (租赁备案首页), selectIdentity (选择申请身份), propertyVerify (产权核验), stepHouseInfo (房源信息), stepLeaser (租赁信息), stepTenantry (双方信息), stepAnnex (附件提交), detailLeaser (备案详情-出租方), detailTenantry (备案详情-承租方), certificate (备案证明), addPersonInfo (新增承租方), and repeatRecord (重复备案提示).
- The H5 page was verified at `http://127.0.0.1:8202/#/pages/leaseContract/propertyVerify` with agent-browser at 390px width; uni-app H5 renders placeholder text in `.uni-input-placeholder` nodes, so styling `::placeholder` on the input alone is insufficient; style `.uni-input-placeholder` with `color #5B606E` and `opacity 1`.
- Commands, builds, and full-directory searches must use orchestrate `{op:"full"}`; complex pwsh pipes in orchestrate execution often fail, and `op:"tool"` does not execute commands.
- agent-browser eval containing `||` or `$vm` often raises `SyntaxError`, and picker text search often reports not visible; switch certificate type manually or by setting `form.certType` in the DOM.

## UI Changes
- Lease contract page headers use Tailwind utility classes with custom tokens (`bg-light-surface/95`, `border-light-outline-variant/30`, `px-page-margin`); on 2026-12-09, custom sticky navbar `<header class="sticky top-0 z-20 ...">` blocks were removed from 10 leaseContract pages, content-area `<header>` blocks were left intact, and a grep of 12 files found 0 remaining `sticky top-0 z-20` navbar matches.
- On 2026-12-10, `@touchmove.stop.prevent` was initially added to modal masks in six leaseContract page files to prevent background scrolling; the touchmove-only fix was insufficient because desktop wheel/trackpad scrolling was not blocked and, with a modal open, the wheel moved background scrollY from 100 to 353.
- On 2026-12-10, `@wheel.stop.prevent` was added to six overlays (touchmove=6, wheel=6), and recompilation passed with exit 0; changed files were `src/pages/leaseContract/index.vue`, `propertyVerify.vue`, `stepAnnex.vue`, `stepHouseInfo.vue`, `stepLeaser.vue`, and `stepTenantry.vue`, with one line changed per file and 6 insertions plus 6 deletions total.
- Role modal uses id `role-select-modal`; draft confirmation modals use id `draft-confirm-modal` with `role="dialog"` and `aria-modal="true"`; masks use `fixed inset-0 z-50`.
- The change followed a plan that passed review with verdict pass, score 85, and no P0 issues, then was human-confirmed through `plan_confirm` with "Confirm Implementation" on 2026-12-10.

<!-- MEMORY_FIELDS
{
  "category": "software_project",
  "name": "suzhou_lease_h5",
  "source_extraction_id": "61a47ba07888422db221139b4155cf56",
  "version": 8,
  "source_extraction_ids": [
    "2cc548be2f76473a9f5676e6d152b9dd",
    "adbaf3165f5443798a902f8e15d2ceb7",
    "bd00b68faf754600acbed1b09bf7d831"
  ],
  "memory_type": "entities"
}
-->