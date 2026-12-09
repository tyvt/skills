# story1546 前后端同步开发
story1546 的前端 H5 与后端同步开发任务链，chain_id=story1546-fe-be-dev，当前 hop31。

## 目标与验收
- 原始目标「同步开始前后端开发」；验收＝后端 7 项编译通过 + 前端 12 页验证门（截图/mock 相似度对比 100% 还原设计稿，navbar 用默认栏）+ 3.1–3.11 接口联调。
- 链路元信息：chain_id=story1546-fe-be-dev、hop=31、不设 maxHops（AGENTS.md P0 + hop14–30 沿用），终止只看第4节清空 + 第9节目标达成，再次触顶照排下一跳；交接 prompt 禁带 maxHops。
- hop21 用户新指令（当前 P0）：「你用mock数据逐页对比一下相似度吧」，hop24 已走完 mock 相似度验证门并获用户确认通过。

## 当前进展
- toggle 修复（hop24）：stepHouseInfo.vue:117 改为动态绑定 :class="{ hidden: !expand }"，保留 class 闭合引号；build:h5 EXIT=0。
- hop28 addPersonInfo 6 处 v-model 接线、hop29 stepLeaser/stepAnnex 接线+build 已完成；前序勿重跑：后端 B1–B5 编译 EXIT=0；build:h5 多次 EXIT=0；G1 全局注入（index.html head :144）+ G2 App.vue 中性化；hop10–13 的 12 页 template 移植 + script glue；nginx 8202 HTTP=200；navbar 删除残留 0；hop20 的 7 处 v-model 外露修复；hop21–23 的 12 页重截/拼图/mock 提取；hop30 面板/Nacos/进程取证。
- hop31 服务已启动（勿重启勿 job_kill）：JDK21 export JAVA_HOME=D:/sdk/apps/temurin21-jdk/21.0.13-9.0 + java -jar fat jar；gateway PID 29508 在 8080、presale PID 19240 在 9213（wmic 实证，非 DBX dameng agent）；curl 8080=404/9213=400 非 000、Nacos 8848=200；两个后台 job 属已结束会话 job_output 读不到但进程仍在 OS，用 curl/wmic 确认存活，端口变 000 才按上面命令重启。
- hop31 前端 .env 注入+构建：新建 D:/repository/苏州市区租赁一件事H5/.env 含 VITE_BASE_API=http://127.0.0.1:8080（面板确认地址，非猜测），request.js:6 消费；npm run build:h5 BUILD_EXIT=0，产物 dist/build/h5/assets/leaseContract.L4AlWXrv.js grep 命中 127.0.0.1:8080，env 已固化进 bundle。

## 待办
- 【P0 新阻断】接口联调排 404（hop31 首轮探测新发现）：POST http://127.0.0.1:8080/leaseContract/c/mine（空 JSON）返回 HTTP=404、code=404、msg 为 404 NOT_FOUND "No static resource leaseContract/c/mine."，loginByTicket 同样 404；根因方向 gateway 8080 把 /leaseContract/c/* 当静态资源未转发到 presale 9213。先查网关 routes + zhi3-presale/.../leaseContract/ 控制器真实 @RequestMapping，判定走 gateway 补路由还是直连 presale 9213；据此调前端 .env 基址并 build:h5，再跑 3.1–3.11（登录→核验→暂存→回填→提交→证明下载）；账号/地址先查面板禁猜，index「请求失败」由此解。
- 补其余页 v-model 接线：静态 value= 改 v-model，按各页原 <script setup> 的 form 字段，保留 class 闭合引号；readonly 展示字段不动；hop20 七处、hop28 六处、hop29 已修勿重复；正确写法 v-model 放 class 前、option 加 value，吞掉 " 会 vite build 失败。
- C端 mine/进度节点深化 + 提交（后端 worktree feature/story1546-cend + 前端新仓 D:/repository/苏州市区租赁一件事H5）+ 回写禅道附图（禅道任务免二次问，用户已确认验证通过即默认提交推送+回写，明示暂不提交除外）；若改 UI 须按验证门重验出图；未完成项再触顶则交接 hop32。

## 关键约束与坑
- 用户四项确认（部分）：scope=前后端同步；后端分支 feature/story1546-cend 基于 dev HEAD 3fa8caf0a1ef。
- 视口必须 390×844；陈旧 bundle 需 ?cb= 随机 + reload；collage-all.png(1240×5562) 降采样致 analyze_image 幻觉结论作废，只用 collage-data3.png(664×2334) 或单页放大；实现页 placeholder 全空须按 DOM 索引对应设计稿 input value 序列注入。
- 勿重跑移植（__ref 重复声明）、勿重复 navbar 删除、勿重复 toggle 修复；否决项勿重做：单位承租/出租、统一社会信用代码、房屋归属发起人校验、企业档案分支、管理端接口改动、_9 单位页。
- 后端编译 JDK21：export JAVA_HOME=D:/sdk/apps/temurin21-jdk/21.0.13-9.0，先 rm -rf zhi3-presale/target 再 mvn -pl zhi3-presale compile；达梦查列用 USER_TAB_COLUMNS；nginx -p "D:/nginx/" -c "conf/nginx.conf"；read 被 guard 拦用 ops_inspect_local_file 绝对路径；PYTHONIOENCODING=utf-8 解乱码；orchestrate 对 npm 报 INVALID_EXECUTION 改 ops_bash 后台跑；代码落地前先 todo_write。


<!-- MEMORY_FIELDS
{
  "category": "项目需求",
  "name": "story1546_fe_be_dev",
  "source_extraction_id": "44cb8394108745388700c8495aa462e2",
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "version": 2,
  "memory_type": "entities"
}
-->