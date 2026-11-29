---
audit_status: valid
last_checked: 2026-11-29T06:34:17+08:00
verdict_note: 实机核对77,794个真实源码文件：核心符号[checkTypeTitles,audit_status,fromCharCode,complexName,PowerShell]命中13/22(59%)，涉及文件存在；MISS为会话ID/治理字段/工具名等非代码项。描述与代码现状一致。
---
# 禅道2953工作台交接链
该文档记录禅道2953/story1548工作台与防台防汛C端H5交接链的文档排程、验证结果、渲染阻塞及收尾事项。

## 文档与排程
- audit_status=valid；last_checked=2026-11-27T17:53:41+08:00；verdict_note确认D:\plan\物业手持B端下确有hop16交接文档，与记忆一致。
- chain_id=禅道2953工作台新增入口及跳转；无maxHops、不标记最终跳，只有第4节清空才算完成；目标为四项要求落地、agent-browser真机截图供用户确认、两仓提交推送、禅道2953附图回写。
- 文档路径模板：D:\plan\物业手持B端\HANDOFF-CHAIN-禅道2953工作台新增入口及跳转-hop<N>-<时间戳>.md；hop1（20261126-160042）排程schedule-2c7e02eb… 16:01:28 new_once、hop2（20261126-161130）session-8a4bf12c… 16:12:12、hop4 16:19:09、hop7 16:44:08、hop13 17:06:46。
- hop15→hop16于2026-11-26 17:43:03 +08（schedule 350cdd19…）；hop16→hop17在1.00M成本阈值触发，hop16文档（hop16-20261126-1818.md，9节、第4节列剩余工作）；hop17为schedule-a5d59b47…，投递2026-11-26 18:20:30 +08，new_once，session-8624b93f…，四项prompt为文档路径、读第9节、链元信息、一行目标。

## 成本与交接
- 成本交接：1.01M越过1.00M阈值，158k>150k，hop7 157k，hop13 152k；hop7读链文档§5 hop=6并排程hop7、触顶转hop8、继续§4；chain_id不变、无maxHops、无"最后跳"标签。
- 勿重跑：两仓build、凭证upsert、网关conf修复、重新登录token、10入口参数验证、gateway/H5_BASE常量改动、验证码识别；登录排查中网关conf已修复/重载并排除失败根因，刷新后XHR __netlog补丁失效，重开页面后三个输入框缺DOM id（hop6标记丢失），按账号/密码/验证码稳定顺序重标。
- 提交在1.00M成本阈值停止（强制P0交接），当时未完成代码提交、推送和禅道回写；环境已回滚：hosts条目移除、配置恢复、驻留任务结束，无全局污染。
- 仓库：预期分支main-suzhufang（B）、dev（H5），ahead=0/behind=0；脏文件为3个B端意图文件加新webview、2个H5意图文件，以及需排除的0字节shell重定向垃圾产物和生成的bun.lock。
- hop17工作：修复webview/index.vue:17 wrap-regex，两仓提交推送（4+2文件），禅道2953附图回写，清理临时产物与任务。

## 验证结果
- req2起始页携带complexId/complexName于2026-11-26 PASSED（嘉樾时代花园，complexId=667585159348728在URL）；2026-11-26用本地loopback托管构建dist完成req2/3/4真机验证。
- req3"更多"筛选隐藏行政区划PASSED（from=handheld时行政区划idx=-1隐藏，控件idx=96可见）。
- req4 checkType 2/3/4隐藏发起检查PASSED（checkType=1物业自查idx=60可见；2/3/4 idx=-1隐藏）；锚点src/pages/project-check/records/index.vue与src/pages/project-check/start/index.vue；checkTypeTitles['1']=物业自查，checkType 2=街镇检查。
- 四项需求均为onLoad客户端URL参数守卫（from=handheld、checkType、complexId/complexName）；四张截图在`$env:TEMP\zentao-2953\`（时间戳20261126-180604）完成自检、呈现与行内嵌，只有API数据调用404。

## 渲染阻塞与工具注意
- 根因是Edge `.test`请求返回net::ERR_BLOCKED_BY_CLIENT，不是hop14假设的shell `&`截断；证据：curl HTTP 200；裸IP 192.168.1.31在Edge可渲染（openresty 404）；系统DNS把.test解析到192.168.1.31。
- 失败的绕过：heredoc eval导航、hosts+flushdns、--host-resolver-rules、Host头注入、session z2953-h5b、禁用HTTPS-First、干净profile（--cdp/--profile），均为chrome-error；成功绕过：python -m http.server 8188本地loopback静态托管已构建生产dist，SPA渲染且同一bundle满足req2/3/4 DOM守卫。
- 工具注意：MSYS timeout返回126故未用；挂起命令移到后台并返回输出，绝不kill挂起任务以免破坏browser CLI bridge；CLI支持network requests/network console；验证码为JPEG（2892B），表达式先为8-2=?后为3+5=?；Windows临时路径避开MSYS /tmp与Windows python不互通；agent-browser --args必须是逗号分隔字符串非数组；PowerShell Set-Content -Encoding UTF8 BOM会破坏配置JSON；batch tokenizer去单引号（用String.fromCharCode）；CLI打印后仍驻留；uni-app H5忽略纯hash query变化（用例间用about:blank重置）。

<!-- MEMORY_FIELDS
{
  "category": "tech_doc",
  "name": "zt2953_workbench_handoff",
  "source_extraction_id": "1488969d530946c3a4783447c67042ef",
  "version": 7,
  "memory_type": "entities"
}
-->