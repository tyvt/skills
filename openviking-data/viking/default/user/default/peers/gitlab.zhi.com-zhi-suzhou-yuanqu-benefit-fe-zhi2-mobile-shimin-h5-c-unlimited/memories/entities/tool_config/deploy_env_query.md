
# 部署环境查询
本环境中 deploy-env skill 的 query_env.py 的操作要点。

## 查询用法
- query_env.py 只接受精确的 <project> <env> 参数；没有 --list 标志，对不支持的标志返回用法错误。
- 它只读取注册表；当找不到精确匹配的项目与环境行时，返回 {"error": ...} 并以退出码 1 结束。

## 环境
- OPS shell 是 Bash，不能使用 PowerShell 语法如 $env: 和 &；直接调用 Python。
- bug 复现时，地址和账号必须先从部署面板查询，绝不猜测。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited",
  "category": "tool_config",
  "name": "deploy_env_query",
  "source_extraction_id": "2cf39149aaa74997bd6117694e12c9f4",
  "version": 1,
  "memory_type": "entities"
}
-->