package com.zhishu.autonomy.ownerCommitteeVersion.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zhishu.autonomy.api.ownerCommitteeVersion.domain.OwnerCommitteeVersionStatisticsDto;
import com.zhishu.autonomy.ownerCommitteeVersion.domain.OwnerCommitteeVersion;
import com.zhishu.autonomy.ownerCommitteeVersion.domain.OwnerCommitteeVersionVo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 业主委员会版本Mapper接口
 *
 * @author zhishu
 * @date 2023-11-09
 */
public interface OwnerCommitteeVersionMapper extends BaseMapper<OwnerCommitteeVersion> {


    /**
     * 查询历届业委会
     * @param page
     * @param propertyId
     * @return
     */
    IPage<OwnerCommitteeVersionVo> selectPreviousSession(Page<OwnerCommitteeVersionVo> page, @Param("propertyId") Long propertyId);

    /**
     * 查询当届业委会
     *
     * @param propertyId
     * @return
     */
    OwnerCommitteeVersionVo selectCurrentSession(@Param("propertyId") Long propertyId);

    /**
     * 流水号
     *
     * @param prefix
     * @return
     */
    long selectSerialNumber(@Param("prefix") String prefix);


    /**
     * 统计任期内存在的申请数量
     *
     * @param query
     * @return
     */
    int countActiveInTerm(OwnerCommitteeVersion query);
}
