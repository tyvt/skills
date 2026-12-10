# Story1546 Lease H5 Environment（记录）
Local integration environment and verification record for the story1546 lease H5 project, separate from the general Sufang V3 integration environment.

## Repository And Runtime
- Frontend repository is `D:/repository/苏州市区租赁一件事H5`; package name is `suzhou-lease-one-thing-h5`, version `1.0.0`, private, described as "苏州市区租赁一件事 C端 H5 (Story1546 苏服办个人住房租赁备案)".
- Scripts are `dev:h5` = `uni -p h5`, `build:h5` = `uni build -p h5`, and `build` = `uni build -p h5`; engines require Node `>=22.12.0`.
- `src/api/request.js` reads `VITE_BASE_API`; on 2026-12-09 `.env` was created and a background `build:h5` was started to embed the API base.
- Observed dependencies include `@dcloudio/uni-app`, `@dcloudio/uni-components`, and `@dcloudio/uni-h5` at `3.0.0-5030920261208002`, `@dcloudio/uni-ui` `1.5.12`, `pinia` `2.0.36`, and `vue` `3.4.21`.
- Dev dependencies include `@dcloudio/vite-plugin-uni` `3.0.0-5030920261208001`, `@dcloudio/uni-cli-shared` and `@dcloudio/uni-stacktracey` `3.0.0-5030920261208002`, `@dcloudio/types` `3.4.31`, `sass` `1.109.0`, and `vite` `5.2.8`; `@dcloudio/uni-push` is overridden to `3.0.0-5030920261208001`.

## Bootstrap And UI Verification
- `vite.config.js` registers `@dcloudio/vite-plugin-uni` through `plugins: [uni()]`; `src/main.js` creates a Vue SSR app, installs Pinia, and returns it.
- `src/App.vue` logs "苏州市区租赁一件事 H5 启动" on launch and uses a transparent `.app-root` slot so each page controls its own `max-w-[390px] mx-auto` layout and background.
- On 2026-12-09, UI verification used `http://127.0.0.1:8202/?cb=1653#/pages/leaseContract/index` with an agent-browser viewport of 390x844; without `VITE_BASE_API` injection, the homepage showed a request-failure toast.
- Visible Vue literals plus the request-failure toast were judged a data-binding gap rather than a layout defect; the login/405 route conclusion was not recorded at the time, and story1546 independent screenshots were generated later that day.

## Related Work
- Scroll-lock details are stored in `scroll_lock_fix`; placeholder-visibility work in `placeholder_css_task`; commit/workspace cleanup in `build_commit_state`.
- Page behavior is stored in `lease_contract_index` and `add_person_info`; global visual tokens in `lease_design_tokens` and UI copy in `lease_ui_content`; workflow gates in `change_plan_gate`.
- Tailwind/PostCSS setup and Material Icons replacement are stored in `tailwind_setup`.

<!-- MEMORY_FIELDS
{
  "category": "租赁H5环境",
  "name": "story1546_lease_h5",
  "source_extraction_id": "6aac1e20576a46b08c955bada4434e6d",
  "source_extraction_ids": [
    "c7a702b5fadd4ae2a1e68b36f63588da",
    "fe24d887fe5342169556eb7cb71eb47a"
  ],
  "version": 5,
  "memory_type": "entities"
}
-->