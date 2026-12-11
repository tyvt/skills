# C端真实接口对接首跳验收
2026-12-11 苏州市区租赁一件事 H5（Story1546）取消 Mock、租赁全页面对接 Story1546 真实接口（chain_id=cend-real-api-all-pages）的首跳完成与验收记录。

## 目标与背景
- 目标：取消 Mock，租赁全页面对接 Story1546 真实接口（chain_id=cend-real-api-all-pages）。
- 交接约束：不提交推送；后端未起、附件上传端点待补。

## 页面改动（表单与核验）
- certificate.vue：模板绑 previewUrl + @click=download，删除 40 万字符 base64 占位图。
- stepLeaser.vue：onMounted 回填 draft.leaseInfo；next/confirmSave 走 buildLeaseSavePayload+save；弹窗确认改绑。
- stepHouseInfo.vue：暂存弹窗确认按钮改绑 confirmSave。

## 页面改动（当事人与附件）
- stepTenantry.vue：接 lessor/lessee.list（partyListQuery），硬编码假名改动态 v-for，修 tab 切换 + 新增按钮 kind，confirmSave 绑暂存。
- stepAnnex.vue：清空 Mock 附件；submit body 对齐 SubmitInfoDto 的 `{id}`（原错误 `{leaseContractId, attachmentIds}`）；加 confirmSave。
- addPersonInfo.vue：onLoad 接 kind + draft.leaseContractId，mapPersonalPartyAddPayload 组包，按 kind 调 lessor/lessee.add。
- repeatRecord.vue：onLoad 接源 id，查看已有申请跳 detail 带 `?id=`。

## 验证结果与边界
- 7 个改动页均通过 npm run build:h5（exit 0）；agent-browser 实机打开全部正常渲染、无白屏，stepTenantry 动态当事人数量显示 `(0)`、空态文案生效，证明 Mock 已去除（截图 stepTenantry-verify-20261211-142135.png）。
- 用户于 2026-12-11 确认“验证通过，继续下一跳”。
- 后端网关 http://127.0.0.1:8080 未启动（连接被拒），真实接口端到端数据联调未执行；本次仅覆盖静态渲染、去 Mock、无崩溃层面。
- stepAnnex 附件上传端点在本仓库与 C 端 controller 均不存在（属 V3 全局 t_appendix/busCode=zlhtba 体系），上传仍缺端点，需后端提供 C 端上传接口才能闭环；未在代码中臆造 URL。
- 已创建成本交接文档 D:\plan\苏州市区租赁一件事H5\HANDOFF-CHAIN-cend-real-api-all-pages-hop2-20261211-1439.md（2026-12-11）：触发为 `[handoff-required]` P0 硬交接 + `[cost-meter]` 累计等效成本 1.06M 越过自动交接档位 1.00M（档位 mid，上限 10 跳）；该跳按链转 hop3。

<!-- MEMORY_FIELDS
{
  "category": "任务",
  "name": "cend真实接口对接首跳验收",
  "source_extraction_id": "311faeda256049b2b9b62f1386d22ba2",
  "peer_id": "D--repository----------H5",
  "version": 2,
  "memory_type": "entities"
}
-->