package com.zhishu.autonomy.ownerCandidateApply.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zhishu.autonomy.decisionRange.domain.BuildingFloorVo;
import com.zhishu.autonomy.ownerCandidateApply.domain.*;
import com.zhishu.flowable.api.domain.dto.ApprovalInfoDto;
import com.zhishu.flowable.api.domain.dto.SubmitInfoDto;

import java.util.List;

/**
 * 业代报名Service接口
 *
 * @author zhishu
 * @date 2023-11-09
 */
public interface OwnerCandidateApplyService extends IService<OwnerCandidateApply> {

    /**
     * 查询业代报名列表
     *
     * @param queryDto 业代报名查询对象
     * @return 业代报名列表
     */
    List<OwnerCandidateApplyVo> list(OwnerCandidateApplyQueryDto queryDto);

    /**
     * 查询业代报名列表
     *
     * @param collectIds 业代报名查询对象
     * @return 业代报名列表
     */
    List<OwnerCandidateApplyVo> listByCollectIds(List<Long> collectIds);

    /**
     * 分页查询业代报名列表
     *
     * @param pageNum  页码
     * @param pageSize 每页数量
     * @param queryDto 业代报名查询对象
     * @return 业代报名列表
     */
    IPage<OwnerCandidateApplyListVo> page(Integer pageNum, Integer pageSize, OwnerCandidateApplyQueryDto queryDto);

    /**
     * 根据id列表查询分页
     * @param pageNum
     * @param pageSize
     * @param applyIds
     * @return
     */
    IPage<OwnerCandidateApplyListVo> pageByIds(Integer pageNum, Integer pageSize, List<Long> applyIds);

    /**
     * 根据id列表查询所有数据列表
     * @param applyIds
     * @return
     */
    List<OwnerCandidateApplyListVo> listAllByIds(List<Long> applyIds);

    /**
     * 获取业代报名详细信息
     *
     * @param candidateApplyId 主键
     * @return 业代报名详细信息
     */
    OwnerCandidateApplyVo getByCandidateApplyId(Long candidateApplyId);

    /**
     * 根据公告Id查询征集
     * @param msgId
     * @return
     */
    OwnerCandidateApplyVo getByMsgId(Long msgId);

    /**
     * 新增业代报名
     *
     * @param ownerCandidateApplyDto 业代报名
     * @return 主键
     */
    Long add(OwnerCandidateApplyDto ownerCandidateApplyDto);

    /**
     * 修改业代报名
     *
     * @param ownerCandidateApplyDto 业代报名
     * @return true:成功；false:失败
     */
    Boolean update(OwnerCandidateApplyDto ownerCandidateApplyDto);

    /**
     * 撤回
     * @param ownerCandidateApplyDto
     * @return
     */
    Boolean updateApplyState(OwnerCandidateApplyDto ownerCandidateApplyDto);

    /**
     * 删除业代报名
     *
     * @param candidateApplyIds 主键列表
     * @return true:成功；false:失败
     */
    Boolean deleteByIds(List<Long> candidateApplyIds);

    /**
     * 提交
     */
    void submit(SubmitInfoDto dto);

    /**
     * 审核
     */
    void approval(ApprovalInfoDto dto);

    List<BuildingFloorVo> listBuildingFloorVo(Long candidateCollectId);
}
