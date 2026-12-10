package com.zhishu.autonomy.ownerCommitteeVersion.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zhishu.autonomy.api.ownerCommitteeVersion.domain.OwnerCommitteeVersionApiVo;
import com.zhishu.autonomy.api.ownerCommitteeVersion.domain.OwnerCommitteeVersionStatisticsDto;
import com.zhishu.autonomy.ownerCommitteeVersion.domain.*;
import com.zhishu.autonomy.publicity.domain.PublicityInfo;
import com.zhishu.flowable.api.domain.dto.ApprovalInfoDto;
import com.zhishu.flowable.api.domain.dto.SubmitInfoDto;

import java.util.List;
import java.util.Set;

/**
 * 业主委员会版本Service接口
 *
 * @author zhishu
 * @date 2023-11-09
 */
public interface OwnerCommitteeVersionService extends IService<OwnerCommitteeVersion> {

    /**
     * 查询业主委员会版本列表
     *
     * @param queryDto 业主委员会版本查询对象
     * @return 业主委员会版本列表
     */
    List<OwnerCommitteeVersionVo> list(OwnerCommitteeVersionQueryDto queryDto);

    /**
     * 根据名称查询
     * @param ownerCommitteeName
     * @return
     */
    Set<Long> listIdsByName(String ownerCommitteeName);

    /**
     * 分页查询业主委员会版本列表
     *
     * @param pageNum  页码
     * @param pageSize 每页数量
     * @param queryDto 业主委员会版本查询对象
     * @return 业主委员会版本列表
     */
    IPage<OwnerCommitteeVersionListVo> page(Integer pageNum, Integer pageSize, OwnerCommitteeVersionQueryDto queryDto);

    /**
     * 分页查询业主委员会版本列表（忽略部门过滤）
     *
     * @param pageNum  页码
     * @param pageSize 每页数量
     * @param queryDto 业主委员会版本查询对象
     * @return 业主委员会版本列表
     */
    IPage<OwnerCommitteeVersionListVo> noScopePage(Integer pageNum, Integer pageSize, OwnerCommitteeVersionQueryDto queryDto);


    /**
     * 分页查询业主委员会版本列表
     *
     * @param pageNum  页码
     * @param pageSize 每页数量
     * @param queryDto 业主委员会版本查询对象
     * @return 业主委员会版本列表
     */
    IPage<OwnerCommitteeVersionListVo> pageLog(Integer pageNum, Integer pageSize, OwnerCommitteeVersionQueryDto queryDto);

    /**
     * 查询历届业委会信息
     * @param pageNum
     * @param pageSize
     * @param complexId
     * @return
     */
    IPage<OwnerCommitteeVersionVo> pagePreviousByComplexId(Integer pageNum, Integer pageSize, Long complexId);

    /**
     * 获取业主委员会版本详细信息
     *
     * @param committeeVersionId 主键
     * @return 业主委员会版本详细信息
     */
    OwnerCommitteeVersionVo getByCommitteeVersionId(Long committeeVersionId);

    /**
     * 查询当届业主委员会
     * @param complexId
     * @return
     */
    OwnerCommitteeVersionVo getCurrentByComplexId(Long complexId);

    /**
     * 查询当届业委/物管会信息
     * @param queryDto
     * @return
     */
    OwnerCommitteeVersionVo getOwnerCommitteeInfo(OwnerCommitteeQueryDto queryDto);

    /**
     * 根据小区名称查询
     * @param complexName
     * @return
     */
    List<OwnerCommitteeVersionVo> listByComplexName(String complexName);

    /**
     * 查询当前业主委员会
     * @param committeeId
     * @return
     */
    OwnerCommitteeVersionVo getByCommitteeId(Long committeeId);

    /**
     * 新增业主委员会版本
     *
     * @param ownerCommitteeVersionDto 业主委员会版本
     * @return 主键
     */
    Long add(OwnerCommitteeVersionDto ownerCommitteeVersionDto);

    /**
     * 修改业主委员会版本
     *
     * @param ownerCommitteeVersionDto 业主委员会版本
     * @return true:成功；false:失败
     */
    Long update(OwnerCommitteeVersionDto ownerCommitteeVersionDto);

    /**
     * 公示反写
     * @param committeeVersionId
     * @param publicityInfo
     * @return true:成功；false:失败
     */
    Boolean updateByPublicity(Long committeeVersionId, PublicityInfo publicityInfo);

    /**
     * 删除业主委员会版本
     *
     * @param committeeVersionIds 主键列表
     * @return true:成功；false:失败
     */
    Boolean deleteByIds(List<Long> committeeVersionIds);

    /**
     * 提前结束任期
     * @param committeeVersionId
     */
    void endTermById(Long committeeVersionId);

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

    /**
     * 校验业委会成员信息
     * @param committeeVersionId
     * @return
     */
    Boolean checkMemberInfo(Long committeeVersionId);

    List<OwnerCommitteeVersionStatisticsDto> countByRegionCode(String region);

    List<OwnerCommitteeVersionApiVo> queryOwnerCommitteeVersionListByComplexId(Long complexId, String businessType);

    IPage<OwnerCommitteeVersionListVo> pageNoScope(Integer pageNum, Integer pageSize, OwnerCommitteeVersionQueryDto queryDto);

    /**
     * 查询当届生效的业主委/物管会
     * @param complexId
     * @param businessType
     * @return
     */
    OwnerCommitteeVersionVo getCurrentByComplexIdAndBusinessType(Long complexId, String businessType);

    OwnerCommitteeVersionStatisticsDto countByComplexIdList(List<Long> complexIdList);
}
