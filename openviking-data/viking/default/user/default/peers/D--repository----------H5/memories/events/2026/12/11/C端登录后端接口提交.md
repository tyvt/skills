# Summary
2026-12-11，后端仓库（分支 feature/story1546-cend）提交 fd0165cc，提交信息为 feat(cend): C端真实用户登录/验证码接口与mine按申请人隔离；涉及 10 个文件、477 行新增、7 行删除，新增 CendCaptchaVo、CendLoginDto、CendCaptchaService、CendLoginService 及 V3.0.0-20261211-backfill-applicant-type-mock.sql。
# 2026-12-11 (Friday) ChatLog:
**user [peer=D--repository----------H5]**: ...sql |  16 +++
 10 files changed, 477 insertions(+), 7 deletions(-)
[feature/story1546-cend fd0165cc] feat(cend): C端真实用户登录/验证码接口与mine按申请人隔离
 10 files changed, 477 insertions(+), 7 deletions(-)
 create mode 100644 zhi3-presale/src/main/java/com/zhishu/presale/leaseContract/contract/domain/cend/CendCaptchaVo.java
 create mode 100644 zhi3-presale/src/main/java/com/zhishu/presale/leaseContract/contract/domain/cend/CendLoginDto.java
 create mode 100644 zhi3-presale/src/main/java/com/zhishu/presale/leaseContract/contract/service/impl/CendCaptchaService.java
 create mode 100644 zhi3-presale/src/main/java/com/zhishu/presale/leaseContract/contract/service/impl/CendLoginService.java
 create mode 100644 zhi3-presale/src/main/resources/liquibase/presale/dm/sql/manual/V3.0.0-20261211-backfill-applicant-type-mock.sql
COMMIT_EXIT=0
===== HEAD =====
fd0165cc feat(cend): C端真实用户登录/验证码接口与mine按申请人隔离
**assistant [peer=D--repository----------H5]**: Both commits are done. Let me verify both repos are clean, then clean up process artifacts (per P0 产物清零).

<!-- MEMORY_FIELDS
{
  "event_name": "C端登录后端接口提交",
  "goal": "记录后端登录接口提交",
  "summary": "2026-12-11，后端仓库（分支 feature/story1546-cend）提交 fd0165cc，提交信息为 feat(cend): C端真实用户登录/验证码接口与mine按申请人隔离；涉及 10 个文件、477 行新增、7 行删除，新增 CendCaptchaVo、CendLoginDto、CendCaptchaService、CendLoginService 及 V3.0.0-20261211-backfill-applicant-type-mock.sql。",
  "ranges": "121-127",
  "source_extraction_id": "73e32bbb11e449d580fdaae7a6c7e2e3",
  "version": 1,
  "memory_type": "events"
}
-->