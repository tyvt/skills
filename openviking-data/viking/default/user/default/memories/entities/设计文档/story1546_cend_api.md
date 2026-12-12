# Story1546 C端租赁备案接口设计
苏服办个人住房租赁备案 C 端接口设计，文档 `story1546-C端接口设计.md`，配套 `story1546-后端设计方案.md` 第九章。

## 设计约定
- 仅苏服办 App 内 H5 个人用户，出租方/承租方均为个人，无企业、统一社会信用代码、经办人。
- 新建 `LeaseContractC端Controller`，前缀 `/leaseContract/c`，不挂 `@RequiresPermissions`；登录态取 `userId`，数据按 `APPLICANT_USER_ID` 隔离。
- 登录态：苏服办 ticket → 建/找本地用户（`SYS_CT_USER` + `RemoteUserService.addSsoUser/getByLoginAlias`）→ 发本地 token。
- `applicantType=1`（出租人）/`2`（承租人）均可发起；产权核验/房源信息/租赁信息/双方信息/附件提交 5 步均可 upsert 同一条 `BIZ_STATE=0` 单据，产权核验即建档。
- 房源回填由产权核验调外部 BDC 接口一次完成，C 端不重复请求三方；返回 `JsonResult<T>`、分页 `PageResult<T>`，金额 `BigDecimal`、日期 `yyyy-MM-dd`、字段驼峰。

## 新增接口
- 3.1 `POST /leaseContract/c/user/loginByTicket`：ticket 换登录态并建/找用户（`ticket/source` 固定 `LEASE`）；3.2 `POST /propertyRightVerification`：产权核验+建档；3.3 `POST /verificationInfo`：按 id 回填核验信息。
- 3.4 `POST /save`：分步暂存/保存（upsert）；3.5 `POST /detail`：备案详情含办理进度（不存在返回 `NOT_FOUND`）；3.11 `POST /extensionSave`：延续登记。
- 3.6 `POST /mine`：我的备案列表+四态统计，入参 `MineQueryDto(pageNum/pageSize/bizState)`，返回 `MineVo(counts+list)`，counts 按 `APPLICANT_USER_ID` 过滤待提交/审核中/已备案/已驳回。
- 3.7 `POST /submit`：提交备案+重复校验；重复整租（`OBLIGEE_CARD_NO` + `LEASE_TYPE=0` + 已有单 `LEASE_END_DATE>=本次起始日` + `BIZ_STATE∈(1,2)`）返回 `DUPLICATE`+已有单备案编号/状态，要件不齐返回 `INCOMPLETE`+缺失项。
- 3.8 `POST /lessee/*` 与 `/lessor/*`：个人增删改查；3.9 `POST /coOwner/save|list`：共有人增删查；3.10 `POST /certificate`：查看/下载备案证明。

## 改动与边界
- 产权核验固定个人权利人分支、去 `ORGAN_TYPE` 机构分流；提交时 `applicantType=1/2` 均不校验房屋是否属于发起人，`applicantType=承租人` 还不校验“证件号=登录人”。
- 复用附件上传/删除（`/web/ZS_Base/fileAppend/*`）、字典查询（行政区域/产权证类型/证件类型/支付方式/租赁类型）与 `RemoteUserService`。
- 明确不做：单位承租/出租、统一社会信用代码、代理人、短信验证码。


<!-- MEMORY_FIELDS
{
  "category": "设计文档",
  "name": "story1546_cend_api",
  "source_extraction_id": "3ba6e50bd8964700a9d4cd71d0f3eed4",
  "version": 4,
  "memory_type": "entities"
}
-->