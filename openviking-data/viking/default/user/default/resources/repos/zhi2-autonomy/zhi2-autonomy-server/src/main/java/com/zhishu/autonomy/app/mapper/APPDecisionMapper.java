package com.zhishu.autonomy.app.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zhishu.autonomy.app.domain.RangeIdNumVo;
import com.zhishu.autonomy.app.domain.appDto.DecisionView;
import com.zhishu.autonomy.decision.domain.Decision;
import com.zhishu.autonomy.decision.domain.DecisionEntity;

import java.util.List;

public interface APPDecisionMapper extends BaseMapper<DecisionEntity> {

    /**
     * 查询业主决策主表列表
     *
     * @param decisionView 业主决策主表
     * @return 业主决策主表集合
     */
    public List<DecisionView> selectAppDecisionList(DecisionView decisionView);


    List<RangeIdNumVo> selectDecisionPlayer(List<Long> list);
}
