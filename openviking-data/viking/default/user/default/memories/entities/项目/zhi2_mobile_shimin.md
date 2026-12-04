# zhi2-mobile-shimin-h5-c-unlimited
无锡市民/苏服办 C 端父仓库，包含 zhi2-mobile-admin-h5-c-unlimited 子模块，当前工作分支 main-sfb。

## 打 Tag 约定
- 父仓与子模块使用同名附注标签（annotated tag），标签名采用 `YYYYMMDDHHmm` 格式。
- 注释用中文，并注明子模块短哈希。
- 前一 tag `202611041456` 同为附注 tag、父仓+子模块同名成对推送，形态一致。

## 仓库结构与近期 Tag
- tag `202611131548`（2026-11-13）：父仓 `main-sfb` gitlink 提交 `a672d2e`（远程 `05842ff`），子模块 `zhi2-mobile-admin-h5-c-unlimited`（分支 `dev_wuxi-sfb`）提交 `9f04cb5`（远程 `30887b1`），均已推送且 `git ls-remote` 复核 `^{commit}` 指向一致；父仓 tag 注释「苏服办跳转增加链路日志（密文脱敏）+ 缺失手机号提示改为绑定指引（子模块 9f04cb5）」。
- tag `202611301544`（2026-11-30）：父仓提交 `c58fd72` 把 gitlink 提升至 `606626e`（回退业主决策 H5 跳转为整页跳转），附注注释「回退业主决策H5跳转为整页跳转，修复容器传参异常（子模块 606626e）」，tag 对象 SHA `0cf46c74` 两端一致；旧 tag `202611301400`、`202611301419` 保留未删。
- tag `202612011800`（2026-12-01）：父仓 `main-sfb` 提交 `7f60d6b`（`chore(submodule): … @7a9f178`，仅更新 gitlink 指向子模块 `7a9f178`）并推送；父仓附注 tag 已推送 `origin`（按用户「父模块打tag」要求仅打父仓 tag）。
- tag `202612021339`（2026-12-02）：父仓 `main-sfb` 提交 `4596cbf`（`chore(submodule): 表决桥接webView与灵犀持久化 @e30cc4d`）并推送，gitlink 指向子模块提交 `e30cc4d`；父仓 tag 已推送 `origin`，远程核对 `origin/main-sfb`=`4596cbf`、`origin/dev_wuxi-sfb`=`e30cc4d`；未执行 `npm run build`，部署时需使用含 `e30cc4d` 的包后再测业主决策外跳。
- tag `202612021437`（2026-12-02）：父仓 `main-sfb` 提交 `f472f2a`（gitlink @`5708a9f`）并推送，子模块 `dev_wuxi-sfb` 提交 `5708a9f`（头像连点 10 次模拟业主决策跳转）已推送；父子仓同名 tag `202612021437` 已推远端；复测首页小区头像 2 秒内连点 10 次 → 调试 JSON + 表决页；未跑 build。
- tag `202612021453`（2026-12-02）：用户反馈连点无反应后的修复，子模块提交 `baab784`、父子仓同名 tag 已推远端（详见子模块实体）。
- tag `202612021505`（2026-12-02）：头像连点调试/Eruda 实现回退与业主决策 mock 调整，子模块 `52121ca`、tag 已推送（详见下方「调试触发实现调整」）。
- tag `202612021517`（2026-12-02）：修复「返回首页后进其他功能再返回先回表决页」，表决页退出改 `reLaunch` 清栈并清残留状态；子模块 `8b15d89`、父仓 `35936f4`、tag 已推送（详见「业主决策免扫脸与表决页栈污染修复」实体）。

## 相关缺陷
- 业主决策确认后打开失败/无反应的排查与修复详见 bug/sfb_vote_open 实体；2026-12-01 复查确认回退到 `location.replace` 重新引入该 bug，应恢复 `navigation.show`。
- 2026-12-02 用户反馈：点击业主决策仍直接提示人脸成功、未出现人脸识别过程；退回首页后进入其他功能菜单再点击返回会先回到决策页面，疑似仍停留在当前 H5 web-view 或桥接页/人脸持久标志残留；已定位并两轮修复（tag `202612021417`、`202612021517`），详见「业主决策免扫脸与表决页栈污染修复」实体。
- 2026-12-02 用户反馈测试环境 `https://wygl.wxwgzx.com:8989/szh5/sfb/` 首页小区头像连点 10 次无反应；排查曾怀疑头像在 picker 内被遮挡、「我的」页头像未绑定，根因是 H5 `image` 的 `@click` 易失效且若线上仍是 437 之前包则功能不存在；修复见子模块实体（tag `202612021453`、子 `baab784`），需重新 build/deploy 后再测。

## 调试触发实现调整（2026-12-02，tag `202612021505` / 子模块 `52121ca`）
- 原实现由 `5241232` + `c8c0688` 引入：「我的」页（`externalWebview`）头像 `avatar-gesture-layer` + `registerAvatarTap` → Eruda，约 1.2s 窗口内满 10 次连点。
- 核实生产包为 `aa06655`，与本次推送的业主决策提交无关，`5708a9f`/`baab784`/`52121ca` 均未上线，测试须重新 build/deploy。
- 最终方案：恢复 `tapCounter.js`/`debugToggle.js` + `externalWebview` 手势层，去掉误加在首页小区头像的绑定；业主决策 mock 从 `usePortal` 挪到 `debugToggle`、仅在连点 10 次成功开 Eruda 后触发，撤销此前误加的 3s 窗口 + 「调试 n/10」toast + 直接表决模拟。
- 测试路径：等 `52121ca` 部署到 `wygl…/szh5/sfb`（版本号不再是 `aa06655`）→「我的」→ 约 1.2s 内连点左上角圆形头像 10 次 → 出现「调试工具已开启」+ Eruda，随后再模拟表决跳转。

<!-- MEMORY_FIELDS
{
  "category": "项目",
  "name": "zhi2_mobile_shimin",
  "source_extraction_id": "f22e8e2107d647e090f6f8ec698eec52",
  "version": 13,
  "memory_type": "entities"
}
-->