package com.zhishu.autonomy.ownerCommittee.mapper;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zhishu.autonomy.ownerCommittee.domain.OwnerCommittee;
import com.zhishu.autonomy.ownerCommittee.domain.OwnerCommitteeDto;
import com.zhishu.autonomy.ownerCommittee.domain.OwnerCommitteeVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 业主委员会备案Mapper接口
 *
 * @author zhishu
 * @date 2022-03-16
 */
@Mapper
public interface OwnerCommitteeMapper {

    /**
     * 查询业主委员会备案
     *
     * @param committeeId 业主委员会备案主键
     * @return 业主委员会备案
     */
    public OwnerCommittee selectOwnerCommitteeById(Long committeeId);

    /**
     * 查询业主委员会备案列表
     *
     * @param ownerCommittee 业主委员会备案
     * @return 业主委员会备案集合
     */
    public List<OwnerCommittee> selectOwnerCommitteeList(OwnerCommittee ownerCommittee);

    /**
     * 新增业主委员会备案
     *
     * @param ownerCommittee 业主委员会备案
     * @return 结果
     */
    public int insertOwnerCommittee(OwnerCommittee ownerCommittee);

    /**
     * 修改业主委员会备案
     *
     * @param ownerCommittee 业主委员会备案
     * @return 结果
     */
    public int updateOwnerCommittee(OwnerCommittee ownerCommittee);

    /**
     * 删除业主委员会备案
     *
     * @param committeeId 业主委员会备案主键
     * @return 结果
     */
    public int deleteOwnerCommitteeById(Long committeeId);

    /**
     * 批量删除业主委员会备案
     *
     * @param committeeIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteOwnerCommitteeByIds(@Param("committeeIds") Long[] committeeIds);

    /**
     * 条件查询
     *
     * @param parMap
     * @return
     */
    List<OwnerCommittee> selectOwnerCommitteeByMap(Map<String, Object> parMap);

    /**
     * 查询列表
     *
     * @param ownerCommittee
     * @return
     */
    List<OwnerCommitteeVo> selectOwnerCommitteeListVO(OwnerCommittee ownerCommittee);


    /**
     * 流水号
     *
     * @return
     */
    long selectSerialNumber(String prefix);

    /**
     * 查询当届业委会
     *
     * @param propertyId
     * @return
     */
    OwnerCommitteeDto selectCurrentSession(@Param("propertyId") Long propertyId);

    Set<Long> selectAllByNameLike(@Param("ownersCommitteeName") String ownersCommitteeName);

    IPage<OwnerCommitteeDto> selectPreviousSession(Page<OwnerCommitteeDto> page, @Param("propertyId") Long propertyId);

    /**
     * 统计任期内存在的申请数量
     *
     * @param query
     * @return
     */
    int countActiveInTerm(OwnerCommittee query);
}
