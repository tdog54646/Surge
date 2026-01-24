package io.gateway.context.definition;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;

/**
 * @version 1.0.0
 * @description 服务实例模型类
 */
@Data
public class ServiceInstance implements Serializable {
    @Serial
    private static final long serialVersionUID = 5619791680423497652L;

    /**
     * 	服务实例ID: ip:port
     */
    protected String instanceId;

    /**
     * 	服务id，一般由serviceId:version组成
     */
    protected String uniqueId;

    /**
     * 	服务实例地址： ip
     */
    protected String address;

    /**
     * 端口
     */
    protected int port;

    /**
     * 	标签信息
     */
    protected String tags;

    /**
     * 	权重信息
     */
    protected Integer weight = 1;

    /**
     * 	服务注册的时间戳，主要用于注册
     */
    protected long registerTime;

    /**
     * 	服务实例启用禁用
     */
    protected boolean enable = true;

    /**
     * 	服务实例对应的版本号
     */
    protected String version;

    /**
     * 是否是灰度发布
     */
    private boolean gray;

    public ServiceInstance() {
    }

    public ServiceInstance(String instanceId, String uniqueId, String address, String tags, Integer weight,
                           long registerTime, boolean enable, String version, boolean gray) {
        this.instanceId = instanceId;
        this.uniqueId = uniqueId;
        this.address = address;
        this.tags = tags;
        this.weight = weight;
        this.registerTime = registerTime;
        this.enable = enable;
        this.version = version;
        this.gray = gray;
    }

    @Override
    public boolean equals(Object o) {
        if(this == o) return true;
        if(getClass() != o.getClass()) return false;
        ServiceInstance serviceInstance = (ServiceInstance)o;
        return Objects.equals(instanceId, serviceInstance.instanceId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(instanceId);
    }


}
