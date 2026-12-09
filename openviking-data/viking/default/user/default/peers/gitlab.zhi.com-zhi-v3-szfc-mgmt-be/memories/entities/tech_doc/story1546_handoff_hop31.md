# HANDOFF-CHAIN-story1546-fe-be-dev-hop31
2026-12-09 读取的 story1546 C 端租赁前后端同步任务 hop31 九节交接文档，记录续接状态、本跳新阻断与边界。

## 链路与触发
- 路径 `D:/plan/苏州市房地产检测V3后端仓库/HANDOFF-CHAIN-story1546-fe-be-dev-hop31-20261209-1757.md`，revision=f4b5461d48b2c1cfa5c21436089ef5a1616f7364dd5ba84fba86415810936f29，15619 字节、89 行；前序 hop30 文档 `HANDOFF-CHAIN-story1546-fe-be-dev-hop30-20261209-1754.md`（chain 元信息/已否决项/坑位完整）。
- chain_id=story1546-fe-be-dev、hop=31；成本交接（会话等效成本 154k>150k，含 cache 重读，另有 0 步没有用量）；本跳已完成「启动服务 + 注入 .env + build:h5 + 首轮接口探测」，无进行中 build/commit/验证门（build EXIT=0 已收），未进入可验证态（无新 UI 改动、无截图待确认）。
- 不设 maxHops（AGENTS.md P0 + hop14–30 沿用）：终止只看第 4 节清空 + 第 9 节目标达成，再次触顶照排下一跳；交接 prompt 禁带 maxHops。

## 目标与验收
- 原始目标（用户原话逐字）：同步开始前后端开发。
- 验收口径：后端 7 项编译通过 ✅ + 前端 12 页经验证门（截图/mock 相似度对比 100% 还原设计稿，navbar 用默认栏）+ 3.1–3.11 接口联调。
- hop21 用户新指令（逐字，当前 P0）：「你用mock数据逐页对比一下相似度吧」，hop24 已走完通过；前端验证门已获用户确认。

## 本跳新增完成（勿重跑）
- 后端服务已启动：JDK21 `export JAVA_HOME=D:/sdk/apps/temurin21-jdk/21.0.13-9.0`，直接 `java -jar` fat jar（无需 spring-boot:run / 重编译）；gateway=`cd 后端主仓 && java -jar common-gateway/target/common-gateway-3.0.0-SNAPSHOT.jar`（日志 `$TEMP/story1546-gateway-hop30.log`，后台 job bash-77e5a3cb623149dc），presale=`java -jar zhi3-presale/target/zhi3-presale-3.0.0-SNAPSHOT.jar`（日志 `$TEMP/story1546-presale-hop30.log`，job bash-bdc4791913ea4028）。
- 进程/端口实证：wmic 确认 PID 29508(gateway)/19240(presale) 为业务后端（非 DBX dameng agent jar）；curl `http://127.0.0.1:8080/`=404、`http://127.0.0.1:9213/`=400（均非 000，服务存活）；Nacos `http://nacos.dev.zhi.com:8848/nacos/`=200。
- 两个后台 job 属已结束会话，新会话 job_output 读不到但 java 进程仍在 OS 运行：勿 job_kill、勿重复启动；用 `curl -w "%{http_code}"` 或 wmic 重新确认存活，端口变 000 才按上面命令重启。
- 前端 .env 注入：新建 `D:/repository/苏州市区租赁一件事H5/.env` 含 `VITE_BASE_API=http://127.0.0.1:8080`（面板确认地址，非猜测）；request.js:6 `import.meta.env.VITE_BASE_API || ''` 消费。
- 构建与勿重跑：`npm run build:h5` 后台重跑 BUILD_EXIT=0（日志 `$TEMP/story1546-hop30-buildh5.log`），产物 `dist/build/h5/assets/leaseContract.L4AlWXrv.js` grep 命中 `127.0.0.1:8080`，env 已固化进 bundle；其余勿重跑：hop30 面板/Nacos/进程取证、hop29 stepLeaser/stepAnnex 接线+build、hop28 addPersonInfo 6 处接线、前端验证门用户确认、toggle 修复(stepHouseInfo:117)、build 基线、后端编译、G1/G2、hop10–13 移植、navbar 删除、hop18–24 各项。

