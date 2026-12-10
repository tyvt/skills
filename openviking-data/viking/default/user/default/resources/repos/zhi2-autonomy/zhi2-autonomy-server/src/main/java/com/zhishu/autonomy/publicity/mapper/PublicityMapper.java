package com.zhishu.autonomy.publicity.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zhishu.autonomy.publicity.domain.Publicity;

import java.util.List;

/**
 * 公示管理Mapper接口
 *
 * @author zhishu
 * @date 2022-11-01
 */
public interface PublicityMapper extends BaseMapper<Publicity> {

    /**
     * 查询公示管理
     *
     * @param publicityId 公示管理主键
     * @return 公示管理
     */
    Publicity selectTMfPublicityByPublicityId(Long publicityId);

    /**
     * 查询公示管理列表
     *
     * @param publicity 公示管理
     * @return 公示管理集合
     */
    List<Publicity> selectTMfPublicityList(Publicity publicity);

    /**
     * 批量删除公示管理
     *
     * @param publicityIds 需要删除的数据主键集合
     * @return 结果
     */
    List<Publicity> selectByPublicityIds(List<Long> publicityIds);

    /**
     * 新增公示管理
     *
     * @param publicity 公示管理
     * @return 结果
     */
    int insertTMfPublicity(Publicity publicity);

    /**
     * 修改公示管理
     *
     * @param publicity 公示管理
     * @return 结果
     */
    int updateTMfPublicity(Publicity publicity);

    /**
     * 删除公示管理
     *
     * @param publicityId 公示管理主键
     * @return 结果
     */
    int deleteTMfPublicityByPublicityId(Long publicityId);

    /**
     * 批量删除公示管理
     *
     * @param publicityIds 需要删除的数据主键集合
     * @return 结果
     */
    int deleteTMfPublicityByPublicityIds(Long[] publicityIds);

    /**
     * 根据条件查询条数
     *
     * @param publicity
     * @return
     */
    int selectCount(Publicity publicity);
}
