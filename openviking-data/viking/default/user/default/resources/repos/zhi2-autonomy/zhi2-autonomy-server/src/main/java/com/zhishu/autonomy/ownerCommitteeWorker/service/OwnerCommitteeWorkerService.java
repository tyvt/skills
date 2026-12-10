package com.zhishu.autonomy.ownerCommitteeWorker.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zhishu.autonomy.ownerCommitteeWorker.domain.*;

import java.util.List;

/**
 * 业委会工作人员Service接口
 *
 * @author zhishu
 * @date 2023-08-07
 */
public interface OwnerCommitteeWorkerService extends IService<OwnerCommitteeWorker> {

    /**
     * 查询业委会工作人员列表
     * @param queryDto 业委会工作人员查询对象
     * @return 业委会工作人员列表
     */
    List<OwnerCommitteeWorkerVo> list(OwnerCommitteeWorkerQueryDto queryDto);

    /**
     * 分页查询业委会工作人员列表
     * @param pageNum 页码
     * @param pageSize 每页数量
     * @param queryDto 业委会工作人员查询对象
     * @return 业委会工作人员列表
     */
    IPage<OwnerCommitteeWorkerListVo> page(Integer pageNum, Integer pageSize, OwnerCommitteeWorkerQueryDto queryDto);


    /**
     * 根据ComplexId查询分页
     * @param pageNum
     * @param pageSize
     * @param complexId
     * @return
     */
    IPage<OwnerCommitteeWorkerListVo> pageByComplexId(Integer pageNum, Integer pageSize, Long complexId);

    /**
     * 获取业委会工作人员详细信息
     * @param committeeWorkerId 主键
     * @return 业委会工作人员详细信息
     */
    OwnerCommitteeWorkerVo getByCommitteeWorkerId(Long committeeWorkerId);

   /**
     * 新增业委会工作人员
     * @param ownerCommitteeWorkerDto 业委会工作人员
     * @return 主键
     */
    Long add(OwnerCommitteeWorkerDto ownerCommitteeWorkerDto);

   /**
     * 修改业委会工作人员
     * @param ownerCommitteeWorkerDto 业委会工作人员
     * @return true:成功；false:失败
     */
    Boolean update(OwnerCommitteeWorkerDto ownerCommitteeWorkerDto);

    /**
     * 删除业委会工作人员
     * @param ownersCommitteeWorkerIds 主键列表
     * @return true:成功；false:失败
     */
    Boolean deleteByIds(List<Long> ownersCommitteeWorkerIds);
}
