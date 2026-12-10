package com.zhishu.autonomy.preparatoryGroup.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zhishu.autonomy.preparatoryGroup.domain.*;
import com.zhishu.flowable.api.domain.dto.ApprovalInfoDto;
import com.zhishu.flowable.api.domain.dto.SubmitInfoDto;

import java.util.List;

/**
 * 筹备组Service接口
 *
 * @author zhishu
 * @date 2023-11-09
 */
public interface PreparatoryGroupService extends IService<PreparatoryGroup> {

    /**
     * 查询筹备组列表
     * @param queryDto 筹备组查询对象
     * @return 筹备组列表
     */
    List<PreparatoryGroupVo> list(PreparatoryGroupQueryDto queryDto);

    /**
     * 分页查询筹备组列表
     * @param pageNum 页码
     * @param pageSize 每页数量
     * @param queryDto 筹备组查询对象
     * @return 筹备组列表
     */
    IPage<PreparatoryGroupListVo> page(Integer pageNum,Integer pageSize,PreparatoryGroupQueryDto queryDto);

    /**
     * 获取筹备组详细信息
     * @param preparatoryGroupId 主键
     * @return 筹备组详细信息
     */
    PreparatoryGroupVo getByPreparatoryGroupId(Long preparatoryGroupId);

    /**
     * 获取筹备组详细信息
     * @param complexId 主键
     * @return 筹备组详细信息
     */
    PreparatoryGroupVo getByComplexId(Long complexId);

    /**
     * 获取筹备组详细信息
     * @param preparatoryApplyId 主键
     * @return 筹备组详细信息
     */
    PreparatoryGroupVo getByPreparatoryApplyId(Long preparatoryApplyId);

   /**
     * 新增筹备组
     * @param preparatoryGroupDto 筹备组
     * @return 主键
     */
    Long add(PreparatoryGroupDto preparatoryGroupDto);

   /**
     * 修改筹备组
     * @param preparatoryGroupDto 筹备组
     * @return true:成功；false:失败
     */
    Boolean update(PreparatoryGroupDto preparatoryGroupDto);

    /**
     * 删除筹备组
     * @param preparatoryGroupIds 主键列表
     * @return true:成功；false:失败
     */
    Boolean deleteByIds(List<Long> preparatoryGroupIds);

    /**
     * 提交
     *
     * @param dto 审批对象
     * @return 结果
     */
    void submit(SubmitInfoDto dto);

    /**
     * 审批
     *
     * @param dto 审批对象
     * @return 结果
     */
    void approval(ApprovalInfoDto dto);
}
