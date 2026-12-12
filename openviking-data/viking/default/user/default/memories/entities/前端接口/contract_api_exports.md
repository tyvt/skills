# leaseContract API 导出
`api leaseContract` 导出了租赁 H5 的登录、核验、备案详情、列表、提交、证书、续期及当事人分组接口。

## 用户与核验
- `captcha` 请求 `${P}/user/captcha`，data 为空对象。
- `login(data)` 请求 `${P}/user/login`。
- `propertyRightVerification(data)` 请求 `${P}/propertyRightVerification`。
- `verificationInfo(data)` 请求 `${P}/verificationInfo`。

## 备案操作
- `save(data)` 请求 `${P}/save`。
- `detail(data)` 请求 `${P}/detail`。
- `mine(data)` 请求 `${P}/mine`。
- `submit(data)` 请求 `${P}/submit`。

## 其他接口与分组
- `certificate(data)` 请求 `${P}/certificate`。
- `extensionSave(data)` 请求 `${P}/extensionSave`。
- 文件还定义了 `lessee`、`lessor`、`coOwner` 三个对象分组。


<!-- MEMORY_FIELDS
{
  "category": "前端接口",
  "name": "contract_api_exports",
  "source_extraction_id": "f45031adcbb34bda9f57a06e11abd3b7",
  "version": 1,
  "memory_type": "entities"
}
-->