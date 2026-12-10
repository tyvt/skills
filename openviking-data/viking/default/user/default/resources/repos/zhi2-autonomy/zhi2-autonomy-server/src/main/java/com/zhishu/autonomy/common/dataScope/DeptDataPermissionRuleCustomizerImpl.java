package com.zhishu.autonomy.common.dataScope;

import com.zhishu.autonomy.decision.domain.DecisionEntity;
import com.zhishu.autonomy.ownerCandidateCollect.domain.OwnerCandidateCollect;
import com.zhishu.autonomy.ownerCandidateConfirm.domain.OwnerCandidateConfirm;
import com.zhishu.autonomy.ownerCommitteeUser.domain.OwnerCommitteeUser;
import com.zhishu.autonomy.ownerCommitteeVersion.domain.OwnerCommitteeVersion;
import com.zhishu.autonomy.ownerCommitteeWorker.domain.OwnerCommitteeWorker;
import com.zhishu.autonomy.preparatoryApply.domain.PreparatoryApply;
import com.zhishu.autonomy.preparatoryGroup.domain.PreparatoryGroup;
import com.zhishu.autonomy.publicity.domain.Publicity;
import com.zhishu.autonomy.regulation.domain.Regulation;
import com.zhishu.autonomy.suggest.domain.Suggest;
import com.zhishu.autonomy.suggestTopic.domain.SuggestTopic;
import com.zhishu.common.datascope.rule.dept.DeptDataPermissionRule;
import com.zhishu.common.datascope.rule.dept.DeptDataPermissionRuleCustomizer;
import org.springframework.stereotype.Component;

/**
 * 为需启用数据权限的表指定权限字段
 * <p>
 * 用于 @{link DeptDataPermissionRule} 中指定表的数据权限字段
 * 不指定时默认不启用权限（需同时满足指定了权限字段、使用了@DataScope注解，才会启用权限过滤）
 */
@Component
public class DeptDataPermissionRuleCustomizerImpl implements DeptDataPermissionRuleCustomizer {
    @Override
    public void customize(DeptDataPermissionRule deptDataPermissionRule) {
        // 通过类指定，mybatis-plus通过类自动推断
        // 指定部门权限字段，默认dept_id
        deptDataPermissionRule.addDeptColumn(PreparatoryApply.class);
        deptDataPermissionRule.addDeptColumn(OwnerCandidateCollect.class);
        deptDataPermissionRule.addDeptColumn(OwnerCandidateConfirm.class);
        deptDataPermissionRule.addDeptColumn(Regulation.class);
        deptDataPermissionRule.addDeptColumn(PreparatoryGroup.class);
        deptDataPermissionRule.addDeptColumn(DecisionEntity.class);
        deptDataPermissionRule.addDeptColumn(SuggestTopic.class);
        deptDataPermissionRule.addDeptColumn(OwnerCommitteeVersion.class);
        deptDataPermissionRule.addDeptColumn(Publicity.class);
        deptDataPermissionRule.addDeptColumn(Suggest.class);
        deptDataPermissionRule.addDeptColumn(OwnerCommitteeWorker.class);
        deptDataPermissionRule.addDeptColumn(OwnerCommitteeUser.class);

        deptDataPermissionRule.addUserColumn(PreparatoryApply.class);
        deptDataPermissionRule.addUserColumn(OwnerCandidateCollect.class);
        deptDataPermissionRule.addUserColumn(OwnerCandidateConfirm.class);
        deptDataPermissionRule.addUserColumn(Regulation.class);
        deptDataPermissionRule.addUserColumn(PreparatoryGroup.class);
        deptDataPermissionRule.addUserColumn(DecisionEntity.class);
        deptDataPermissionRule.addUserColumn(SuggestTopic.class);
        deptDataPermissionRule.addUserColumn(OwnerCommitteeVersion.class);
        deptDataPermissionRule.addUserColumn(Publicity.class);
        deptDataPermissionRule.addUserColumn(Suggest.class);
        deptDataPermissionRule.addUserColumn(OwnerCommitteeWorker.class);
        deptDataPermissionRule.addUserColumn(OwnerCommitteeUser.class);

    }
}
