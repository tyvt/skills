---
decision_id: estate-manage/common-framework-e059fccb
source_repo: estate-manage/common-framework
commit_sha: e059fccb66551a9bea9c4d6a2945a05c3389db44
created: 2026-05-19
dedup_key: 56a1005d0d740d51
---

# task 87 后端访问腾讯API的地址修改成可nacos配置的地址 http://zentao-biz.zhi.com/index.php?m=task&f=view&taskID=87



feat(weChatAuth): 添加微信认证服务配置和SSL支持

- 在RemoteWeChatService中添加WeChatFeignConfig配置类
- 将硬编码的微信API URL改为可配置的${wechat.url}属性
- 新增WeChatFeignConfig配置类支持条件化SSL配置
- 添加WeChatProperties用于管理微信相关配置属性
- 实现禁用SSL验证的可选功能以适应不同环境需求
- 配置Feign客户端支持自定义SSL套接字工厂

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->