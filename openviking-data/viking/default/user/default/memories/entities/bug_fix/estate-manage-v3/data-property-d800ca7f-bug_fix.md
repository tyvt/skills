---
decision_id: estate-manage-v3/data-property-d800ca7f-bug_fix
source_repo: estate-manage-v3/data-property
commit_sha: d800ca7f1cc526f3212e27a3896a0e84640fd4cd
created: 2026-03-25
dedup_key: bug_fix:facde971adebcff9
memory_type: bug_fix
---

# fix(config): 修正应用扫描路径及Redis配置前缀



- 修改@SpringBootApplication注解的scanBasePackages为com.zhishu，统一扫描路径
- 调整Redisson配置中Redis主机、端口和密码的配置项前缀为spring.data.redis
- 修复因配置前缀错误导致的Redis连接问题

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->