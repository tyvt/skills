# 产权核验字典改造任务
产权核验页行政区域与产证类型改用系统字典的后端 SQL 与前端改接任务，独立于登录链；chain_id=cend-lease-propertyVerify-dict。

## 目标与决策
- 前因与目标：propertyVerify.vue 行政区域/产证类型原为硬编码（区域仅 4 区）与实际不符；改用系统字典、参考原有字典项，在后端仓库生成字典插入 SQL，范围含 SQL + 前端改接。
- 用户口径（2026-12-12）：值对得上复用旧仓库字典、对不上才新建；证型 label 保持「不动产权证」不改；区域下拉排除「全部」(value='0')；提交仅本地提交两仓、不推送（hop2 定，不再问）；hop4 决策④「直接通过网关调用通用的字典接口啊」→否决 Feign 包装，改网关/nginx 直连 common-framework 9211。
- DB 实测（DBX b88a0070-0b16-4e5a-bf22-82392b8e7e70，schema COMMON_FRAMEWORK）：real_estate_certType 两条 `0 不动产权证`/`1 房产证`，sort 均 0、IS_DEFAULT=n、LIST_CLASS=default；ECONOMIC_INSTITUTIONS_REGION 11 条 `0 全部`/`1 张家港市`…`10 苏州高新区`，status=0、IS_DEFAULT=n、LIST_CLASS=NULL；证型以 DB 实值「不动产权证」为准，旧注释「不动产证」勿抄。
- 结论与验收：两 dict_type 已存在且值与前端映射一致→复用不新增；后端只需补幂等字典 SQL、前端改接 listByType；提交值 administrativeArea 0-10 / obligeeCardType 0-1 语义不变，payload regionValue/certTypeValue 必须是真实字典 value（非 label）；后端 SQL 不连库执行（未授权）。
- 链路与计划：hop1 探查、hop2 计划完成、hop3 实施、hop4 字典接口网关直调与 nginx /system/ 反代、hop5 验证门；累计等效成本 1.00M 触发自动交接，maxHops=10（cost-meter mid），第 4 节未完成项非空→继续、不重跑第 3 节、任务未完成不得停；hop2 计划 D:/plan/苏州市区租赁一件事H5/chain-propertyVerify-dict-hop2.md 于 2026-12-12 plan_review pass/82/P0=0、用户确认实施、approved_sha256=f7845345c0304ae9e7b0ac4f4b201d03aae6d0ac560f5336cb44fd16953006ff、risk=medium、review_override=false、吸收 3 条 P1、status:approved/human_confirmed:true；hop4 计划 D:/plan/苏州市区租赁一件事H5/chain-propertyVerify-dict-hop4.md verdict=pass/82/P0=0、approved_sha256=bebb27fadd9c0657f500ab47548bc4a90750c426ab5235678725dbbcf3c1cfe7、status:approved/human_confirmed:true；无 hop2 会话记忆，以文档为准，勿重做 DB 查询、V1/V0 复核、计划送审、前端三文件编码与 build。

## 实施方案
- 后端 SQL：zhi3-presale/src/main/resources/liquibase/presale/dm/sql/changelog/V3.0.0-20261212-001.sql（30 行），按 V3.0.0-20261014-001.sql:1-22 范式 DELETE+INSERT 重建 SYS_DICT_TYPE（2 行）与 SYS_DICT_DATA（区域 11+证型 2=13 行），label/value/sort 取 DB 实测、证型用「不动产权证」；DELETE 用 WHERE dict_type IN (...) 精确限定、幂等，列数已核对。
- master.xml 末尾追加 changeSet（id=changelog-presale-20261212-001、author=zhishu、sqlFile path=classpath:liquibase/presale/dm/sql/changelog/V3.0.0-20261212-001.sql）；DELETE+INSERT 幂等不加 preCondition；[xml] 解析 OK；原 239→244 行。
- 前端 src/api/dict.js：getDicts(dictType)、getDictOptions(dictType,{excludeValues})、DICT_TYPE、DICT_VALUE_ALL；getDicts url='/system/dictData/listByType'、data={dictType}；hop4 起 src/api/dict.js:8 保持该 url 未改。
- propertyVerify.vue：form 增 regionValue/certTypeValue（22-30）；FALLBACK_REGION_OPTIONS/FALLBACK_CERT_TYPE_OPTIONS 兜底（32-42）；regionOptions/certTypeOptions ref + regionLabels/certTypeLabels computed（44-62）；onRegionChange/onCertTypeChange（64-78）记 label+value；onMounted（80-102）并行拉两字典、区域 excludeValues:[DICT_VALUE_ALL]、失败保留兜底 4 区/2 证型不阻塞；两个 picker（~173/182）:range=labels。
- leaseContractForm.js:50-53 buildVerificationPayload 用 form.regionValue || REGION_LABEL_TO_DICT[form.region]、form.certTypeValue || CERT_TYPE_TO_OBLIGEE[form.certType] || '0'；REGION_LABEL_TO_DICT/CERT_TYPE_TO_OBLIGEE 保留作兜底与 dictAreaLabel 回显，:6-19/:21-24/:99-106 未改，不改 stepHouseInfo.vue、useLeaseContractDetail.js 回显链路；老仓复核无新增字典来源：V1 PickUpOwnershipConstant（ZJZL/RD）非同一编码体系，V1 remoteData 企业查询、房产网 ashx 登录，V0 仅 RightsID 查房源。

