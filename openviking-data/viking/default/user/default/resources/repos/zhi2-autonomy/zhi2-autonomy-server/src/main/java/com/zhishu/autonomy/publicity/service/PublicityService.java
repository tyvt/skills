package com.zhishu.autonomy.publicity.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.zhishu.autonomy.publicity.domain.Publicity;
import com.zhishu.flowable.api.domain.dto.ApprovalInfoDto;
import com.zhishu.flowable.api.domain.dto.SubmitInfoDto;

import java.util.List;

/**
 * 公示管理Service接口
 *
 * @author zhishu
 * @date 2022-11-01
 */
public interface PublicityService extends IService<Publicity> {

    /**
     * 查询公示管理列表
     *
     * @param publicity 公示管理
     * @return 公示管理集合
     */
    List<Publicity> list(Publicity publicity);

    /**
     * 查询公示管理列表
     *
     * @param publicityIds 公示管理
     * @return 公示管理集合
     */
    List<Publicity> listByIds(List<Long> publicityIds);

    /**
     * 查询公示管理
     *
     * @param publicityId 公示管理主键
     * @return 公示管理
     */
    Publicity getByPublicityId(Long publicityId);

    /**
     * 新增公示管理
     *
     * @param publicity 公示管理
     * @return 结果
     */
    Long add(Publicity publicity);

    /**
     * 新增公示管理
     *
     * @param publicity 公示管理
     * @return 结果
     */
    int addFinishedPublicity(Publicity publicity);

    /**
     * 修改公示管理
     *
     * @param publicity 公示管理
     * @return 结果
     */
    int update(Publicity publicity);

    /**
     * 批量删除公示管理
     *
     * @param publicityIds 需要删除的公示管理主键集合
     * @return 结果
     */
    int deleteByIds(Long[] publicityIds);

    /**
     * 删除公示管理信息
     *
     * @param publicityId 公示管理主键
     * @return 结果
     */
    int deleteById(Long publicityId);

    /**
     * 维护结果
     *
     * @param publicity
     * @return
     */
    void maintainResult(Publicity publicity);

    /**
     * 审批流提交方法
     *
     * @param dto 审批对象
     * @return 结果
     */
    void submit(SubmitInfoDto dto);

    /**
     * 审批监管项目备案
     *
     * @param dto 审批对象
     * @return 结果
     */
    void approval(ApprovalInfoDto dto);
}
