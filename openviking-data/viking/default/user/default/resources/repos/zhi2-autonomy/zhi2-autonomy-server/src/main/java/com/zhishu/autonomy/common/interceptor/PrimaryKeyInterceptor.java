package com.zhishu.autonomy.common.interceptor;

import cn.hutool.core.text.CharSequenceUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ReflectUtil;
import org.apache.ibatis.executor.Executor;
import org.apache.ibatis.mapping.MappedStatement;
import org.apache.ibatis.mapping.SqlCommandType;
import org.apache.ibatis.plugin.Interceptor;
import org.apache.ibatis.plugin.Intercepts;
import org.apache.ibatis.plugin.Invocation;
import org.apache.ibatis.plugin.Signature;
import org.springframework.stereotype.Component;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;

/**
 * 主键生成策略
 * <p>
 * 仅为迁移昆山代码使用，后期修改为使用mybatis-plus
 */
@Component
@Intercepts(@Signature(type = Executor.class, method = "update", args = {MappedStatement.class, Object.class}))
public class PrimaryKeyInterceptor implements Interceptor {
    /**
     * 需拦截的包前缀
     */
    private static String packagePrefix = "com.zhishu.autonomy";
    /**
     * 忽略
     */
    private static String[] ignores = new String[]{};


    @Override
    public Object intercept(Invocation invocation) throws Throwable {
        Object[] args = invocation.getArgs();
        // 主键字段
        String key = null;
        for (Object o : args) {
            if (o instanceof MappedStatement) {
                MappedStatement mappedStatement = (MappedStatement) o;
                String[] keyProperties = mappedStatement.getKeyProperties();
                if (!SqlCommandType.INSERT.equals(mappedStatement.getSqlCommandType())
                        || !CharSequenceUtil.startWith(mappedStatement.getId(), packagePrefix)
                        || (ignores.length > 0 && CharSequenceUtil.equalsAny(mappedStatement.getId(), ignores))
                        || keyProperties == null
                        || keyProperties.length == 0) {
                    return invocation.proceed();
                }
                key = keyProperties[0];
            } else {
                if (key != null) {
                    if (o instanceof Map) {
                        Map<Object, Object> map = (Map) o;
                        for (Map.Entry i : map.entrySet()) {
                            setKeyByType(key, i.getValue());
                        }
                    } else {
                        setKeyByType(key, o);
                    }
                }
            }
        }
        return invocation.proceed();
    }

    private void setKeyByType(String key, Object o) {
        if (o instanceof List) {
            List list = (List) o;
            for (Object i : list) {
                setKey(key, i);
            }
        } else {
            setKey(key, o);
        }
    }

    private void setKey(String key, Object o) {
        // 设置主键值
        Field keyField = ReflectUtil.getField(o.getClass(), key);
        if (keyField == null) {
            return;
        }
        Object fieldValue = ReflectUtil.getFieldValue(o, keyField);
        if (fieldValue == null) {
            Long primaryKey = generatePrimaryKey();
            ReflectUtil.setFieldValue(o, keyField, primaryKey);
        }
    }

    private Long generatePrimaryKey() {
        return IdUtil.getSnowflakeNextId();
    }
}
