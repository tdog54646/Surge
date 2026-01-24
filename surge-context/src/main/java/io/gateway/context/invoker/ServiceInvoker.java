package io.gateway.context.invoker;

/**
 * @version 1.0.0
 * @description 服务调用
 */
public interface ServiceInvoker extends SurgeInvoker {

    /**
     * 获取规则id
     */
    String getRuleId();

    /**
     * 设置规则id
     */
    void setRuleId(String ruleId);
}
