# 租赁合同保存DTO
`com.zhishu.presale.leaseContract.contract.domain.LeaseContractSaveDto` 是租赁合同保存 DTO，2026-12-11 记录了当事人列表的整组替换语义。

## 字段语义
- `lessorList`：出租方全量列表，页面本地编辑结果；非 null 时后端整组替换，即先按单据删除再插入；null 表示不涉及当事人，保持兼容。
- `lesseeList`：承租方全量列表，口径同出租方，非 null 时整组替换。
- 两列表行数据口径分别同 `com.zhishu.presale.leaseContract.lessor.domain.LeaseContractLessorSaveDto` 和 `com.zhishu.presale.leaseContract.lessee.domain.LeaseContractLesseeSaveDto`。

## 接口标注
- `lessorList` 的 `@ApiModelProperty` 值为“出租方全量列表(整组替换)”。
- `lesseeList` 的 `@ApiModelProperty` 值为“承租方全量列表(整组替换)”。
- 文件末尾显示 total 96 lines，相关字段位于 85-96 行。


<!-- MEMORY_FIELDS
{
  "category": "后端DTO",
  "name": "租赁合同保存DTO",
  "source_extraction_id": "d347569a08334f548181e1714ed8cce5",
  "version": 1,
  "memory_type": "entities"
}
-->