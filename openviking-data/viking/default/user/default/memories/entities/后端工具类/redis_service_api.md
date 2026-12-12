# RedisService API
RedisService 在 Story1546 联调中用于一次性 clientId 验证码键的缓存操作。

## 已核对方法
- `setCacheObject(key,value[,timeout,timeUnit])`：设置缓存对象，可带超时和单位。
- `expire`、`getExpire`：设置或读取过期时间。
- `getCacheObject`、`multiGetCacheObject`：读取单个或多个缓存对象。
- `deleteObject(key/collection)`、`deleteObjectByPrefix(prefix)`：按键、集合或前缀删除缓存。

## 用途
- 2026-12-11 已核对 RedisService API，用于一次性 clientId 验证码键。


<!-- MEMORY_FIELDS
{
  "category": "后端工具类",
  "name": "redis_service_api",
  "source_extraction_id": "f45031adcbb34bda9f57a06e11abd3b7",
  "version": 1,
  "memory_type": "entities"
}
-->