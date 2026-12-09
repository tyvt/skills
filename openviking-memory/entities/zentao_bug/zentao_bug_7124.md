# 禅道缺陷7124 发送验证码后图形验证码被清空
物业手持端禅道缺陷 7124 于 2026-12-01 完成根因定位、修复、构建、本地 mock 实机验证与用户确认，代码已提交推送，禅道带图回写 resolved/fixed，链路终止。

## 问题与根因
- 禅道链接 http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7124；项目【B/G端】物业手持端，仓库为独立门户H5（非子模块），登录页 src/pages/login-design/index.vue。
- 缺陷：登录页输入图形验证码后点「获取验证码」，图形验证码被清空；截图为「苏州市服务监管平台」登录页（手机/身份证后四位/图形验证码/短信验证码），红箭头指向被清空，且显示发送成功倒计时 32s。
- 根因：sendSmsCode() 的 finally（第 73–77 行）无条件调用 refreshCaptcha()，后者第 34 行 captchaCode.value = '' 清空用户输入；历史 finally 在失败时刷新、submit 后来也加了刷新，但无条件清空输入是本次核心。

## 修复与验证
- 修复：refreshCaptcha() 从 finally 移入 catch（仅失败时刷新），成功路径保留输入，finally 仅复位 smsSending；读回确认成功不清空、失败仍刷新。
- 复现出口：外网 dev 跳 SSL VPN、部署面板门户H5 无对应站点（8091 指向另一仓库「门户」），记为「站点不可达」按规则走原流程。
- 构建 npm run build:h5 exit 0；本仓无 eslint 依赖，跳过 lint。
- 本地临时 Node 服务器 serve dist 并 mock /api/v3.0/portal/appLogin/captcha 与 /sms（API base 同源 /api），agent-browser 填表点击验证；e2e 断言 capBefore="1535" → capAfter="1535"、btnText="59s"，证明成功路径验证码保留。
- 验证截图 C:/Users/Administrator/AppData/Local/Temp/bug7124-verify-20261201-095926.png（1256×682，自检非空）入会话并经用户 2026-12-01 确认通过。

## 提交与禅道回写
- 计划经 plan_review 通过（建议与方案一致：refreshCaptcha 移至失败分支、finally 只复位 loading），sessionId=5bd977b8-195b-4303-8871-afaafdd5593c，approved_sha256 已回填；用户确认实施。
- 提交 2b10f70 推送 origin/main（提交前 main 分支 dirty=6，仅改目标文件，ahead/behind 0/0）。
- 禅道回写：zentao_upload.py 上传截图得 fileID=25132，zentao-resolve.mjs 生成事务序列；DBX 事务 UPDATE zt_bug + INSERT zt_action + 挂附件，提交后二次复核通过。
- 状态由 active 置为 status=resolved / resolution=fixed / resolvedBy=tiany / assignedTo=lichandan；参照 bug 7121 回写格式（resolvedBuild=trunk）；zt_action resolved 1 条、验证图 fileID=25132 已挂载。
- 收尾：停后台 mock/e2e job、清理 $TEMP 临时脚本/json/html/截图，链路终止无待办。

<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7124",
  "source_extraction_id": "f01ff103deca4bfa85a2712a5f452029",
  "version": 1,
  "memory_type": "entities"
}
-->