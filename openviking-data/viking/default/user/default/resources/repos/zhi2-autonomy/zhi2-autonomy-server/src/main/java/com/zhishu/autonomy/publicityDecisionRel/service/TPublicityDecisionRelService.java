package com.zhishu.autonomy.publicityDecisionRel.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zhishu.autonomy.publicityDecisionRel.domain.*;

import java.util.List;

/**
 * 公示决关系Service接口
 *
 * @author zhishu
 * @date 2026-01-13
 */
public interface TPublicityDecisionRelService extends IService<TPublicityDecisionRel> {

    /**
     * 查询公示决关系列表
     * @param queryDto 公示决关系查询对象
     * @return 公示决关系列表
     */
    List<TPublicityDecisionRelListDto> list(TPublicityDecisionRelQueryDto queryDto);

    /**
     * 分页查询公示决关系列表
     * @param pageNum 页码
     * @param pageSize 每页数量
     * @param queryDto 公示决关系查询对象
     * @return 公示决关系列表
     */
    IPage<TPublicityDecisionRelListDto> page(Integer pageNum,Integer pageSize,TPublicityDecisionRelQueryDto queryDto);

    /**
     * 获取公示决关系详细信息
     * @param platformTenantId 主键
     * @return 公示决关系详细信息
     */
    TPublicityDecisionRelDto getByPlatformTenantId(Long platformTenantId);

    /**
     * 新增公示决关系
     * @param tPublicityDecisionRelSaveDto 公示决关系
     * @return 主键
     */
    Long add(TPublicityDecisionRelSaveDto tPublicityDecisionRelSaveDto);

}
