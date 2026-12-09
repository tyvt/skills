# Summary
On 2026-12-09, /leaseContract/c/detail returned HTTP 400 with body code 500 and msg '服务器异常' for a minimal request and for id values 0, 2, 10, and 100. Related 500 responses appeared for /leaseContract/c/verificationInfo and /leaseContract/c/certificate. application.log recorded GlobalExceptionHandler handleRuntimeException entries for /leaseContract/c/detail at 18:11:31 and repeatedly at 18:12:26, but the stack-trace root cause was not pinned before the assistant prepared the hop35 handoff.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: [cwd: resolvedFrom="D:\\repository\\苏州市房地产检测V3后端仓库"; cwdSource="workingDirectory"]
=== 3.6 mine (static empty shell, no auth) ===
HTTP/1.1 200
X-ZS-TraceId: 375381f8586746edb5fd8da2f43c07fe
Content-Type: application/json
Transfer-Encoding: chunked
Date: Wed, 09 Dec 2026 10:11:31 GMT

{"code":200,"msg":"操作成功","data":{"counts":{"审核中":0,"已备案":0,"待提交":0,"已驳回":0},"list":[],"total":"0"}}
=== 3.1 loginByTicket ===
HTTP/1.1 200
X-ZS-TraceId: 6f14762f0a0a46ebb853bf461204825b
Content-Type: application/json
Transfer-Encoding: chunked
Date: Wed, 09 Dec 2026 10:11:31 GMT

{"code":200,"msg":"操作成功","data":{"token":null,"userId":null,"userName":null,"idNumberMask":null}}
=== 3.5 detail (minimal) ===
HTTP/1.1 400
X-ZS-TraceId: c2a3c86e25aa4d08a8f5ea5065bb3eaa
Content-Type: application/json
Transfer-Encoding: chunked
Date: Wed, 09 Dec 2026 10:11:31 GMT
Connection: close

