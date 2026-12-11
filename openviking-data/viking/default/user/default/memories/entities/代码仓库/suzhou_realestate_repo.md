# 苏州市房地产检测V3后端仓库
苏州市房地产检测 V3 后端代码仓库，本地路径 D:\repository\苏州市房地产检测V3后端仓库。

## 描述
- 含 zhi3-presale 后端子仓，预售许可证相关代码与模板资源在此；后端子仓承载预售许可证生成与渲染逻辑。
- 2026-11-28 检查确认 D:\repository\苏州市房地产检测V3后端仓库 存在，pom.xml/README.md 含 zhi3-presale 模块引用。
- 包含 presale-permit-template.docx 模板。
- 2026-12-11 核对：后端实体 `LeaseContract`（zhi3-presale/src/main/java/com/zhishu/presale/leaseContract/contract/domain/LeaseContract.java，共 219 行）映射表 `t_lease_contract`、继承 BaseApprovalDO；禅道2555 相关字段 `hasCoOwner`（是否有共有人 0无/1有，录入页维护，有共有人时备案要件「共有人同意出租证明」必传，原口径为出租方行数>1）、`bdcVerifyData`（提交备案时不动产查验接口原始返回报文 JSON，含 fwlist 房屋/cqrlist 权利人，供备案审核页【产权校验】按钮与库内现值比对，核验不重复请求三方接口）、`bdcVerifyTime`（提交备案时三方产权核验时间）。
- 该实体其余字段：`recordContractCode`（审核通过时生成）、`recordCertSite`（审核通过后按模板生成 PDF 并上传，失败为空）、`companyRecordId`（企业端提交时记录所属企业，窗口登记/个人端为空）、`regionCode`（行政区划代码 320xxx，兼作不动产查验接口区域入参）、`administrativeArea`（字典 ECONOMIC_INSTITUTIONS_REGION）、`obligeeCardType`（字典 real_estate_certType）、`buildingType`（字典 building_structure）、`channel`（字典 lease_contract_channel，0窗口登记/1苏住房/2苏服办）、`contractAmount`（月租金×合同签订月数，后端计算）、`leaseType`（字典 lease_type，0整租/1分租原合租/2集宿/3按床位，已停用仅兼容历史数据）。

## 分支与提交
- dev 分支顶端提交 5db26c36（fix(bug6315): 预售许可证文本框显示截断）；基于 origin/dev 顶端 baf75e15 fast-forward 合入并推送。
- 主工作区分支 feature/feat-ligy-260825，开工前后无改动；2026-12-09 交接时的分支为 dev。
- 本地提交：3fa8caf0（fix(prefund): 预售资金监管缺陷修复，bug 7314/7318/7331）、a6bee72c（Merge branch 'feature/feat-dzc-260826' into dev）。
- 其他提交：0c1f0a17（开发企业法人/管理员/从业人员支持关联多家企业）、c4a95761（effort task #3158 【房产】房屋增加是否可售）、fa8de6f0（effort task #3159 【房产】项目变更列表，新增【新增变更】按钮）。

## 工作区状态
- 当前分支 feature/story1546-cend 未配置 upstream；该仓库非 submodule 根（无 .gitmodules）。
- 2026-12-11 会话核对的工作树路径为 D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend，租赁合同备案后端代码位于 zhi3-presale\src\main\java\com\zhishu\presale\leaseContract。
- 父仓主检出存在未跟踪文件：_review.json、story1546-C端实施计划.md、story1546-C端接口设计.md、story1546-后端设计方案.md。
- 要更新的主文档：story1546-后端设计方案.md。
- 2026-12-11 核对结论：`LeaseContract.java` 未见 applicantType/APPLICANT_IDENTITY 字段，后端落库能力可能仍缺失或未合入本分支，仅改 H5 不够；需后端 `save` 接收 applicantType 并写入 T_LEASE_CONTRACT.APPLICANT_IDENTITY，且 `mine` 能读出。

## 关联
- Story1546 C端租赁备案实现细节见“Story1546 C端租赁备案后端实现”；接口迁移方案见“Story1546 接口迁移方案”。
- Story1546 C端租赁合同备案接口与 save/mine 字段约定见“租赁合同备案接口约定”。
- Story1546 后端设计方案文档要点见“Story1546后端设计方案”。
- 本地 mock 开关细节见“测绘变更本地Mock开关”、“不动产查验Mock开关”、“延续签署Mock开关”。

<!-- MEMORY_FIELDS
{
  "category": "代码仓库",
  "name": "suzhou_realestate_repo",
  "source_extraction_id": "d338b26685ff4c9b9ddb75346bef4aa3",
  "version": 7,
  "memory_type": "entities"
}
-->