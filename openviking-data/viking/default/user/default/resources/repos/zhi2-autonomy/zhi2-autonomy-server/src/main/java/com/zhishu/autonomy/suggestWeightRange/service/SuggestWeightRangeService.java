package com.zhishu.autonomy.suggestWeightRange.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zhishu.autonomy.suggest.domain.Suggest;
import com.zhishu.autonomy.suggestResponse.domain.SuggestResponse;
import com.zhishu.autonomy.suggestWeightRange.domain.*;

import java.util.List;

/**
 * 倡议权数范围Service接口
 *
 * @author zhishu
 * @date 2023-09-08
 */
public interface SuggestWeightRangeService extends IService<SuggestWeightRange> {

    /**
     * 查询倡议权数范围列表
     *
     * @param queryDto 倡议权数范围查询对象
     * @return 倡议权数范围列表
     */
    List<SuggestWeightRangeVo> list(SuggestWeightRangeQueryDto queryDto);

    /**
     * 分页查询倡议权数范围列表
     *
     * @param pageNum  页码
     * @param pageSize 每页数量
     * @param queryDto 倡议权数范围查询对象
     * @return 倡议权数范围列表
     */
    IPage<SuggestWeightRangeListVo> page(Integer pageNum, Integer pageSize, SuggestWeightRangeQueryDto queryDto);

    /**
     * 获取倡议权数范围详细信息
     *
     * @param suggestWeightRangeId 主键
     * @return 倡议权数范围详细信息
     */
    SuggestWeightRangeVo getBySuggestWeightRangeId(Long suggestWeightRangeId);

    /**
     * 新增倡议权数范围
     *
     * @param suggestWeightRangeDto 倡议权数范围
     * @return 主键
     */
    Long add(SuggestWeightRangeDto suggestWeightRangeDto);

    /**
     * 修改倡议权数范围
     *
     * @param suggestWeightRangeDto 倡议权数范围
     * @return true:成功；false:失败
     */
    Boolean update(SuggestWeightRangeDto suggestWeightRangeDto);

    /**
     * 删除倡议权数范围
     *
     * @param suggestWeightRangeIds 主键列表
     * @return true:成功；false:失败
     */
    Boolean deleteByIds(List<Long> suggestWeightRangeIds);

    /**
     * 初始化倡议权数
     *
     * @param tSuggest
     * @return 总权数
     */
    Integer initSuggestWeightRanges(Suggest tSuggest);

    /**
     * 撤销响应权数
     *
     * @param suggestResponseId
     */
    void cancelWeight(Long suggestResponseId);

    /**
     * 更新响应权数
     *
     * @param tSuggestReponse
     */
    void updateWeight(SuggestResponse tSuggestReponse);
}
