package com.zhishu.autonomy.decisionOption.mapper;

import com.zhishu.autonomy.decisionOption.domain.DecisionOption;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 表决项Mapper接口
 *
 * @author zhishu
 * @date 2022-06-23
 */
public interface DecisionOptionMapper {

    /**
     * 查询表决项
     *
     * @param decisionOptionId 表决项主键
     * @return 表决项
     */
    public DecisionOption selectTMfOptionByOptionId(Long decisionOptionId);

    /**
     * 查询表决项列表
     *
     * @param decisionOption 表决项
     * @return 表决项集合
     */
    public List<DecisionOption> selectTMfOptionList(DecisionOption decisionOption);

    public List<DecisionOption> selectAppTMfOptionList(DecisionOption decisionOption);

    /**
     * 新增表决项
     *
     * @param decisionOption 表决项
     * @return 结果
     */
    public int insertTMfOption(DecisionOption decisionOption);

    /**
     * 修改表决项
     *
     * @param decisionOption 表决项
     * @return 结果
     */
    public int updateTMfOption(DecisionOption decisionOption);

    /**
     * 删除表决项
     *
     * @param decisionOptionId 表决项主键
     * @return 结果
     */
    public int deleteTMfOptionByOptionId(Long decisionOptionId);

    /**
     * 主单据删除删除主单据下所有的表决项
     *
     * @param decisionId
     * @return
     */
    public int deleteTMfOptionByDecisionId(Long decisionId);

    /**
     * 批量删除表决项
     *
     * @param optionIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTMfOptionByOptionIds(Long[] optionIds);

    public int updateOptionByOwnerApplyId(DecisionOption decisionOption);

    public Integer selectCountByDecisionId(Long decisionId);

    public void batchUpdateObject(List<DecisionOption> list);

    /**
     * 按名称统计
     *
     * @param decisionId
     * @param decisionOptionName
     * @param ignoreOptionId     忽略的id
     * @return
     */
    int countByName(@Param("decisionId") Long decisionId, @Param("decisionOptionName") String decisionOptionName, @Param("ignoreOptionId") Long ignoreOptionId);

    //================ 多议题扩展 ========================
    void deleteTMfOptionByDecisionIds(Long[] decisionIds);

    List<DecisionOption> selectByDecisionIds(@Param("decisionIds") List<Long> decisionIds);

    void batchUpdateOptionGroupId(List<DecisionOption> updateOptions);

    void batchInsertObject(List<DecisionOption> tMfOptionList);
}
