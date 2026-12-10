package com.zhishu.autonomy.regulationChange.service;

import java.util.List;

import com.zhishu.autonomy.regulation.domain.RegulationListVo;
import com.zhishu.autonomy.regulation.domain.RegulationQueryDto;
import com.zhishu.autonomy.regulationChange.domain.*;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zhishu.flowable.api.domain.dto.ApprovalInfoDto;
import com.zhishu.flowable.api.domain.dto.SubmitInfoDto;

/**
 * 规则/规约变更Service接口
 *
 * @author zhishu
 * @date 2026-05-07
 */
public interface TRegulationChangeService extends IService<TRegulationChange> {

    /**
     * 查询规则/规约变更列表
     * @param queryDto 规则/规约变更查询对象
     * @return 规则/规约变更列表
     */
    List<TRegulationChangeListDto> list(TRegulationChangeQueryDto queryDto);

    /**
     * 分页查询规则/规约变更列表
     * @param pageNum 页码
     * @param pageSize 每页数量
     * @param queryDto 规则/规约变更查询对象
     * @return 规则/规约变更列表
     */
    IPage<TRegulationChangeListDto> page(Integer pageNum,Integer pageSize,TRegulationChangeQueryDto queryDto);

    /**
     * 获取规则/规约变更详细信息
     * @param platformTenantId 主键
     * @return 规则/规约变更详细信息
     */
    TRegulationChangeDto getByPlatformTenantId(Long platformTenantId);

    /**
     * 新增规则/规约变更
     * @param tRegulationChangeSaveDto 规则/规约变更
     * @return 主键
     */
    Long add(TRegulationChangeSaveDto tRegulationChangeSaveDto);

    /**
     * 修改规则/规约变更
     * @param tRegulationChangeSaveDto 规则/规约变更
     * @return true:成功；false:失败
     */
    Boolean update(TRegulationChangeSaveDto tRegulationChangeSaveDto);

    /**
     * 删除规则/规约变更
     * @param platformTenantIds 主键列表
     * @return true:成功；false:失败
     */
    Boolean deleteByIds(List<Long> platformTenantIds);

    /**
     * 提交
     *
     * @param dto
     */
    void submit(SubmitInfoDto dto);

    /**
     * 审批
     *
     * @param dto
     */
    void approval(ApprovalInfoDto dto);

    /**
     * 分页查询已备案规则/规约列表
     */
    IPage<RegulationListVo> finishedRegulationPage(Integer pageNum, Integer pageSize, FinishedRegulationQueryDto queryDto);
}
