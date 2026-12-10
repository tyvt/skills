package com.zhishu.autonomy.ownerCommitteeMember.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zhishu.autonomy.api.ownerCommitteeMember.domain.OwnerCommitteeMemberBasicVo;
import com.zhishu.autonomy.ownerCommitteeMember.domain.OwnerCommitteeMember;
import com.zhishu.autonomy.ownerCommitteeMember.domain.OwnerCommitteeMemberDto;
import com.zhishu.autonomy.ownerCommitteeMember.domain.OwnerCommitteeMemberVo;

import java.util.List;

/**
 * 委员信息Service接口
 *
 * @author zhishu
 * @date 2022-03-16
 */
public interface OwnerCommitteeMemberService extends IService<OwnerCommitteeMember> {

    /**
     * 查询委员信息列表
     *
     * @param ownerCommitteeMember 委员信息
     * @return 委员信息集合
     */
    List<OwnerCommitteeMemberVo> list(OwnerCommitteeMemberDto ownerCommitteeMember);

    /**
     * 根据业委会id查询成员
     *
     * @param committeeVersionId
     * @return
     */
    List<OwnerCommitteeMember> listByCommitteeVersionId(Long committeeVersionId);

    /**
     * 根据业委会id查询成员姓名
     *
     * @param job
     * @param committeeVersionId
     * @return
     */
    List<String> listNameByCommitteeVersionId(String job, Long committeeVersionId);

    /**
     * 根据小区查询业委会委员
     *
     * @param complexName
     * @return
     */
    List<OwnerCommitteeMemberBasicVo> listByComplex(String complexName);

    /**
     * 根据ComplexId和TitleType查询分页
     *
     * @param pageNum
     * @param pageSize
     * @param complexId
     * @param jobs
     * @return
     */
    IPage<OwnerCommitteeMemberVo> pageByComplexIdAndTitleType(Integer pageNum, Integer pageSize, Long complexId, List<String> jobs);

    /**
     * 查询委员信息
     *
     * @param committeeMemberId 委员信息主键
     * @return 委员信息
     */
    OwnerCommitteeMember getByCommitteeMemberId(Long committeeMemberId);

    /**
     * 新增委员信息
     *
     * @param ownerCommitteeMember 委员信息
     * @return 结果
     */
    int add(OwnerCommitteeMember ownerCommitteeMember);

    /**
     * 新增委员信息
     *
     * @param ownerCommitteeMembers 委员信息
     * @return 结果
     */
    int addBatch(List<OwnerCommitteeMember> ownerCommitteeMembers);

    /**
     * 修改委员信息
     *
     * @param ownerCommitteeMember 委员信息
     * @return 结果
     */
    int update(OwnerCommitteeMember ownerCommitteeMember);

    /**
     * 批量删除委员信息
     *
     * @param committeeMemberId 需要删除的委员信息主键集合
     * @return 结果
     */
    int deleteByIds(Long[] committeeMemberId);

    /**
     * 删除委员信息信息
     *
     * @param committeeMemberId 委员信息主键
     * @return 结果
     */
    int deleteById(Long committeeMemberId);
}
