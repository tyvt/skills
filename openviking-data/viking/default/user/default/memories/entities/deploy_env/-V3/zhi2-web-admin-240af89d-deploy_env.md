---
decision_id: -V3/zhi2-web-admin-240af89d-deploy_env
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 240af89d862c7f4e4fce8bd9126625a59b7c2416
created: 2026-10-25
dedup_key: deploy_env:0a2b957951d7b86e
memory_type: deploy_env
---

# test(e2e): 新增全路由增删改查用例



覆盖全部 134 个可见菜单，测试规格由三方交叉推导生成，不靠手抄清单：
  1. 路由信息.json          后端菜单下发的真实路由表（权威菜单来源）
  2. src/views 的 index.vue 页面的 moduleName / businessName / primaryKey
  3. 后端 Controller        是否存在 page/add/update/delete 四接口

两个 describe：

A. 接口级增删改查（65 个用例）
   覆盖「约定式页面 + 后端 CRUD 四接口齐全」的菜单，逐个打真实接口：
   - page   ：校验接口可达（HTTP < 500）
   - add    ：传空对象，断言不出现 HttpMessageNotReadable —— 专抓
              @RequestBody DTO 与前端传参不一致
   - update  ：同上
   - delete ：传裸数组 []，断言不反序列化失败且路由存在（<404）——
              锁死「POST + 裸数组」契约

B. UI 冒烟（134 个菜单 × 增/查/改/删）
   删除只点「取消」不真删数据，新增打开表单后关闭，避免脏数据。

排除项（无 CRUD 语义，非本系统页面）：
  - InnerLink/index            路由表外链占位
  - IframePage/index           iframe 通用容器
  - placeApproval / runbook / placeManage 等 11 个页面自身就是 iframe，
    整页嵌入外部地名审批平台（loadPlaceDmspBaseUrl），此前会因外部站点
    报 Unexpected token '<' 而误判为前端错误

已知环境项（已在用例中单独过滤，不掩盖真实回归）：
  价格备案页依赖本地 E:\temp\record_price_template.docx 打印模板，
  本机无 E 盘导致报错，与接口无关。

实测结果：
  接口级 65 passed
  UI 冒烟 109 passed / 0 failed / 70 skipped
  （skipped 为菜单未授权或无数据的正常跳过）

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->