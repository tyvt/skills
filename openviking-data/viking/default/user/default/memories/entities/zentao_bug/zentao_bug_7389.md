# Zentao Bug 7389（记录）

Agency account change saved an unchanged masked contact phone that was wrongly validated as a mobile number; by 2026-12-10 root cause, fix, 提交 and real-device 验证 were complete, with Zentao DB write-back pending handoff continuation.

## Basic Information
- Bug 7389, type codeerror, severity 3, status active (still active when queried 2026-12-10); title: 【苏州房产客测环境】经纪机构账号变更时，联系电话未做任何修改，但保存时脱敏的手机号校验了格式错误.
- Opened by zhunan (openedBy=zhunan), assigned to tiany (assignedTo=tiany), opened 2026-12-08 18:06:20; product=7, project=200, execution=201.

## Symptoms, Expectations and Root Cause
- Reproduce at 经纪机构管理 → 机构基本信息: account change then save without changing contact phone; legal person phone shows masked 136****5155 and save shows red-box error 「请输入正确的联系电话」; expected a normal save without validating a masked phone when unchanged.
- Root cause: on the B-end 变更编辑 save, the legal person phone still carries the backend masked value (e.g. 135****2217) but is validated as plaintext mobile format, showing 「请输入正确的法定代表人联系电话」.

## Fix, Verification and Commit (2026-12-10)
- Fix: zhi2-web-admin `src/views/toB/agencyRecord/detail.vue` added `contactPhoneValidator` to skip format validation when the value equals the `originForm`/`beforeForm` original (same approach as companyRecordAgency/change/detail).
- Verification: local 8098 (dist, proxy 9002), institution 91110000375690917W; 经纪机构管理 → 机构基本信息 → 变更 → 编辑, save with unchanged masked phone, no phone error, 「操作成功」 shown.
- Commit: submodule `8cbb1b214` "fix(toB): skip phone format validation for unchanged masked legal person phone"; parent repo gitlink updated.

## Evidence, Attachments and 交接
- Bug attachment fileID 26337 (1b2649a60d9f5aa77839e2d46bac5825a056d8f742c0d6e7ccff9ab483efd560.png) cached at D:/禅道附件/bug/7389/; 验证 screenshot `C:\Users\Administrator\AppData\Local\Temp\bug7389-verify-save-success-20261210-181335.png` uploaded 2026-12-10 via `zentao_upload.py --object-type bug --object-id 7389` giving fileID 26743 (png).
- Screenshot page: 苏州市房地产综合服务平台 → 经纪机构管理 → 机构基本信息; USCC 913205081448095666, enterprise 测试经纪机构_20261208144809, district 姑苏区; change form legal person ID 3**************51 (masked), company phone 0512-52547790.
- Prepared new-Zentao (DBX connection_name=新禅道) DB transaction write-back: zt_bug set status=resolved, resolution=fixed, resolvedBuild='trunk', resolvedBy='tiany', assignedTo back to openedBy=zhunan; zt_action comment with root cause/fix/验证/提交 and inline `{26743.png}`, files='26743'; update zt_file objectType='bug', objectID=7389 to attach.
- P0 session-handoff triggered on cost limit; DB write-back unfinished and pending the next hop; workdir D:\repository\苏州市房地产监测V3.
- Hop8 handoff (2026-12-10): chain_id=bug7389-phone-masked-validation, doc `D:\plan\苏州市房地产监测V3\HANDOFF-CHAIN-bug7389-phone-masked-validation-hop8-20261210-1824.md`; new session `session-c0f91228-716e-4638-86bf-8017e0461e17` scheduled 2026-12-10T18:27:00+08:00 (DTSTART;TZID=Asia/Shanghai:20261210T182700, RRULE:FREQ=DAILY;COUNT=1, status active, new_once, agentPreset standard), cwd D:\repository\苏州市房地产监测V3; goal: read section 9 and continue, first report the received goal and todos, do not re-run completed items, complete Zentao #7389 DB transaction write-back (attachment 26743 already uploaded).


<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7389",
  "source_extraction_id": "c748929701834595b1186a37ddde10d2",
  "version": 3,
  "memory_type": "entities"
}
-->