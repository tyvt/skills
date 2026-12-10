package com.zhishu.autonomy.preparatoryApply.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zhishu.autonomy.preparatoryApply.domain.*;
import com.zhishu.flowable.api.domain.dto.ApprovalInfoDto;
import com.zhishu.flowable.api.domain.dto.SubmitInfoDto;

import java.util.List;

/**
 * 业主大会筹建申请Service接口
 *
 * @author zhishu
 * @date 2023-12-12
 */
public interface PreparatoryApplyService extends IService<PreparatoryApply> {

    /**
     * 查询业主大会筹建申请列表
     * @param queryDto 业主大会筹建申请查询对象
     * @return 业主大会筹建申请列表
     */
    List<PreparatoryApplyListDto> list(PreparatoryApplyQueryDto queryDto);

    /**
     * 分页查询业主大会筹建申请列表
     * @param pageNum 页码
     * @param pageSize 每页数量
     * @param queryDto 业主大会筹建申请查询对象
     * @return 业主大会筹建申请列表
     */
    IPage<PreparatoryApplyListDto> page(Integer pageNum,Integer pageSize,PreparatoryApplyQueryDto queryDto);

    /**
     * 获取业主大会筹建申请详细信息
     * @param preparatoryApplyId 主键
     * @return 业主大会筹建申请详细信息
     */
    PreparatoryApplyDto getByPreparatoryApplyId(Long preparatoryApplyId);

    /**
     * 新增业主大会筹建申请
     * @param preparatoryApplySaveDto 业主大会筹建申请
     * @return 主键
     */
    Long add(PreparatoryApplySaveDto preparatoryApplySaveDto);

    /**
     * 修改业主大会筹建申请
     * @param preparatoryApplySaveDto 业主大会筹建申请
     * @return true:成功；false:失败
     */
    Boolean update(PreparatoryApplySaveDto preparatoryApplySaveDto);

    /**
     * 删除业主大会筹建申请
     * @param preparatoryApplyIds 主键列表
     * @return true:成功；false:失败
     */
    Boolean deleteByIds(List<Long> preparatoryApplyIds);

    /**
     * 提交
     */
    void submit(SubmitInfoDto dto);

    /**
     * 审核
     */
    void approval(ApprovalInfoDto dto);
}
