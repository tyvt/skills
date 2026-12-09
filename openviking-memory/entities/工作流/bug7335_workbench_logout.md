# 禅道 bug 7335 退出后仍可操作
禅道 bug 7335「【苏住房】工作台：退出后，仍能操作」的多跳交接链；hop1 已完成复现与代码定位，修复与验证仍待办。

## 目标与硬约束
- 目标：分析修复 bug7335（http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7335；codeerror，active，assignedTo=tiany，project=141，module=1416）；验收为退出登录返回工作台后点任何功能项不得可操作，须经前端验证门（实机截图+用户确认）才提交推送+回写禅道附图。
- chain_id=禅道bug7335退出后仍可操作；hop=1；maxHops=10；完成判定=代码修复+build通过+截图入会话且用户确认+提交推送+禅道回写附图+产物清零。
- P0：验证门顺序为截图展示→用户确认→提交推送/回写→最后删图，未确认禁止提交/回写；禅道任务确认通过即默认提交推送+回写，禁止二次问；计划须先 plan_review 通过并人工确认才可 edit/write（dsh-plan-gate）。

## 已完成与复现
- 新禅道 MCP dbx：zt_bug id=7335；zt_action 仅 opened+assigned 两条；steps=「退出后，点返回页面，点工作台，点任何功能项，比如报修工单，仍能操作，应该退出了，不能操作了。」
- 附件 zt_file id=26128 已下载 D:\禅道附件\bug\7335\file26128_image.png，为苏住房物业 H5 工作台页（昆山绿城玫瑰园）。
- 部署面板 query_env.py "物业手持B端" test → port=8182、frontend_url=http://localhost:8182、login_user=601117997，密码经 privacy_resolve 取得不回写明文。
- agent-browser（session bug7335-6dc9db39ac91）复现：退出后切 workbench hash 工作台仍渲染全部功能项；点报修工单被 401 跳登录，客户端无鉴权守卫属实。

## 代码锚点与待办
- 待改 src/pages/workbench/index.vue:218 openH5、:276 handleMenu 加登录态守卫，token 空走 redirectAfterLogout() 并 return（需 import，当前未 import）；不改 7120「退出停留我的页」行为。
- 参考：profile/index.vue:265-285、store/user.js:228-237、api/index.js:114-123、utils/ticketAuth.js:149-177；底部 5 tab 是 pages.json 原生 tabBar，非 CustomTabbar.vue（勿改）。
- 待办：①写4段式计划+五类复现字段→plan_review→人工确认回填；②起基线 build（.task-state/build-baseline.state.json，未执行）；③实施守卫；④验证 lint/build+实机截图+用户确认；⑤提交推送+禅道回写附图+清理产物；⑥gateway 复核（未确认有误勿擅改）。

## 验证状态与已知坑
- 复现部分完成、build 未执行、代码改动=0、前端门未进入；工作区 D:\repository\物业手持B端，分支 main-suzhufang，HEAD 74ff894abb5b，dirty=7（既存垃圾勿删勿提交），沙箱 danger-full-access。
- 勿用 test 域名复现（跳 SSL VPN 不可达）用 localhost:8182；验证码走 eval 取 document.images[2].src base64 + read_image（solve-captcha.mjs 网关 429）；uni-app 输入框用 type 不用 fill；勿整篇重读 workbench/index.vue（477行）按行号局部读。
- query_env.py project 用中文「物业手持B端」；redirectAfterLogout() 会消费 portal-return-url 并整页跳转，评估改用轻量守卫（仅 uni.reLaunch 登录页）；DBX 截断200字符，完整 steps 用 UNION ALL + SUBSTRING；勿重复全仓 grep；后台 job bash-7c98c72dcf62452b 勿 job_kill。

<!-- MEMORY_FIELDS
{
  "category": "工作流",
  "name": "bug7335_workbench_logout",
  "source_extraction_id": "f77f3d9326844d8d8c3bbfa53d99ab0d",
  "version": 1,
  "memory_type": "entities"
}
-->