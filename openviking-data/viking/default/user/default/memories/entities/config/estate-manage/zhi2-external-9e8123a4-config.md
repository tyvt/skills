---
decision_id: estate-manage/zhi2-external-9e8123a4-config
source_repo: estate-manage/zhi2-external
commit_sha: 9e8123a4f773f011a3767c99019fbf0401f8c9ab
created: 2026-06-04
dedup_key: config:ec5caa5cbf95a9d6
memory_type: config
---

# feat(eid): 集成腾讯云E证通人脸核身功能



- 添加腾讯云人脸核身SDK依赖和国密算法解密库
- 实现E证通Token获取、结果查询和状态检查API接口
- 集成SM2/SM4国密算法解密实名信息功能
- 配置腾讯云E证通客户端和相关属性配置
- 添加E证通服务接口和控制器实现
- 实现EidInfo解密工具类支持国密算法解密

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->