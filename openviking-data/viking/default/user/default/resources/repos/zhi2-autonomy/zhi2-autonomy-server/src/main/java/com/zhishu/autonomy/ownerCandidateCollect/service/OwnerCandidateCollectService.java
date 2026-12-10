package com.zhishu.autonomy.ownerCandidateCollect.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zhishu.autonomy.ownerCandidateCollect.domain.*;
import com.zhishu.flowable.api.domain.dto.ApprovalInfoDto;
import com.zhishu.flowable.api.domain.dto.SubmitInfoDto;

import java.util.List;

/**
 * 业主候选人征集Service接口
 *
 * @author zhishu
 * @date 2023-11-21
 */
public interface OwnerCandidateCollectService extends IService<OwnerCandidateCollect> {

    /**
     * 查询业主候选人征集列表
     * @param queryDto 业主候选人征集查询对象
     * @return 业主候选人征集列表
     */
    List<OwnerCandidateCollectVo> list(OwnerCandidateCollectQueryDto queryDto);

    /**
     * 分页查询业主候选人征集列表
     * @param pageNum 页码
     * @param pageSize 每页数量
     * @param queryDto 业主候选人征集查询对象
     * @return 业主候选人征集列表
     */
    IPage<OwnerCandidateCollectListVo> page(Integer pageNum, Integer pageSize, OwnerCandidateCollectQueryDto queryDto);

    /**
     * 分页查询业主候选人征集列表
     * @param pageNum 页码
     * @param pageSize 每页数量
     * @param queryDto 业主候选人征集查询对象
     * @return 业主候选人征集列表
     */
    IPage<OwnerCandidateCollectListVo> pageFinished(Integer pageNum, Integer pageSize, OwnerCandidateCollectQueryDto queryDto);

    /**
     * 获取业主候选人征集详细信息
     * @param candidateCollectId 主键
     * @return 业主候选人征集详细信息
     */
    OwnerCandidateCollectVo getByCandidateCollectId(Long candidateCollectId);

    /**
     * 根据公告Id查询征集
     * @param msgId
     * @return
     */
    OwnerCandidateCollectVo getByMsgId(Long msgId);

    /**
     * 根据筹建申请查询最新完成
     * @param preparatoryApplyId
     * @param businessType
     * @return
     */
    OwnerCandidateCollectVo getLatestByPreparatoryApplyId(Long preparatoryApplyId, String businessType);

   /**
     * 新增业主候选人征集
     * @param ownerCandidateCollectDto 业主候选人征集
     * @return 主键
     */
    Long add(OwnerCandidateCollectDto ownerCandidateCollectDto);

   /**
     * 修改业主候选人征集
     * @param ownerCandidateCollectDto 业主候选人征集
     * @return true:成功；false:失败
     */
    Boolean update(OwnerCandidateCollectDto ownerCandidateCollectDto);

    /**
     * 删除业主候选人征集
     * @param candidateCollectIds 主键列表
     * @return true:成功；false:失败
     */
    Boolean deleteByIds(List<Long> candidateCollectIds);

    /**
     * 提交
     */
    void submit(SubmitInfoDto dto);

    /**
     * 审核
     */
    void approval(ApprovalInfoDto dto);
}
