package com.zhishu.autonomy.preparatoryRange.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zhishu.autonomy.decisionRange.domain.BuildingFloorVo;
import com.zhishu.autonomy.preparatoryRange.domain.*;
import com.zhishu.property.api.building.domain.BuildingMenuVo;
import com.zhishu.property.api.building.domain.BuildingQueryDto;

import java.util.List;

/**
 * 筹建范围;(t_preparatory_range)表服务接口
 *
 * @author : zhishu
 * @date : 2025-1-15
 */
public interface PreparatoryRangeService extends IService<PreparatoryRange> {

    /**
     * 查询筹建范围列表
     *
     * @param queryDto 筹建范围查询对象
     * @return 筹建范围列表
     */
    List<PreparatoryRangeListDto> list(PreparatoryRangeQueryDto queryDto);

    /**
     * 分页查询筹建范围列表
     *
     * @param pageNum  页码
     * @param pageSize 每页数量
     * @param queryDto 筹建范围查询对象
     * @return 筹建范围列表
     */
    IPage<PreparatoryRangeListDto> page(Integer pageNum, Integer pageSize, PreparatoryRangeQueryDto queryDto);

    /**
     * 获取筹建范围详细信息
     *
     * @param preparatoryRangeId 主键
     * @return 筹建范围详细信息
     */
    PreparatoryRangeDto getByPreparatoryRangeId(Long preparatoryRangeId);

    /**
     * 新增筹建范围
     *
     * @param saveDto 筹建范围
     * @return 主键
     */
    Long add(PreparatoryRangeSaveDto saveDto);

    /**
     * 新增筹建范围
     *
     * @param batchSaveDto 筹建范围
     */
    void batchAdd(PreparatoryRangeBatchSaveDto batchSaveDto);

    /**
     * 修改筹建范围
     *
     * @param saveDto 筹建范围
     * @return true:成功；false:失败
     */
    Boolean update(PreparatoryRangeSaveDto saveDto);

    /**
     * 删除筹建范围
     *
     * @param preparatoryRangeIds 主键列表
     * @return true:成功；false:失败
     */
    Boolean deleteByIds(List<Long> preparatoryRangeIds);

    /**
     * 获取楼盘信息
     * @param preparatoryApplyId
     * @return
     */
    List<BuildingFloorVo> listBuildingFloorVoForPreparatoryRange(Long preparatoryApplyId);

    /**
     * 根据筹建申请 获取筹建范围-楼幢信息
     * @param preparatoryApplyId
     * @param keyWord
     * @return
     */
    IPage<BuildingMenuVo> applyBuildTreeList(Integer pageNum, Integer pageSize, Long preparatoryApplyId, String keyWord);
}