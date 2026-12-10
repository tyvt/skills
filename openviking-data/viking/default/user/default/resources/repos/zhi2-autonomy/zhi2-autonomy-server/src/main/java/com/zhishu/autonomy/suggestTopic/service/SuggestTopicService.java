package com.zhishu.autonomy.suggestTopic.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zhishu.autonomy.suggest.domain.SuggestBatchSaveVo;
import com.zhishu.autonomy.suggestTopic.domain.*;

import java.util.List;

/**
 * 倡议议题Service接口
 *
 * @author zhishu
 * @date 2023-08-11
 */
public interface SuggestTopicService extends IService<SuggestTopic> {

    /**
     * 查询倡议议题列表
     *
     * @param queryDto 倡议议题查询对象
     * @return 倡议议题列表
     */
    List<SuggestTopicListVo> list(SuggestTopicQueryDto queryDto);

    /**
     * 获取父级议题
     *
     * @param queryDto
     * @return
     */
    List<SuggestTopicListVo> listSuggestWithoutParent(SuggestTopicQueryDto queryDto);

    /**
     * 获取议题下拉列表
     *
     * @param queryDto
     * @return
     */
    List<SuggestTopicDownVo> listSuggestTopicDown(SuggestTopicQueryDto queryDto);

    /**
     * 获取树形结构
     *
     * @param queryDto
     * @return
     */
    List<SuggestTopicVo> listSuggestParentTree(SuggestTopicQueryDto queryDto);

    /**
     * 分页查询倡议议题列表
     * 只查询父级议题
     */
    IPage<SuggestTopicListVo> page(Integer pageNum, Integer pageSize, SuggestTopicQueryDto queryDto);


    /**
     * 获取倡议议题详细信息
     *
     * @param suggestTopicId 主键
     * @return 倡议议题详细信息
     */
    SuggestTopicVo getBySuggestTopicId(Long suggestTopicId);

    /**
     * 新增倡议议题
     *
     * @param suggestTopicDto 倡议议题
     * @return 主键
     */
    Long add(SuggestTopicDto suggestTopicDto);

    /**
     * 修改倡议议题
     *
     * @param suggestTopicDto 倡议议题
     * @return true:成功；false:失败
     */
    Boolean update(SuggestTopicDto suggestTopicDto);

    /**
     * 删除倡议议题
     *
     * @param suggestTopicIds 主键列表
     * @return true:成功；false:失败
     */
    Boolean deleteByIds(List<Long> suggestTopicIds);
}
