package com.zhishu.autonomy.preparatoryMember.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zhishu.autonomy.ownerCandidateConfirm.domain.OwnerCandidateConfirmApplyDto;
import com.zhishu.autonomy.preparatoryMember.domain.*;

import java.util.List;

/**
 * 筹备组成员Service接口
 *
 * @author zhishu
 * @date 2023-11-09
 */
public interface PreparatoryMemberService extends IService<PreparatoryMember> {

    /**
     * 查询筹备组成员列表
     * @param queryDto 筹备组成员查询对象
     * @return 筹备组成员列表
     */
    List<PreparatoryMemberVo> list(PreparatoryMemberQueryDto queryDto);

    /**
     * 查询筹备组成员列表
     * @param candidateConfirmIds 筹备组成员查询对象
     * @return 筹备组成员列表
     */
    List<PreparatoryMemberVo> listByCandidateConfirmIds(List<Long> candidateConfirmIds);

    /**
     * 分页查询筹备组成员列表
     * @param pageNum 页码
     * @param pageSize 每页数量
     * @param queryDto 筹备组成员查询对象
     * @return 筹备组成员列表
     */
    IPage<PreparatoryMemberListVo> page(Integer pageNum,Integer pageSize,PreparatoryMemberQueryDto queryDto);

    /**
     * 获取筹备组成员详细信息
     * @param preparatoryMemberId 主键
     * @return 筹备组成员详细信息
     */
    PreparatoryMemberVo getByPreparatoryMemberId(Long preparatoryMemberId);

   /**
     * 新增筹备组成员
     * @param preparatoryMemberDto 筹备组成员
     * @return 主键
     */
    Long add(PreparatoryMemberDto preparatoryMemberDto);

    /**
     * 从候选征集批量新增
     * @param dto
     */
    void addByApply(OwnerCandidateConfirmApplyDto dto);

   /**
     * 修改筹备组成员
     * @param preparatoryMemberDto 筹备组成员
     * @return true:成功；false:失败
     */
    Boolean update(PreparatoryMemberDto preparatoryMemberDto);

    /**
     * 删除筹备组成员
     * @param preparatoryMemberIds 主键列表
     * @return true:成功；false:失败
     */
    Boolean deleteByIds(List<Long> preparatoryMemberIds);

    /**
     * 从候选征集批量删除
     * @param dto
     */
    void deleteByApply(OwnerCandidateConfirmApplyDto dto);
}
