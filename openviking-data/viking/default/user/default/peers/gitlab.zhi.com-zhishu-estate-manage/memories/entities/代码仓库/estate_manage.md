# estate-manage 仓库
estate-manage 是用户当前工作的 Java 后端多模块 Maven 仓库，位于 D:\repository\estate-manage。

## 类型与结构
- 这是 Java 后端仓库，含 pom.xml，不是前端小程序代码。
- 通用模块包括 common-flowable、common-framework、common-gateway、common-utils、data-property、service-expand。
- 业务模块包括 zhi2-autonomy、zhi2-benefit-api、zhi2-benefit-server、zhi2-credit、zhi2-evaluation、zhi2-external、zhi2-maintenance、zhi2-property。

## 决策相关代码
- zhi2-autonomy 模块含决策相关 Java 类，如 RemoteDecisionService、DecisionConstant、DecisionType、DecisionState、OptionType。
- zhi2-autonomy 还含 decisionRange、decisionResponse 包的 Controller、Service、Domain 类。

## 排查提示
- 历史苏住房C决策记录显示bug记忆指向前端 DecisionResult.vue，不在本后端工作区。
- 排查前端页面显示问题时需先定位前端代码，本工作区仅含后端。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhishu-estate-manage",
  "category": "代码仓库",
  "name": "estate_manage",
  "source_extraction_id": "4afdb2b7013c44aaac491b40a46f76a9",
  "version": 1,
  "memory_type": "entities"
}
-->