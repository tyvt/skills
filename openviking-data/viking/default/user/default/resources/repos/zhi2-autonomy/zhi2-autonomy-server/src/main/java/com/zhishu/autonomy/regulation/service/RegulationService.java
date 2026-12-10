package com.zhishu.autonomy.regulation.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zhishu.autonomy.regulation.domain.*;
import com.zhishu.flowable.api.domain.dto.ApprovalInfoDto;
import com.zhishu.flowable.api.domain.dto.SubmitInfoDto;
import com.zhishu.autonomy.publicity.domain.PublicityInfo;

import java.util.List;

/**
 * 规则/规约Service接口
 *
 * @author zhishu
 * @date 2023-11-09
 */
public interface RegulationService extends IService<Regulation> {

    /**
     * 查询规则/规约列表
     *
     * @param queryDto 规则/规约查询对象
     * @return 规则/规约列表
     */
    List<RegulationVo> list(RegulationQueryDto queryDto);

    /**
     * 分页查询规则/规约列表
     *
     * @param pageNum  页码
     * @param pageSize 每页数量
     * @param queryDto 规则/规约查询对象
     * @return 规则/规约列表
     */
    IPage<RegulationListVo> page(Integer pageNum, Integer pageSize, RegulationQueryDto queryDto);

    /**
     * 获取规则/规约详细信息
     *
     * @param regulationId 主键
     * @return 规则/规约详细信息
     */
    RegulationVo getByRegulationId(Long regulationId);

    /**
     * 根据小区查询
     * @param complexId
     * @param regulationType
     * @return
     */
    RegulationVo getByComplexIdAndRegulationType(Long complexId, String regulationType);

    /**
     * 查询最新
     *
     * @param queryDto 主键
     * @return 规则/规约详细信息
     */
    RegulationVo getLatest(RegulationQueryDto queryDto);

    /**
     * 新增规则/规约
     *
     * @param regulationDto 规则/规约
     * @return 主键
     */
    Long add(RegulationDto regulationDto);

    /**
     * 修改规则/规约
     *
     * @param regulationDto 规则/规约
     * @return true:成功；false:失败
     */
    Long update(RegulationDto regulationDto);

    /**
     * 修改规则/规约
     *
     * @param regulationId 公示
     * @param publicityInfo 公示
     * @return true:成功；false:失败
     */
    Boolean updateByPublicity(Long regulationId, PublicityInfo publicityInfo);

    /**
     * 删除规则/规约
     *
     * @param regulationIds 主键列表
     * @return true:成功；false:失败
     */
    Boolean deleteByIds(List<Long> regulationIds);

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

    /**
     * 创建表决
     * @param dto
     * @return
     */
    Long decision(RegulationDecision dto);
}
