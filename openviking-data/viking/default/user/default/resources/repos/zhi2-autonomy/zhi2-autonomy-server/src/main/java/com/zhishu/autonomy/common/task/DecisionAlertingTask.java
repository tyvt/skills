package com.zhishu.autonomy.common.task;

import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.StrUtil;
import com.zhishu.autonomy.decision.mapper.DecisionMapper;
import com.zhishu.common.core.constant.SecurityConstants;
import com.zhishu.common.core.domain.R;
import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.system.api.role.RemoteRoleService;
import com.zhishu.system.api.role.domain.RoleUserDto;
import com.zhishu.system.api.user.RemoteUserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.List;

//@Component
//@EnableScheduling
public class DecisionAlertingTask {

    private static final Logger logger = LoggerFactory.getLogger(DecisionAlertingTask.class);

    /**
     * 维修资金表决业务代码
     */
    private static final String BUS_CODE = "080333";

    @Resource
    private DecisionMapper decisionMapper;

//    @Autowired
//    private RemoteMsgService remoteMsgService;

    @Autowired
    private RemoteRoleService remoteRoleService;

    @Autowired
    private RemoteUserService remoteUserService;

    /**
     * 业务功能代码,字典:BUS_FUNCTION
     */
    @Value("${alerting.decision.busFunction:null}")
    private String busFunction;

    /**
     * 预警期限，提前多少天
     */
    @Value("${alerting.decision.dayBefore:}")
    private Integer dayBefore;


//    @Scheduled(cron = "${alerting.decision.cron}")
//    public void alerting() {
//        Date dateTime = DateUtil.offsetDay(new Date(), dayBefore > 0 ? -dayBefore : dayBefore);
//        List<Decision> decisions = decisionMapper.selectListByDecisionEndTime(dateTime);
//        if (CollUtil.isEmpty(decisions)) {
//            return;
//        }
//
//        // 获取发送范围
//        R<List<Long>> range = remoteMsgService.getRange(BUS_CODE, busFunction);
//        if (R.SUCCESS != range.getCode()) {
//            logger.info("【表决预警】获取发送范围异常：buscode:{},busfunction:{},msg:{}", BUS_CODE, busFunction, range.getMsg());
//            return;
//        }
//        List<Long> roleIds = range.getData();
//        if (CollUtil.isEmpty(roleIds)) {
//            logger.info("【表决预警】获取发送范围为空：buscode:{},busfunction:{}", BUS_CODE, busFunction);
//            return;
//        }
//
//        MessageSendRequest request = new MessageSendRequest();
//        request.setBusCode(BUS_CODE);
//        request.setBusFunction(busFunction);
//        Map<String, String> fillParams = null;
//        for (Decision decision : decisions) {
//            // 组装模板填充参数
//            fillParams = new HashMap<>();
//            fillParams.put("title", decision.getDecisionTitle());
//            fillParams.put("endDate", DateUtil.format(decision.getDecisionEndTime(), "yyyy年MM月dd日"));
//            fillParams.put("playerPct", ratioStr(decision.getParticipateWeigh(), decision.getTotalWeight()));
//            fillParams.put("areaPct", ratioStr(decision.getParticipateArea(), decision.getTotalArea()));
//            request.setFillParams(fillParams);
//
//            try {
//                // 清空消息配置中发送范围角色中的人员
//                boolean clearRoleUser = clearRoleUser(roleIds);
//                if (!clearRoleUser) {
//                    // 清除失败，跳过
//                    continue;
//                }
//                //发起人绑定消息配置中发送范围的角色
//                bindRoleUser(roleIds, decision.getCreateUser());
//
//                // 发送消息
//                remoteMsgService.sendSysMsg(request);
//            } catch (Exception e) {
//                logger.error("【表决预警】消息发送异常:{}", request, e);
//            }
//        }
//
//    }

    /**
     * 用户绑定角色
     */
    private void bindRoleUser(List<Long> roleIds, String createUser) {
        if (StrUtil.isBlank(createUser)) {
            return;
        }
        RoleUserDto roleUserDto = new RoleUserDto();
        roleUserDto.setRoleIds(roleIds);
        roleUserDto.setUserName(createUser);
        JsonResult r = remoteUserService.selectAuthUserAll(roleUserDto, SecurityConstants.INNER);
        if (R.SUCCESS != r.getCode()) {
            logger.info("【表决预警】发送范围绑定用户失败:createUser:{},msg:{}", createUser, r.getMsg());
        }
    }

    /**
     * 清空角色用户
     */
    private boolean clearRoleUser(List<Long> roleIds) {
        RoleUserDto roleUserDto = new RoleUserDto();
        roleUserDto.setRoleIds(roleIds);
        JsonResult<Integer> r = remoteRoleService.cancelAllOfRole(roleUserDto, SecurityConstants.INNER);
        if (R.SUCCESS != r.getCode()) {
            logger.info("【表决预警】清空发送范围用户失败:{}", r.getMsg());
            return false;
        }
        return true;
    }

    /**
     * 计算占比
     */
    private static String ratioStr(Number participate, Number total) {
        BigDecimal v1 = NumberUtil.toBigDecimal(participate);
        BigDecimal v2 = NumberUtil.toBigDecimal(total);
        if (v1.compareTo(BigDecimal.ZERO) == 0
                || v2.compareTo(BigDecimal.ZERO) == 0) {
            return "0";
        }
        BigDecimal div = NumberUtil.div(NumberUtil.mul(v1, 100), v2, 2);
        return div.toString();
    }
}
