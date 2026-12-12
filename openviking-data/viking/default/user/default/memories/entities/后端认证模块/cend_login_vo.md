# CendLoginVo
`CendLoginVo` 是租赁合同备案 C 端登录响应 DTO，承载本地访问令牌和用户/证件脱敏信息（2026-12-11 查证）。

## 字段
- 字段：token（本地访问令牌）、userId（本地用户ID）、userName（脱敏）、idNumberMask（证件号脱敏）。

## 注解与脱敏
- 现有 DTO 注解风格为 `@Data` + `@ApiModelProperty`。
- `CendLoginVo.idNumberMask` 由 `SysUser.idNumber`（L159）经 hutool `DesensitizedUtil.idCardNum(str, 6, 3)` 脱敏。


<!-- MEMORY_FIELDS
{
  "category": "后端认证模块",
  "name": "cend_login_vo",
  "source_extraction_id": "da4644c69c664d649c040586f938419b",
  "version": 1,
  "memory_type": "entities"
}
-->