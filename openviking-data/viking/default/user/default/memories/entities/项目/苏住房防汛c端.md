# 苏住房防汛C端移动查询H5
uni-app H5/微信小程序移动查询项目，仓库 package.json 定义了 bun 与 Node 版本、构建与测试脚本。

## 基本信息
- `package.json` 的 name 为 `suzhufang-flood-mobile`，version 为 `0.1.0`，private 为 true，`type` 为 `module`。
- workspaces 为 `tools/testing`；packageManager 为 `bun@1.4.4`；engines.node 要求 `>=22.12.0`。

## 脚本
- `install-dependencies` 使用 `node scripts/install-deps.mjs`；`dev:h5` 使用 `uni --host 127.0.0.1`；`dev:mp-weixin` 使用 `uni -p mp-weixin`。
- `build` 与 `build:h5` 输出到 `./dist`；`build:mp-weixin` 输出到 `./dist-mp-weixin`。
- `test` 先运行 `npm --prefix tools/testing run test`，再执行 `uni build -m test --outDir ./dist`；`test:watch` 为 `bun run --cwd tools/testing watch`。
- `typecheck` 为 `vue-tsc --noEmit && vue-tsc --noEmit -p tsconfig.tests.json`；`test:e2e` 为 `playwright test`。
- `test:e2e:ref8443` 使用 `playwright.ref8443.config.ts`，`:pixel` 追加 `-g 像素一致`，`:gate` 追加 `-g "结构还原|布局一致|像素一致"`；`test:e2e:shuzhi` 使用 `playwright.shuzhi.config.ts`。

## 依赖
- 已见 `@dcloudio/uni-app`、`@dcloudio/uni-components`、`@dcloudio/uni-h5`、`@dcloudio/uni-mp-weixin` 版本均为 `3.0.0-5030320261023001`，`@dcloudio/uni-ui` 为 `1.5.12`。
- 其它依赖包括 `charenc 0.0.2`、`crypt 0.0.2`、`crypto-js 4.2.0`、`dayjs 1.11.9`、`echarts 5.4.1`、`is-buffer 2.0.5`、`jsencrypt 3.3.2`、`lodash.debounce 4.0.8`。

<!-- MEMORY_FIELDS
{
  "category": "项目",
  "name": "苏住房防汛C端",
  "source_extraction_id": "90dab15087d2489ababfb0a53b711dad",
  "version": 1,
  "memory_type": "entities"
}
-->