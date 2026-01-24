package io.gateway.context.attribute;

/**
 * @version 1.0.0
 * @description 网关顶层属性接口
 */
public interface PolarisKey<T> {

    /**
     * 将Object对象转换成指定的类型
     */
    T cast(Object obj);
}
