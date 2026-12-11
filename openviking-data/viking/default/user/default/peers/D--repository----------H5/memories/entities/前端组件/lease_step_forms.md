# 租赁合同步骤表单
记录 2026-12-11 搜索结果中租赁合同步骤页的表单字段、默认值、只读值与产权核验输入。

## 租赁合同信息步骤
- 2026-12-11，stepLeaser.vue 的 form 默认值为 signDate=''、startDate=''、months='12'、endDate=''、rent=''、payType='付3个月 · 押1个月'、leaseType='整租'、area=''、remark=''。
- stepLeaser.vue 的日期输入绑定 form.signDate 和 form.startDate；租金输入为 text、inputmode="numeric"、placeholder "请输入月租金"、绑定 form.rent；面积输入为 text、inputmode="decimal"、placeholder "请输入出租面积"、绑定 form.area；备注绑定 form.remark、placeholder "请输入备注（最多200字）"。

## 共有人与房产信息步骤
- stepHouseInfo.vue 的 form 默认值为 useType='住宅'、hasCoOwner='否'、coOwners=[{ name:'', idNo:'' }]。
- 共有人输入绑定 form.coOwners[0].name 和 form.coOwners[0].idNo，占位符分别为 "请输入共有人姓名" 和 "请输入18位身份证号"，为右对齐 text 输入并带 v-model。
- 共有人输入曾于 2026-12-10 使用内联样式 `user-select: text; -webkit-user-select: text; caret-color: #3F51B5;`，被当作占位符可正常渲染的 H5 输入模式。
- 2026-12-11，stepHouseInfo.vue 底部操作栏为 `grid-cols-3`：上一步按钮调用 `go('../step0-verify/PropertyVerifyStep1.html')`，下一步按钮文案为“下一步：租赁信息”并调用 `go('../step2-lease/LeaseInfoStep2.html')`。
- 只读输入显示“姑苏区”“不动产权证”“苏(2022)苏州市不动产权第7025596号”“88.88”和“张建明”，另显示地址“苏州市姑苏区干将东路128号3幢502室”；原搜索输出的 owner 行被截断，张建明是该行可恢复信息。2026-12-11，stepHouseInfo.vue:155 显示只读身份证号 `652701198803120416`，样式 `font-mono text-mono-md tabular-nums`。

## 产权核验步骤
- 2026-12-11，propertyVerify.vue 的 form 初始化 region 为空字符串、certType 为“不动产权证”，certNo、ownerName、ownerIdNo 为空，showSave 为 false；区域选项为“姑苏区”“工业园区”“高新区”“吴中区”，证书类型选项为“不动产权证”“房产证”。
- canNext 要求 certNo、ownerName、ownerIdNo；表单不完整时提示“请填写完整产权信息”。
- next() 调用 propertyRightVerification(form)；成功时在存在 data.leaseContractId 时设置草稿合同 ID，用表单更新 houseInfo，跳转到 `/pages/leaseContract/stepHouseInfo`，错误被静默处理。
- 参考代码 `C:\Users\Administrator\Downloads\C端租赁\C端租赁\_2\code.html` 的搜索输出包含“房产证号”标签、占位符“请输入房产证号”“请输入产权人姓名”“请输入18位身份证号”和“不动产权证”选项。

## 租户与人员信息
- 2026-12-11，stepTenantry.vue 的 tab 默认为“承租方”；出租方示例为张*明、证件号 `6527***********0416`、手机 `138****5678`、居民身份证，承租方示例为李晓雨、证件号 `320***********5678`、手机 `139****2233`、居民身份证；页面分别显示“承租方：李晓雨（个人）”和“出租方：张*明（个人）”。
- 2026-12-11，addPersonInfo.vue 的 form 默认字段为 name=''、gender=''、idType='居民身份证'、idNo=''、phone=''、idFront=''、idBack=''、remark=''。
- 2026-12-11，selectIdentity.vue 与 index.vue 的 pick 均为 `'1'`，其中 index.vue 使用 `__ref('1')`。

<!-- MEMORY_FIELDS
{
  "category": "前端组件",
  "name": "lease_step_forms",
  "source_extraction_id": "a78da96f16394614ac947aea1eee40fe",
  "peer_id": "D--repository----------H5",
  "version": 5,
  "memory_type": "entities"
}
-->