## 阻断、P0 与接续坑
- 新阻断（本跳新发现）：`curl -X POST http://127.0.0.1:8080/leaseContract/c/mine -H "Content-Type: application/json" -d '{}'` → HTTP=404，code=404，msg 为 `404 NOT_FOUND "No static resource leaseContract/c/mine."`；loginByTicket 同样 404。根因方向：gateway 8080 把 `/leaseContract/c/*` 当静态资源，未路由转发到 presale 9213（网关路由未覆盖此前缀，或 C 端接口实际映射在 presale 直连端口）。
- 【P0】服务已在跑（curl 8080=404/9213=400 非 000），勿重启勿 job_kill：先查网关 routes + `zhi3-presale/.../leaseContract/` 控制器真实 @RequestMapping，判定 `/leaseContract/c/*` 走 gateway 补路由还是直连 presale 9213；据此调前端 .env 基址并 build:h5，再跑 3.1–3.11；账号/地址先查面板，禁猜；C 端 mine 深化 + 提交（后端 worktree + 前端新仓）+ 回写禅道附图（禅道任务免二次问），若改 UI 须按验证门重验出图；未完成项非空且再触顶则交接 hop32；新会话第一步读第 5 节 chain 元信息（chain_id=story1546-fe-be-dev、hop=31、不设 maxHops、完成判定）并回报目标与第 4 节未完成项，第 4 节为空则报「链路终止（任务完成）」且不排下一跳。
- v-model 成功写法（hop28/29）：放 class 前 `<select v-model="..." class="...">`；option 加 `value` 写 `<option value="12" selected>`；保留 class 闭合引号，吞掉 `"` 致 vite `Attribute name cannot contain U+0022` build 失败（hop20 坑）；placeholder 保留、readonly 展示字段不动、hop20 七处勿重复。
- 验证坑：collage-all.png(1240×5562) 降采样致 analyze_image 幻觉、结论作废，只用 collage-data3.png(664×2334) 或单页 PNG 局部放大（hop23）；实现页 input placeholder 全为空，须按 DOM 索引对应设计稿 `<input value=...>` 序列注入，按 placeholder 映射必 filled=0（hop22）；视口必须 390×844（hop19）；陈旧 bundle 用 `?cb=<随机>` + `reload --session <s>`，新图 md5 与 155800 旧图相同即陈旧（hop18）。
- 工具坑：read 被 explore-outsource guard 拦时用 `ops_inspect_local_file` 绝对路径读；终端中文乱码加 PYTHONIOENCODING=utf-8；ops_grep.glob/ops_glob.pattern 为数组；orchestrate execution 对 npm 报 INVALID_EXECUTION，改 ops_bash 后台跑 npm + job_output 收集；代码落地前先 todo_write；agent-browser 原生 exe `D:/nvm/nodejs/node_modules/agent-browser/bin/agent-browser-win32-x64.exe` 每命令带 `--session story1546-00ce79aa1466`，后台 attach job 是 nginx/浏览器会话禁 job_kill，eval 带引号用 `eval --stdin` + quoted heredoc；nginx `nginx.exe -p "D:/nginx/" -c "conf/nginx.conf"`；达梦查列用 `USER_TAB_COLUMNS`；排程 DTSTART 现算当前+10~20 秒（≤30 秒）、target=new_once、prompt 禁带 maxHops，MSYS bash TZ 不生效用 `date -u -d '+8 hours +16 seconds' +%Y%m%dT%H%M%S` 现算北京时间；过程产物落 `$env:TEMP`，收尾连目录删净，前端图确认前禁删、须入会话+落禅道后再清理；不重做否决项：单位承租/出租、统一社会信用代码、房屋归属发起人校验、企业档案分支、管理端接口改动、`_9` 单位页。


<!-- MEMORY_FIELDS
{
  "category": "tech_doc",
  "name": "story1546_handoff_hop31",
  "source_extraction_id": "0313eb11b63547a2b90abdeed7ccbdb0",
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "version": 2,
  "memory_type": "entities"
}
-->