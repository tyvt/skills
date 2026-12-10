package com.zhishu.autonomy.ownerCommittee.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zhishu.autonomy.ownerCommittee.domain.OwnerCommittee;
import com.zhishu.autonomy.ownerCommittee.domain.OwnerCommitteeDto;
import com.zhishu.autonomy.ownerCommittee.domain.OwnerCommitteeVo;
import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.flowable.api.domain.dto.ApprovalInfoDto;
import com.zhishu.flowable.api.domain.dto.SubmitInfoDto;

import java.util.List;

/**
 * 业主委员会备案Service接口
 *
 * @author zhishu
 * @date 2022-03-16
 */
public interface OwnerCommitteeService {

    /**
     * 查询业主委员会备案列表
     *
     * @param ownerCommittee 业主委员会备案
     * @return 业主委员会备案集合
     */
    List<OwnerCommittee> list(OwnerCommittee ownerCommittee);

    /**
     * 查询业主委员会备案列表VO
     *
     * @param ownerCommittee
     * @return
     */
    List<OwnerCommitteeVo> listVo(OwnerCommittee ownerCommittee);

    /**
     * 查询历届业委会信息
     * @param pageNum
     * @param pageSize
     * @param complexId
     * @return
     */
    IPage<OwnerCommitteeDto> pagePreviousByComplexId(Integer pageNum, Integer pageSize, Long complexId);

    /**
     * 查询历届业委会信息
     * @param page
     * @param complexId
     * @return
     */
    IPage<OwnerCommitteeDto> pagePreviousSessionByComplexId(Page<OwnerCommitteeDto> page, Long complexId);

    /**
     * 查询业主委员会备案
     *
     * @param committeeId 业主委员会备案主键
     * @return 业主委员会备案
     */
    OwnerCommittee getByCommitteeId(Long committeeId);

    /**
     * 查询当届业委会信息
     * @param complexId
     * @return
     */
    JsonResult<OwnerCommitteeDto> getCurrentByComplexId(Long complexId);

    /**
     * 查询当届业委会信息
     * @param complexId
     * @return
     */
    OwnerCommitteeDto getCurrentSessionByComplexId(Long complexId);

    /**
     * 根据complexId获取当届Id
     * @param complexId
     * @return
     */
    Long getCurrentSessionIdByComplexId(Long complexId);

    /**
     * 新增业主委员会备案
     *
     * @param ownerCommittee 业主委员会备案
     * @return 结果
     */
    int add(OwnerCommittee ownerCommittee);

    /**
     * 修改业主委员会备案
     *
     * @param ownerCommittee 业主委员会备案
     * @return 结果
     */
    int update(OwnerCommittee ownerCommittee);

    /**
     * 批量删除业主委员会备案
     *
     * @param committeeIds 需要删除的业主委员会备案主键集合
     * @return 结果
     */
    int deleteByIds(Long[] committeeIds);

    /**
     * 删除业主委员会备案信息
     *
     * @param committeeId 业主委员会备案主键
     * @return 结果
     */
    int deleteById(Long committeeId);

    /**
     * 根据Id修改业委会状态
     * @param committeeId
     */
    void endTermById(Long committeeId);

    /**
     * 提交
     *
     * @param dto
     */
    void submit(SubmitInfoDto dto);

    /**
     * 审批变更历史管理
     *
     * @param dto
     */
    void approval(ApprovalInfoDto dto);
}
