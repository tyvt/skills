package com.zhishu.autonomy.suggestTopicMatter.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zhishu.autonomy.suggestTopic.domain.SuggestTopicAppVo;
import com.zhishu.autonomy.suggestTopicMatter.domain.*;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * 倡议议题事项Service接口
 *
 * @author zhishu
 * @date 2026-05-18
 */
public interface SuggestTopicMatterService extends IService<SuggestTopicMatter> {

    /**
     * 查询倡议议题事项列表
     * @param queryDto 倡议议题事项查询对象
     * @return 倡议议题事项列表
     */
    List<SuggestTopicMatterListDto> list(SuggestTopicMatterQueryDto queryDto);

    /**
     * 分页查询倡议议题事项列表
     * @param pageNum 页码
     * @param pageSize 每页数量
     * @param queryDto 倡议议题事项查询对象
     * @return 倡议议题事项列表
     */
    IPage<SuggestTopicMatterListDto> page(Integer pageNum,Integer pageSize,SuggestTopicMatterQueryDto queryDto);

    /**
     * 获取倡议议题事项详细信息
     * @param id 主键
     * @return 倡议议题事项详细信息
     */
    SuggestTopicMatterDto getById(Long id);

    /**
     * 新增倡议议题事项
     * @param suggestTopicMatterSaveDto 倡议议题事项
     * @return 主键
     */
    Long add(SuggestTopicMatterSaveDto suggestTopicMatterSaveDto);

    /**
     * 修改倡议议题事项
     * @param suggestTopicMatterSaveDto 倡议议题事项
     * @return true:成功；false:失败
     */
    Boolean update(SuggestTopicMatterSaveDto suggestTopicMatterSaveDto);

    /**
     * 删除倡议议题事项
     * @param ids 主键列表
     * @return true:成功；false:失败
     */
    Boolean deleteByIds(List<Long> ids);


    List<SuggestTopicMatterAppVo> listByComplexIdAndTopicId(@RequestBody TopicMatterByComplexIdDto queryDto);

}
