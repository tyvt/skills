package com.zhishu.autonomy.publicity.service.impl;

import com.zhishu.autonomy.publicity.domain.PublicityInfo;
import com.zhishu.autonomy.publicity.service.PublicityCallbackService;
import org.springframework.stereotype.Service;

/**
 * @author zhishu
 * @date 2023-11-27 10:02
 */
@Service("publicityMaintenanceCallbackService")
public class PublicityMaintenanceCallBackServiceImpl implements PublicityCallbackService {

    //TODO 维修资金相关修改
   /* @Autowired
    RemoteMaintenanceProjectService remoteMaintenanceProjectService;*/

    @Override
    public void updateOfAddPublicity(PublicityInfo publicityInfo) {
        /*JsonResult<Boolean> result = remoteMaintenanceProjectService.updateProjectPublicityOfAdd(publicityInfo);
        System.out.println(result);
        result.getCheckedData();*/
    }

    @Override
    public void updateOfDelPublicity(PublicityInfo publicityInfo) {
        /*JsonResult<Boolean> result = remoteMaintenanceProjectService.updateProjectPublicityOfDel(publicityInfo);
        System.out.println(result);
        result.getCheckedData();*/
    }

    @Override
    public void updateOfPublicityRecord(PublicityInfo publicityInfo) {
    }

    @Override
    public void updateOfPublicityResult(PublicityInfo publicityInfo) {
       /* JsonResult<Boolean> result = remoteMaintenanceProjectService.updateProjectPublicityOfResult(publicityInfo);
        System.out.println(result);
        result.getCheckedData();*/
    }
}
