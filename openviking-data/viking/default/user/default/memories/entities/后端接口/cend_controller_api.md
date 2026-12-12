# LeaseContractCendController 接口行为
LeaseContractCendController 在 Story1546 C 端提供核验、暂存、详情、我的备案、提交和承租方相关接口，2026-12-11 已核对行为。

## 核验与暂存
- `/leaseContract/c/propertyRightVerification` 调外部 BDC 核验并建档（BIZ_STATE=0，返回 leaseContractId）。
- `/verificationInfo` 按 id 回填房源信息。
- `/save` 分步暂存并对同一 BIZ_STATE=0 单据局部 upsert。
- 控制器 L114-119 `/save`：currentUserId() 写入 applicantUserId 后调用 leaseContractService.save(dto) 返回 id，注释要求保持 BIZ_STATE=0。

## 详情与进度
- `/detail` 返回备案详情与提交申请→系统受理→区县审核→备案完成四步进度。
- 控制器 L125-134 调 leaseContractService.getDetail(dto.getId())，copyProperties 到 CendDetailVo，再 setStatusLabel、buildProgress。

## 我的备案与提交
- 控制器 L141-144 `/mine`（3.6 我的备案申请列表·四态统计；注释称 B2 深化按 APPLICANT_USER_ID 隔离完整统计与筛选、当前返回空壳统计保证接口可用）调 leaseContractService.mine(dto)。
- 控制器 L149-153 `/submit` 调 leaseContractService.submit(dto) 返回 true。
- `POST /leaseContract/c/mine` 返回 code=200；applyDate 已按设计返回 yyyy-MM-dd（如 2026-10-12），不再带 ISO 时区。

## 承租方接口
- 控制器 L156-169 承租方(3.8)：`/lessee/list` 调 lesseeService.page(dto) 返回 records。
- `/lessee/add` 调 lesseeService.add(dto)。
- `/lessee/update` 调 lesseeService.update(dto)。


<!-- MEMORY_FIELDS
{
  "category": "后端接口",
  "name": "cend_controller_api",
  "source_extraction_id": "f45031adcbb34bda9f57a06e11abd3b7",
  "version": 1,
  "memory_type": "entities"
}
-->