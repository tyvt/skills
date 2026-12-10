package com.zhishu.autonomy.ownerCommitteeMember.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zhishu.autonomy.ownerCommittee.domain.OwnerCommitteeDto;
import com.zhishu.autonomy.ownerCommitteeMember.domain.OwnerCommitteeMember;
import com.zhishu.autonomy.ownerCommitteeMember.domain.OwnerCommitteeMemberDto;
import com.zhishu.autonomy.ownerCommitteeMember.domain.OwnerCommitteeMemberListDto;
import com.zhishu.autonomy.ownerCommitteeMember.domain.OwnerCommitteeMemberVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 委员信息Mapper接口
 *
 * @author zhishu
 * @date 2022-03-16
 */
@Mapper
public interface OwnerCommitteeMemberMapper extends BaseMapper<OwnerCommitteeMember> {

    /**
     * 查询委员信息
     *
     * @param committeeMemberId 委员信息主键
     * @return 委员信息
     */
    public OwnerCommitteeMember selectCommitteeMemberByCommitteeMemberId(Long committeeMemberId);

    /**
     * 查询委员信息列表
     *
     * @param ownerCommitteeMember 委员信息
     * @return 委员信息集合
     */
    public List<OwnerCommitteeMemberVo> selectCommitteeMemberList(OwnerCommitteeMemberDto ownerCommitteeMember);

    /**
     * 新增委员信息
     *
     * @param ownerCommitteeMember 委员信息
     * @return 结果
     */
    public int insertCommitteeMember(OwnerCommitteeMember ownerCommitteeMember);

    /**
     * 新增委员信息
     *
     * @param list 委员信息
     * @return 结果
     */
    public int batchInsertCommitteeMember(List<OwnerCommitteeMember> list);

    /**
     * 修改委员信息
     *
     * @param ownerCommitteeMember 委员信息
     * @return 结果
     */
    public int updateCommitteeMember(OwnerCommitteeMember ownerCommitteeMember);

    /**
     * 删除委员信息
     *
     * @param committeeMemberId 委员信息主键
     * @return 结果
     */
    public int deleteCommitteeMemberByCommitteeMemberId(Long committeeMemberId);

    /**
     * 批量删除委员信息
     *
     * @param committeeMemberIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCommitteeMemberByCommitteeMemberIds(Long[] committeeMemberIds);

    /**
     * 条件查询
     *
     * @param parMap
     * @return
     */
    List<OwnerCommitteeMember> selectCommitteeMemberByMap(Map<String, Object> parMap);

    /**
     * 删除
     *
     * @param parMap
     */
    void deleteCommitteeMemberByMap(Map<String, Object> parMap);

    OwnerCommitteeDto selectCountManager(@Param("committeeId") Long committeeId);

    IPage<OwnerCommitteeMemberVo> getHomeownerMemberPage(Page<OwnerCommitteeMemberListDto> page, @Param("committeeVersionId") Long committeeVersionId, @Param("jobs") List<String> jobs);

    List<String> selectPeopleList(@Param("job") String job, @Param("committeeId") Long committeeId);

    List<String> selectPeopleListByCommitteeVersionId(@Param("job") String job, @Param("committeeVersionId") Long committeeVersionId);
}
