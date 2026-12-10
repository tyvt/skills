package com.zhishu.autonomy.ownerCandidateConfirm.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zhishu.autonomy.ownerCandidateApply.domain.OwnerCandidateApplyListVo;
import com.zhishu.autonomy.ownerCandidateConfirm.domain.*;
import com.zhishu.flowable.api.domain.dto.ApprovalInfoDto;
import com.zhishu.flowable.api.domain.dto.SubmitInfoDto;
import com.zhishu.autonomy.publicity.domain.PublicityInfo;

import java.util.List;

/**
 * 业主候选人征集确认Service接口
 *
 * @author zhishu
 * @date 2023-11-23
 */
public interface OwnerCandidateConfirmService extends IService<OwnerCandidateConfirm> {

    /**
     * 查询业主候选人征集确认列表
     * @param queryDto 业主候选人征集确认查询对象
     * @return 业主候选人征集确认列表
     */
    List<OwnerCandidateConfirmVo> list(OwnerCandidateConfirmQueryDto queryDto);

    /**
     * 查询已关联确认单
     * @param businessIds
     * @return
     */
    List<OwnerCandidateConfirm> listByBusinessIds(List<Long> businessIds);

    /**
     * 分页查询业主候选人征集确认列表
     * @param pageNum 页码
     * @param pageSize 每页数量
     * @param queryDto 业主候选人征集确认查询对象
     * @return 业主候选人征集确认列表
     */
    IPage<OwnerCandidateConfirmListVo> page(Integer pageNum, Integer pageSize, OwnerCandidateConfirmQueryDto queryDto);

    /**
     * 查询选定候选人分页
     * @param pageNum
     * @param pageSize
     * @param candidateConfirmId
     * @return
     */
    IPage<OwnerCandidateApplyListVo> pageApply(Integer pageNum, Integer pageSize, Long candidateConfirmId);

    /**
     * 获取业主候选人征集确认详细信息
     * @param candidateConfirmId 主键
     * @return 业主候选人征集确认详细信息
     */
    OwnerCandidateConfirmVo getByCandidateConfirmId(Long candidateConfirmId);

    /**
     * 根据关联的业务id查询
     * @param businessId
     * @return
     */
    OwnerCandidateConfirm getByBusinessId(Long businessId);

   /**
     * 新增业主候选人征集确认
     * @param ownerCandidateConfirmDto 业主候选人征集确认
     * @return 主键
     */
    Long add(OwnerCandidateConfirmDto ownerCandidateConfirmDto);

    /**
     * 征集确认添加人选
     * @param addApplyDto
     * @return
     */
    Long addByApply(OwnerCandidateConfirmApplyDto addApplyDto);

   /**
     * 修改业主候选人征集确认
     * @param ownerCandidateConfirmDto 业主候选人征集确认
     * @return true:成功；false:失败
     */
    Boolean update(OwnerCandidateConfirmDto ownerCandidateConfirmDto);

    /**
     * 公示修改确认单
     *
     * @param candidateConfirmId
     * @param publicityInfo 公示
     * @return true:成功；false:失败
     */
    Boolean updateByPublicity(Long candidateConfirmId, PublicityInfo publicityInfo);

    /**
     * 删除业主候选人征集确认
     * @param candidateConfirmIds 主键列表
     * @return true:成功；false:失败
     */
    Boolean deleteByIds(List<Long> candidateConfirmIds);

    /**
     * 删除征集确认候选人列表
     * @param deleteApplyDto
     * @return
     */
    Boolean deleteApply(OwnerCandidateConfirmApplyDto deleteApplyDto);

    /**
     * 提交
     */
    void submit(SubmitInfoDto dto);

    /**
     * 审核
     */
    void approval(ApprovalInfoDto dto);
}
