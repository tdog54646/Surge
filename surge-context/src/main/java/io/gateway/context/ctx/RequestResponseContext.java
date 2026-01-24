package io.gateway.context.ctx;


import io.gateway.common.utils.AssertUtil;
import io.gateway.common.utils.AssertUtils;
import io.gateway.context.attribute.AttributeKey;
import io.gateway.context.request.HttpSurgeRequest;
import io.gateway.context.response.SurgeResponseData;
import io.gateway.context.rule.FilterRule;
import io.gateway.context.rule.Rule;
import io.micrometer.core.instrument.Timer;
import io.netty.channel.ChannelHandlerContext;
import io.netty.util.ReferenceCountUtil;

/**
 * @version 1.0.0
 * @description 请求与响应上下文
 */
public class RequestResponseContext extends AbstractContext {

    private final HttpSurgeRequest request;

    private SurgeResponseData response;

    private Rule rule;

    private boolean gray;

    private Timer.Sample timerSample;

    public static RequestResponseContext getRequestResponseContext(String protocol,
                                                                   ChannelHandlerContext nettyContext,
                                                                   boolean keepAlive,
                                                                   HttpSurgeRequest request,
                                                                   Rule rule){
        AssertUtil.notNull(protocol, "protocol不能为空");
        AssertUtil.notNull(nettyContext, "nettyContext不能为空");
        AssertUtil.notNull(request, "HttpSurgeRequestRequest不能为空");
        AssertUtil.notNull(rule, "rule不能为空");
        return new RequestResponseContext(protocol, nettyContext, keepAlive, request, rule);
    }

    private RequestResponseContext(String protocol,
                                  ChannelHandlerContext nettyCcontext,
                                  boolean keepAlive,
                                  HttpSurgeRequest request,
                                  Rule rule){
        super(protocol, nettyCcontext, keepAlive);
        this.request = request;
        this.rule = rule;
    }

    @Override
    public Rule getRule() {
        return this.rule;
    }

    @Override
    public HttpSurgeRequest getRequest() {
        return this.request;
    }

    @Override
    public SurgeResponseData getResponse() {
        return this.response;
    }

    @Override
    public void setResponse(Object response) {
        this.response = (SurgeResponseData) response;
    }

    @Override
    public <T> T getRequiredAttribute(AttributeKey<T> key) {
        T value = getAttribute(key);
        AssertUtils.notNull(value, "获取的上下文属性为空, 此时的key为: " + key);
        return value;
    }

    @SuppressWarnings("unchecked")
    @Override
    public <T> T getAttributeOrDefault(AttributeKey<T> key, T defaultValue) {
        return (T) attributes.getOrDefault(key, defaultValue);
    }

    @Override
    public FilterRule getFilterRule(String filterId) {
        return rule.getFilterRule(filterId);
    }

    @Override
    public String getUniqueId() {
        return request.getUniqueId();
    }

    /**
     * 重写覆盖父类的方法，真正释放资源
     */
    @Override
    public void releaseRequest() {
        if(requestReleased.compareAndSet(false, true)) {
            ReferenceCountUtil.release(request.getFullHttpRequest());
        }
    }

    @Override
    public HttpSurgeRequest getOriginRequest() {
        return request;
    }

    @Override
    public HttpSurgeRequest getMudifyRequest() {
        return request;
    }

    @Override
    public void setGray(boolean gray) {
        this.gray = gray;
    }

    @Override
    public boolean isGray() {
        return gray;
    }

    @Override
    public void setTimerSample(Timer.Sample timerSample) {
        this.timerSample = timerSample;
    }

    @Override
    public Timer.Sample getTimerSample() {
        return timerSample;
    }
}
