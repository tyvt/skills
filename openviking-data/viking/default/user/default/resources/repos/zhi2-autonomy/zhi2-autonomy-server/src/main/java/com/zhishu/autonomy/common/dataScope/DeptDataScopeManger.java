package com.zhishu.autonomy.common.dataScope;

import com.zhishu.common.core.loginInfo.UserLoginInfo;
import com.zhishu.common.datascope.manager.DataScopeManager;
import com.zhishu.common.security.utils.SecurityUtils;
import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.company.api.company.RemoteCompanyService;
import com.zhishu.system.api.dept.RemoteDeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * zhi2-autonomy 模块专属的数据权限管理器
 * 使用 @Primary 确保在当前模块中优先使用此实现
 */
@Primary
@Component("autonomyDataScopeManager")
public class DeptDataScopeManger implements DataScopeManager {

    @Autowired
    private RemoteDeptService remoteDeptService;
    
    @Autowired
    private RemoteCompanyService remoteCompanyService;

    @Override
    public UserLoginInfo currentUser() {
        return SecurityUtils.getUserLoginInfo();
    }

    /**
     * 根据角色id查询自定义权限
     *
     * @param list 角色id列表
     * @return 部门id列表
     */
    @Override
    public List<Long> dataScopeCustomByRoleIds(List<Long> list) {
        JsonResult<List<Long>> listJsonResult = remoteDeptService.dataScopeCustomByIds(list);
        return Optional.ofNullable(listJsonResult.getData()).orElse(new ArrayList<>());
    }

    /**
     * 根据角色id查询自身及下级部门权限
     *
     * @param deptId 部门id
     * @return 部门id列表
     */
    @Override
    public List<Long> dataScopeDeptAndChildByRoleIds(Long deptId) {
        JsonResult<List<Long>> listJsonResult = remoteDeptService.dataScopeDeptAndChild(deptId);
        return Optional.ofNullable(listJsonResult.getData()).orElse(new ArrayList<>());
    }

    /**
     * 根据公司id查询公司及下级部门权限
     * @param companyRecordId 机构id
     * @return 部门id列表
     */
    public List<Long> listCompanyAndChildDeptIds(Long companyRecordId) {
        JsonResult<List<Long>> listJsonResult = remoteCompanyService.listCompanyAndChildDeptIds(companyRecordId);
        return Optional.ofNullable(listJsonResult.getData()).orElse(new ArrayList<>());
    }
}