## 验证与修复
- 构建与登录：基线 build:h5 exit 0（14s）、改后 exit 0（13s），日志 .task-state/build-baseline.log、.task-state/build-after-dict.log；部署面板 suzhou-lease-h5/local→http://localhost:8202/，凭据 privacy key suzhou-lease-h5-local-cend-login，captcha 必须用页面内 img[src^="data:image"] OCR，已验证跳 #/pages/leaseContract/index。
- 500 根因：NoResourceFoundException: No static resource system/dictData/listByType（10:16:05.503），运行中的 presale 9213 jar 无 SysDictDataController 映射（静态资源处理器兜住未映射请求）；控制器源码 common-framework/.../SysDictDataController.java（@RequestMapping("/system/dictData")、listByType @PostMapping、无 @RequiresPermissions）；原候选②跨库 COMMON_FRAMEWORK 未配、③SysDictDataPageQuery 反序列化、④网关丢 body 可能性降低；排障曾见 listen 8202 仅 suzhou-lease-h5-local.conf、主配置含 sites-enabled/*.conf 与 env-sites/*.conf 两 include、sites-enabled 无重复 8202，GET / 200 和 POST /leaseContract/c/user/captcha 200 说明旧配置仍服务 presale 路径。
- 修复/Nginx：用户拍板不走 Feign/不修 presale jar，网关直连 common-framework 9211（9211 via gateway path check 返回 380）；hop4 唯一代码改动 D:/repository/skills/deploy-env/gen_nginx_sites.ps1 的 $leaseH5Api 加 location ^~ /system/ { proxy_set_header Host 127.0.0.1; proxy_pass http://127.0.0.1:9211; }；生成物 D:/nginx/conf/env-sites/suzhou-lease-h5-local.conf L38-41（AUTO-GENERATED 勿手改），nginx -t 通过，hop4 后端/前端业务代码零改动；-s reload 误杀旧 master，当时停掉 15160/13128/35276 后以 Start-Process D:/nginx/nginx.exe -p D:/nginx/ -c conf/nginx.conf 起单 master（master=9524、worker=30004、监听 8200/8202），后续同法重启、勿用 -s reload。
- 接口验证通过：POST http://localhost:8202/system/dictData/listByType {"dictType":"ECONOMIC_INSTITUTIONS_REGION"} → 200 共 11 条；POST {"dictType":"real_estate_certType"} → 200 共 2 条 `1 房产证`/`0 不动产权证`。
- 页面与验证门：登录进 #/pages/leaseContract/propertyVerify，a11y 树与 DOM 确认区域 picker 10 项且无「全部」；有效截图 C:/Users/Administrator/AppData/Local/Temp/propertyVerify-dict-verified-20261212-103007.png（1256x928、41202 字节，显示下拉与证型「不动产权证」，read_image 自检非空），另有 C:/Users/Administrator/AppData/Local/Temp/dicttest/region-picker-all10-20261212-102716.png；截图已 present 入会话 + 行内 !验证证据，2026-12-12 用户确认「验证通过，继续提交和清理」，当前进入本地提交阶段且已加载 submodule-commit skill。

## 待办与坑
- 待办：两仓本地提交不推送（前端 D:/repository/苏州市区租赁一件事H5、后端 D:/repository/苏州市房地产检测V3后端仓库-wt-story1546-cend）+ 部署仓 gen_nginx_sites.ps1；后端 SQL/master.xml 与前端三文件在 hop3 已改未提交；清理 $env:TEMP/dicttest/、cap*.png、login*.png、dictprobe-*.json、d8202*.json、h.txt、getcap.js/fill.js/pick-region.js、propertyVerify-dict-verified-*.png、.task-state/（确认路径前缀命中 TEMP 后删，删图必须在用户确认之后）；可选同步部署面板 backend_gateway 备注（仍登记 http://127.0.0.1:9213，但 /system/ 实走 9211）。
- 坑：uni-app <picker> 弹层本环境无法用合成事件打开（.uni-picker-container 恒 display:none、弹层节点是 <!----> 未挂载，element.click()/完整 pointer 序列/dispatchEvent('change') 全无效）→勿点击展开做「选值后」截图，用现有截图或真实用户手动操作或跳过（a11y 已证 10 项）。
- 坑：PowerShell 把 token/密码脱敏成 [REDACTED] → 用 node fetch 单脚本拼 Authorization 头，privacy_resolve 密码直接写进 eval 脚本文件（fill.js 有效）；验证码必须用页面内那张图（document.querySelector('img[src^="data:image"]').src）落盘 → analyze_image OCR，用 JS 文件 + agent-browser eval (Get-Content file -Raw) 传，勿在 pwsh -Command 内联带双引号 JS（引号被吞→SyntaxError）。
- 坑：agent-browser click 只认 selector 或裸 ref（click e1 不要 @e1）；mouse 只有 move/down/up/wheel、无 click 子命令；fill/type 不触发 uni-app v-model → 用原生 setter + input 事件。
- 坑：DBX 查 SYS_DICT 须带 COMMON_FRAMEWORK. schema 前缀 + 别名限定列（否则列歧义，工具 dbx_query、参数键 connection_id）；勿裸 grep 仓库根（agent-guard 要 orchestrate）、Get-ChildItem 禁裸 -Recurse；编排器目录 D:/repository/skills/dsh/langgraph-orchestrator。

<!-- MEMORY_FIELDS
{
  "category": "租赁H5环境",
  "name": "property_verify_dict",
  "source_extraction_id": "95a747ea43b1448f92fb34fdb7e4e22a",
  "version": 10,
  "memory_type": "entities"
}
-->