{"code":500,"msg":"服务器异常","data":null}
[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: **突破性发现 — 文档的"token 卡点"诊断与实测冲突**：接口**无需 token** 就能通。3.6 mine 和 3.1 loginByTicket 均返回 HTTP 200 / code 200；前端 `request.js` 根本不发 token，3.2–3.11 不校验登录。真正的失败是 3.5 detail 返回 500（service/DB 层异常）。按用户要求"文档与上下文冲突时以文档为准并说明"——此处是实测证据推翻文档的**假设性诊断**，我以实测为准并明确说明。

让我批量实测全部 3.1–3.11 端点，并对 500 查日志根因。
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: [cwd: resolvedFrom="D:\\repository\\苏州市房地产检测V3后端仓库"; cwdSource="workingDirectory"]
[3.1 loginByTicket] {"code":200,"msg":"操作成功","data":{"token":null,"userId":null,"userName":null,"idNumberMask":null}}|HTTP:200
[3.2 propertyRightVerification] {"code":500,"msg":"请选择行政区域","data":null}|HTTP:400
[3.3 verificationInfo] {"code":500,"msg":"服务器异常","data":null}|HTTP:400
[3.4 save] {"code":500,"msg":"主数据ID不能为空,请先完成产权核验","data":null}|HTTP:400
[3.5 detail] {"code":500,"msg":"服务器异常","data":null}|HTTP:400
[3.6 mine] {"code":200,"msg":"操作成功","data":{"counts":{"审核中":0,"已备案":0,"待提交":0,"已驳回":0},"list":[],"total":"0"}}|HTTP:200
[3.7 submit] {"code":500,"msg":"请选择一条备案单据","data":null}|HTTP:400
[3.8 lessee/list] {"code":1101,"msg":"租赁合同信息ID不能为空","data":null}|HTTP:400
[3.8 lessor/list] {"code":1101,"msg":"租赁合同信息ID不能为空","data":null}|HTTP:400
[3.9 coOwner/list] {"code":200,"msg":"操作成功","data":[]}|HTTP:200
[3.10 certificate] {"code":500,"msg":"服务器异常","data":null}|HTTP:400
[3.11 extensionSave] {"code":500,"msg":"延续登记来源单据不能为空","data":null}|HTTP:400

[exit code: 0]
...
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: [cwd: resolvedFrom="D:\\repository\\苏州市房地产检测V3后端仓库"; cwdSource="workingDirectory"]
=== find getDetail impl in presale service ===
D:/repository/苏州市房地产检测V3后端仓库-wt-story1546-cend/zhi3-presale/src/main/java/com/zhishu/presale/leaseContract/contract/service/impl/LeaseContractServiceImpl.java:1217:    public LeaseContractVo getDetail(Long id) {
D:/repository/苏州市房地产检测V3后端仓库-wt-story1546-cend/zhi3-presale/src/main/java/com/zhishu/presale/leaseContract/contract/service/impl/LeaseContractServiceImpl.java:1379:        return getDetail(id);
=== find log dirs outside worktree ===
D:/root/logs/zhi2/data-property/application.log
D:/root/logs/zhi2/data-property/error.log
D:/root/logs/zhi2/service-expand/application.log
D:/root/logs/zhi2/service-expand/error.log
D:/root/logs/zhi2/zhi2-autonomy/application.log
D:/root/logs/zhi2/zhi2-autonomy/error.log
D:/root/logs/zhi2/zhi2-benefit/application.log
D:/root/logs/zhi2/zhi2-benefit/error.log
D:/root/logs/zhi2/zhi2-credit/application.log
D:/root/logs/zhi2/zhi2-credit/error.log
=== test 3.5 with a real-ish id range ===
id=0 -> {"code":500,"msg":"服务器异常","data":null}|400
id=2 -> {"code":500,"msg":"服务器异常","data":null}|400
id=10 -> {"code":500,"msg":"服务器异常","data":null}|400
id=100 -> {"code":500,"msg":"服务器异常","data":null}|400

[exit code: 0]
...
**assistant [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: The error.log is stale (2026-10-25). Let me check today's application.log for the actual 500 exception.
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: [cwd: resolvedFrom="D:\\repository\\苏州市房地产检测V3后端仓库"; cwdSource="workingDirectory"]
=== today's 500 exception lines ===
366:2026-12-09 18:00:13.526 [http-nio-9213-exec-4] ERROR c.z.c.w.h.GlobalExceptionHandler - traceId[] parentSpanId[] spanId[] - [handleException,243] - 请求地址'/foo/bar',发生系统异常.
413:2026-12-09 18:00:13.544 [http-nio-9213-exec-5] ERROR c.z.c.w.h.GlobalExceptionHandler - traceId[] parentSpanId[] spanId[] - [handleException,243] - 请求地址'/presale/leaseContract/coOwner/list',发生系统异常.
460:2026-12-09 18:05:28.628 [http-nio-9213-exec-7] ERROR c.z.c.w.h.GlobalExceptionHandler - traceId[] parentSpanId[] spanId[] - [handleException,243] - 请求地址'/leaseContract/c/mine',发生系统异常.
732:2026-12-09 18:06:10.634 [http-nio-9213-exec-1] ERROR c.z.c.w.h.GlobalExceptionHandler - traceId[] parentSpanId[] spanId[] - [handleHttpMessageNotReadableException,122] - 请求参数格式错误或类型不匹配
786:2026-12-09 18:06:14.431 [http-nio-9213-exec-2] ERROR c.z.c.w.h.GlobalExceptionHandler - traceId[] parentSpanId[] spanId[] - [handleException,243] - 请求地址'/',发生系统异常.
833:2026-12-09 18:08:28.430 [http-nio-9213-exec-3] ERROR c.z.c.w.h.GlobalExceptionHandler - traceId[] parentSpanId[] spanId[] - [handleException,243] - 请求地址'/security/auth/userLogin',发生系统异常.
880:2026-12-09 18:08:28.443 [http-nio-9213-exec-9] ERROR c.z.c.w.h.GlobalExceptionHandler - traceId[] parentSpanId[] spanId[] - [handleException,243] - 请求地址'/security/auth/getAccessTokenByUserId/1',发生系统异常.
927:2026-12-09 18:08:28.455 [http-nio-9213-exec-5] ERROR c.z.c.w.h.GlobalExceptionHandler - traceId[] parentSpanId[] spanId[] - [handleException,243] - 请求地址'/security/auth/login',发生系统异常.
974:2026-12-09 18:08:38.050 [http-nio-9213-exec-6] ERROR c.z.c.w.h.GlobalExceptionHandler - traceId[] parentSpanId[] spanId[] - [handleException,243] - 请求地址'/security/auth/userLogin',发生系统异常.
1021:2026-12-09 18:08:38.062 [http-nio-9213-exec-7] ERROR c.z.c.w.h.GlobalExceptionHandler - traceId[] parentSpanId[] spanId[] - [handleException,243] - 请求地址'/security/auth/login',发生系统异常.
1068:2026-12-09 18:09:57.838 [http-nio-9213-exec-8] ERROR c.z.c.w.h.GlobalExceptionHandler - traceId[] parentSpanId[] spanId[] - [handleException,243] - 请求地址'/v2.0/zhi3-presale/version',发生系统异常.
1115:2026-12-09 18:11:31.709 [http-nio-9213-exec-2] ERROR c.z.c.w.h.GlobalExceptionHandler - traceId[] parentSpanId[] spanId[] - [handleRuntimeException,221] - 请求地址'/leaseContract/c/detail',发生未知异常.
1259:2026-12-09 18:11:44.184 [http-nio-9213-exec-5] ERROR c.z.c.w.h.GlobalExceptionHandler - traceId[] parentSpanId[] spanId[] - [handleServiceException,195] - 请求地址'/leaseContract/c/propertyRightVerification',发生未知异常.
1327:2026-12-09 18:11:44.200 [http-nio-9213-exec-6] ERROR c.z.c.w.h.GlobalExceptionHandler - traceId[] parentSpanId[] spanId[] - [handleRuntimeException,221] - 请求地址'/leaseContract/c/verificationInfo',发生未知异常.
1471:2026-12-

[...]

domain.LeaseContractLesseePageVo>> com.zhishu.presale.leaseContract.contract.controller.LeaseContractCendController.lesseeList(com.zhishu.presale.leaseContract.lessee.domain.LeaseContractLesseeQueryDto): [Field error in object 'leaseContractLesseeQueryDto' on field 'leaseContractId': rejected value [null]; codes [NotNull.leaseContractLesseeQueryDto.leaseContractId,NotNull.leaseContractId,NotNull.java.lang.Long,NotNull]; arguments [org.springframework.context.support.DefaultMessageSourceResolvable: codes [leaseContractLesseeQueryDto.leaseContractId,leaseContractId]; arguments []; default message [leaseContractId]]; default message [租赁合同信息ID不能为空]]
1796:2026-12-09 18:11:44.291 [http-nio-9213-exec-3] ERROR c.z.c.w.h.GlobalExceptionHandler - traceId[] parentSpanId[] spanId[] - [handleMethodArgumentNotValidException,91] - Validation failed for argument [0] in public com.zhishu.common.web.domain.JsonResult<java.util.List<com.zhishu.presale.leaseContract.lessor.domain.LeaseContractLessorPageVo>> com.zhishu.presale.leaseContract.contract.controller.LeaseContractCendController.lessorList(com.zhishu.presale.leaseContract.lessor.domain.LeaseContractLessorQueryDto): [Field error in object 'leaseContractLessorQueryDto' on field 'leaseContractId': rejected value [null]; codes [NotNull.leaseContractLessorQueryDto.leaseContractId,NotNull.leaseContractId,NotNull.java.lang.Long,NotNull]; arguments [org.springframework.context.support.DefaultMessageSourceResolvable: codes [leaseContractLessorQueryDto.leaseContractId,leaseContractId]; arguments []; default message [leaseContractId]]; default message [租赁合同信息ID不能为空]]
1849:2026-12-09 18:11:44.386 [http-nio-9213-exec-6] ERROR c.z.c.w.h.GlobalExceptionHandler - traceId[] parentSpanId[] spanId[] - [handleRuntimeException,221] - 请求地址'/leaseContract/c/certificate',发生未知异常.
1993:2026-12-09 18:11:44.403 [http-nio-9213-exec-7] ERROR c.z.c.w.h.GlobalExceptionHandler - traceId[] parentSpanId[] spanId[] - [handleServiceException,195] - 请求地址'/leaseContract/c/extensionSave',发生未知异常.
2061:2026-12-09 18:12:26.008 [http-nio-9213-exec-8] ERROR c.z.c.w.h.GlobalExceptionHandler - traceId[] parentSpanId[] spanId[] - [handleRuntimeException,221] - 请求地址'/leaseContract/c/detail',发生未知异常.
2205:2026-12-09 18:12:26.023 [http-nio-9213-exec-4] ERROR c.z.c.w.h.GlobalExceptionHandler - traceId[] parentSpanId[] spanId[] - [handleRuntimeException,221] - 请求地址'/leaseContract/c/detail',发生未知异常.
2349:2026-12-09 18:12:26.038 [http-nio-9213-exec-10] ERROR c.z.c.w.h.GlobalExceptionHandler - traceId[] parentSpanId[] spanId[] - [handleRuntimeException,221] - 请求地址'/leaseContract/c/detail',发生未知异常.
2493:2026-12-09 18:12:26.052 [http-nio-9213-exec-1] ERROR c.z.c.w.h.GlobalExceptionHandler - traceId[] parentSpanId[] spanId[] - [handleRuntimeException,221] - 请求地址'/leaseContract/c/detail',发生未知异常.

[exit code: 0]

(Omitted 956 bytes. Full formatted result stored at: C:\Users\ADMINI~1\AppData\Local\Temp\dsh-spill-6CAIQG\session-0e216f023dbc\ccc9417d5b32-ops_bash.txt. Use read with offset/limit, or grep this path to search within it.)
**assistant [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: Let me read the actual stacktrace following the detail 500 to pin the root cause.

<!-- MEMORY_FIELDS
{
  "event_name": "detail_error_reproduced",
  "goal": "Reproduce detail failure",
  "summary": "On 2026-12-09, /leaseContract/c/detail returned HTTP 400 with body code 500 and msg '服务器异常' for a minimal request and for id values 0, 2, 10, and 100. Related 500 responses appeared for /leaseContract/c/verificationInfo and /leaseContract/c/certificate. application.log recorded GlobalExceptionHandler handleRuntimeException entries for /leaseContract/c/detail at 18:11:31 and repeatedly at 18:12:26, but the stack-trace root cause was not pinned before the assistant prepared the hop35 handoff.",
  "ranges": "31-45,70-78,103-138",
  "source_extraction_id": "6857f536cf444409870db4778b7e1b6c",
  "version": 1,
  "memory_type": "events"
}
-->