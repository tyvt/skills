# Summary
On 2026-12-09, the user reported that a gateway curl to `/v2.0/autonomy/AppDecision/getMaintainResult` for `decisionId=2130548898501509120` reached their service but still returned an empty `decisionRangeIds` result.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: 连到我的服务了，查出来还是空的。curl 'http://unlimited.c.h5.shimin.mobile.v0.wuguan.xishan.wuxi.dev.zhi.com/api/v2.0/autonomy/AppDecision/getMaintainResult' \
  -H 'Accept: */*' \
  -H 'Accept-Language: zh-CN,zh;q=0.9' \
  -H 'Authorization: Bearer eyJhbGciOiJIUzUxMiJ9.eyJ0ZXJtaW5hbF90eXBlIjoiQyIsInVzZXJfaWQiOjIxMjgzMDAwMDAwMDAwMDAwMDEsInVzZXJfbmFtZSI6IjEzOTAwMDAwMDAxIiwidG9rZW5fdHlwZSI6InVzZXIiLCJ0b2tlbiI6IjJhM2I3NWJhLTI1MzktNGNmMS1iZGM4LWY0YzIwZTY4YWYxOSJ9.AeQjLd271XDwMdF43G6RsUXtNocaq7kD-yObf_TgC6Nnza--ED7oeV7PB0_CFZMPX67BQfqvsebETV_Td8Iung' \
  -H 'Cache-Control: no-cache' \
  -H 'Connection: keep-alive' \
  -H 'Content-Type: application/json' \
  -H 'Desensitize-Flag: 0' \
  -H 'Origin: http://unlimited.c.h5.shimin.mobile.v0.wuguan.xishan.wuxi.dev.zhi.com' \
  -H 'Pragma: no-cache' \
  -H 'Referer: http://unlimited.c.h5.shimin.mobile.v0.wuguan.xishan.wuxi.dev.zhi.com/' \
  -H 'User-Agent: Mozilla/5.0 (iPhone; CPU iPhone OS 18_5 like Mac OS X) AppleWebKit/605.1.15 (KHTML, like Gecko) Version/18.5 Mobile/15E148 Safari/604.1' \
  --data-raw '{"decisionId":"2130548898501509120","idNumber":"320205199001010015"}' \
  --insecure
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: 连到我的服务了，查出来还是空的。curl 'http://unlimited.c.h5.shimin.mobile.v0.wuguan.xishan.wuxi.dev.zhi.com/api/v2.0/autonomy/AppDecision/getMaintainResult' \
  -H 'Accept: */*' \
  -H 'Accept-Language: zh-CN,zh;q=0.9' \
  -H 'Authorization: Bearer eyJhbGciOiJIUzUxMiJ9.eyJ0ZXJtaW5hbF90eXBlIjoiQyIsInVzZXJfaWQiOjIxMjgzMDAwMDAwMDAwMDAwMDEsInVzZXJfbmFtZSI6IjEzOTAwMDAwMDAxIiwidG9rZW5fdHlwZSI6InVzZXIiLCJ0b2tlbiI6IjJhM2I3NWJhLTI1MzktNGNmMS1iZGM4LWY0YzIwZTY4YWYxOSJ9.AeQjLd271XDwMdF43G6RsUXtNocaq7kD-yObf_TgC6Nnza--ED7oeV7PB0_CFZMPX67BQfqvsebETV_Td8Iung' \
  -H 'Cache-Control: no-cache' \
  -H 'Connection: keep-alive' \
  -H 'Content-Type: application/json' \
  -H 'Desensitize-Flag: 0' \
  -H 'Origin: http://unlimited.c.h5.shimin.mobile.v0.wuguan.xishan.wuxi.dev.zhi.com' \
  -H 'Pragma: no-cache' \
  -H 'Referer: http://unlimited.c.h5.shimin.mobile.v0.wuguan.xishan.wuxi.dev.zhi.com/' \
  -H 'User-Agent: Mozilla/5.0 (iPhone; CPU iPhone OS 18_5 like Mac OS X) AppleWebKit/605.1.15 (KHTML, like Gecko) Version/18.5 Mobile/15E148 Safari/604.1' \
  --data-raw '{"decisionId":"2130548898501509120","idNumber":"320205199001010015"}' \
  --insecure
**assistant [peer=gitlab.zhi.com-zhishu-estate-manage]**: 用户反馈是核心问题：请求连到服务了，但 `decisionRangeIds` 仍是空。先确认本机服务状态与这次请求是否真的落到本机新 jar（上一条启动命令被中断，需先核实）。

<!-- MEMORY_FIELDS
{
  "event_name": "decision_result_empty",
  "goal": "Record failed acceptance",
  "summary": "On 2026-12-09, the user reported that a gateway curl to `/v2.0/autonomy/AppDecision/getMaintainResult` for `decisionId=2130548898501509120` reached their service but still returned an empty `decisionRangeIds` result.",
  "ranges": "78-90",
  "source_extraction_id": "08c45e02e35d45adb5515a6730edba07",
  "version": 1,
  "memory_type": "events"
}
-->