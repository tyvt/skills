---
decision_id: estate-manage/common-framework-905a9988
source_repo: estate-manage/common-framework
commit_sha: 905a99889ebec250204f68b500866112381e0c4a
created: 2026-04-29
dedup_key: 22b84e28027ce668
---

# task 35703【无锡物管】C端小程序开发-后端 http://zentao.zhi.com/task-view-35703.html



refactor(property): 重构业主认证房屋接口数据传输对象

- 移除旧的 CtUserIdentityOwnerAddRequestVo 和 CtUserIdentityOwnerAddResponseVo 类
- 新增 AddOwnerByTokenRequestDto 和 AddOwnerByTokenResponseDto 数据传输对象
- 更新 RemoteCtUserIdentityService 接口方法参数和返回类型
- 修改 RemoteCtUserIdentityFallbackFactory 中的回调方法签名
- 在灵犀房屋服务实现中替换使用新的数据传输对象
- 调整 CtUserUpdateDto 中的验证注解从 NotBlank 改为 NotNull
- 移除未使用的系统用户服务依赖注入
- 添加测试数据用于房屋认证流程调试

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->