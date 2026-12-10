package com.zhishu.autonomy.ownerCommitteeElection.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zhishu.autonomy.ownerCommitteeElection.domain.OwnerCommitteeElection;
import com.zhishu.autonomy.preparatoryApply.domain.PreparatoryApply;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * 业委会选举申请Mapper接口
 *
 * @author zhishu
 * @date 2022-07-21
 */

public interface OwnerCommitteeElectionMapper extends BaseMapper<OwnerCommitteeElection> {

    /**
     * 查询业委会选举申请
     *
     * @param committeeElectionId 业委会选举申请主键
     * @return 业委会选举申请
     */
    public OwnerCommitteeElection selectCommitteeElectionById(Long committeeElectionId);

    /**
     * 查询业委会选举申请列表
     *
     * @param ownerCommitteeElection 业委会选举申请
     * @return 业委会选举申请集合
     */
    public List<OwnerCommitteeElection> selectCommitteeElectionList(OwnerCommitteeElection ownerCommitteeElection);

    /**
     * 新增业委会选举申请
     *
     * @param ownerCommitteeElection 业委会选举申请
     * @return 结果
     */
    public int insertCommitteeElection(OwnerCommitteeElection ownerCommitteeElection);

    /**
     * 修改业委会选举申请
     *
     * @param ownerCommitteeElection 业委会选举申请
     * @return 结果
     */
    public int updateCommitteeElection(OwnerCommitteeElection ownerCommitteeElection);

    /**
     * 删除业委会选举申请
     *
     * @param committeeElectionId 业委会选举申请主键
     * @return 结果
     */
    public int deleteCommitteeElectionById(Long committeeElectionId);

    /**
     * 批量删除业委会选举申请
     *
     * @param ownerApplyIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCommitteeElectionByIds(Long[] ownerApplyIds);

    /**
     * 查询总数
     *
     * @return
     */
    long selectSerialNumber();

    List<OwnerCommitteeElection> selectRecordListInDate(@Param("startDate") Date startDate, @Param("endDate") Date endDate,@Param("businessType") String businessType);

}
