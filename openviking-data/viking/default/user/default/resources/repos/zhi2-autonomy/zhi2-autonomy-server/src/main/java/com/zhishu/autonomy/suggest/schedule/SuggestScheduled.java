package com.zhishu.autonomy.suggest.schedule;

import cn.hutool.core.util.NumberUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.zhishu.autonomy.suggest.contant.DictConstant;
import com.zhishu.autonomy.suggest.domain.Suggest;
import com.zhishu.autonomy.suggest.service.SuggestService;
import com.zhishu.autonomy.suggestResponse.service.SuggestResponseService;
import com.zhishu.autonomy.suggestTopic.service.SuggestTopicService;
import com.zhishu.common.core.utils.DateUtils;
import com.zhishu.system.api.dictData.RemoteDictService;
import com.zhishu.system.api.dictData.domain.SysDictData;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Component
public class SuggestScheduled {
    Logger logger = LoggerFactory.getLogger(SuggestScheduled.class);

    @Autowired
    SuggestTopicService suggestTopicService;

    @Autowired
    SuggestResponseService suggestResponseService;

    @Autowired
    SuggestService suggestService;

    @Resource
    RemoteDictService remoteDictService;

    @Scheduled(cron = "${scheduled.suggest:0 */10 * * * ?}")//每十分钟执行一次
    public void suggestSchedule() {

        LambdaQueryWrapper<Suggest> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.in(Suggest::getSuggestStatus,
                DictConstant.SuggestStatusType.UNAUDITED,
                DictConstant.SuggestStatusType.RESPONSEING,
                DictConstant.SuggestStatusType.UNSUBMIT);
        List<Suggest> tSuggestList = CollectionUtils.isEmpty(suggestService.list(queryWrapper)) ? new ArrayList<>() : suggestService.list(queryWrapper);

        Date nowDate = DateUtils.getNowDate();

        tSuggestList.stream().forEach(item -> {

            switch (item.getSuggestStatus()) {

                case DictConstant.SuggestStatusType.UNSUBMIT:
                case DictConstant.SuggestStatusType.UNAUDITED:
                    Date auditDate = this.auditDateConfig(item.getCreateTime());
                    //超过最大审核时间，默认为审批通过
                    if (nowDate.compareTo(auditDate) > 0) {
                        suggestService.finish(item);
                    }
                    break;

                case DictConstant.SuggestStatusType.RESPONSEING:
                    //Date responseDate = this.responseDateConfig(item.getSuggestStartDate());
                    Date responseDate = item.getSuggestEndDate();
                    //超过最大响应时间，默认为倡议
                    if (nowDate.compareTo(responseDate) > 0) {
                        //权重占比  默认大于 20%为倡议成功
                        BigDecimal minProption = suggestService.suggestSuccessConfig();

                        Long suggestWeight = Optional.ofNullable(item.getSuggestWeight()).orElse(0L);
                        Long responseWeight = Optional.ofNullable(item.getResponseWeight()).orElse(0L) * 100;
                        // 响应权数占比
                        BigDecimal responseWeightProportion = NumberUtil.div(responseWeight.toString(), suggestWeight.toString(), 2, RoundingMode.HALF_UP);
                        // 响应面积占比
                        BigDecimal areaProportion = Optional.ofNullable(item.getAreaProportion()).orElse(BigDecimal.ZERO);
                        if (minProption.compareTo(areaProportion) <= 0 && minProption.compareTo(responseWeightProportion) <= 0) {
                            LambdaUpdateWrapper<Suggest> updateWrapper = new LambdaUpdateWrapper<>();
                            updateWrapper.eq(Suggest::getSuggestId, item.getSuggestId())
                                    .set(Suggest::getSuggestStatus, DictConstant.SuggestStatusType.SUCCESS);
                            suggestService.update(updateWrapper);
                        } else {
                            LambdaUpdateWrapper<Suggest> updateWrapper = new LambdaUpdateWrapper<>();
                            updateWrapper.eq(Suggest::getSuggestId, item.getSuggestId())
                                    .set(Suggest::getSuggestStatus, DictConstant.SuggestStatusType.FAILED);
                            suggestService.update(updateWrapper);
                        }

                    }
                    break;
                default:
                    break;

            }

        });
    }

    /**
     * 配置倡议审核截止时间，可以按照配置来
     *
     * @return
     */
    private Date auditDateConfig(Date createTime) {

        // 将第一个时间对象转换为毫秒数
        long startTime = createTime.getTime();
        //字典获取部门ID
        SysDictData sysDictData = new SysDictData();
        sysDictData.setDictType(DictConstant.SUGGEST_APPRVAL_FINISH_DICT_TYPE);
        String deptCheckedData = remoteDictService.getDictValue(sysDictData).getCheckedData();
        //默认为7天
        long day = StringUtils.isBlank(deptCheckedData) ? 7 : Long.parseLong(deptCheckedData);

        long dayMillion = day * 24 * 60 * 60 * 1000;

        long endTime = startTime + dayMillion;
        // 将总毫秒数转换为日期对象
        Date resultDate = new Date(endTime);
        return resultDate;
    }

    /**
     * 配置倡议审核截止时间，可以按照配置来
     *
     * @return
     */
    private Date responseDateConfig(Date startDate) {

        // 将第一个时间对象转换为毫秒数
        long startTime = startDate.getTime();
        //字典获取部门ID
        SysDictData sysDictData = new SysDictData();
        sysDictData.setDictType(DictConstant.SUGGEST_RESPONSE_FINISH_DICT_TYPE);
        String deptCheckedData = remoteDictService.getDictValue(sysDictData).getCheckedData();
        //默认为14天
        long day = StringUtils.isBlank(deptCheckedData) ? 14 : Long.parseLong(deptCheckedData);

        long dayMillion = day * 24 * 60 * 60 * 1000;

        long endTime = startTime + dayMillion;
        // 将总毫秒数转换为日期对象
        Date resultDate = new Date(endTime);
        return resultDate;
    }


}
