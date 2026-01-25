package io.gateway.context.factory;



import io.gateway.common.constants.Constants;
import io.gateway.common.constants.Protocol;
import io.gateway.common.enums.NullException;
import io.gateway.common.enums.ResponseCode;
import io.gateway.common.exception.NoMatchPathException;
import io.gateway.common.utils.MatchUtils;
import io.gateway.context.attribute.AttributeKeyFactory;
import io.gateway.context.cache.ConfigCache;
import io.gateway.context.cache.ConfigCacheFactory;
import io.gateway.context.ctx.RequestResponseContext;
import io.gateway.context.ctx.SurgeContext;
import io.gateway.context.definition.ServiceDefinition;
import io.gateway.context.invoker.ServiceInvoker;
import io.gateway.context.request.DefaultHttpSurgeRequest;
import io.gateway.context.request.HttpSurgeRequest;
import io.gateway.context.rule.Rule;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.http.*;
import org.apache.commons.lang3.StringUtils;

import java.net.InetSocketAddress;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.Map;


/**
 * @version 1.0.0
 * @description 获取请求信息工厂类
 */
public class RequestFactory {

    /**
     * 获取网关上下文
     */
    public static SurgeContext getContext(FullHttpRequest fullHttpRequest, ChannelHandlerContext ctx){
        // 获取请求request对象数据
        HttpSurgeRequest request = getRequest(fullHttpRequest, ctx);
        // 获取服务定义信息
        ServiceDefinition definition = getServiceDefinition(request);
        // 如果路径匹配失败，则直接抛出异常
        if (!MatchUtils.isMatch(definition.getPatternPath(), request.getPath())){
            throw new NoMatchPathException();
        }

        ServiceInvoker serviceInoker = getServiceInoker(request, definition);
        String ruleId = serviceInoker.getRuleId();
        ConfigCache cache = ConfigCacheFactory.getInstance();
        Rule rule = cache.getRule(ruleId);
        SurgeContext context = RequestResponseContext.getRequestResponseContext(definition.getProtocol(), ctx, HttpUtil.isKeepAlive(fullHttpRequest), request, rule);
        context.setServerReceiveRequestTime(request.getBeginTime());
        putContext(context, serviceInoker);
        return context;
    }

    /**
     * 获取网关上下文
     */
    private static HttpSurgeRequest getRequest(FullHttpRequest fullHttpRequest, ChannelHandlerContext ctx){
        HttpHeaders headers = fullHttpRequest.headers();
        String uniqueId = headers.get(Constants.UNIQUE_ID);
        if (StringUtils.isEmpty(uniqueId)){
            throw new NullException(ResponseCode.REQUEST_PARSE_ERROR_NO_UNIQUEID);
        }
        String host = headers.get(HttpHeaderNames.HOST);
        HttpMethod method = fullHttpRequest.getMethod();
        String uri = fullHttpRequest.uri();
        String clientIp = getClientIp(ctx, fullHttpRequest);
        String contentType = HttpUtil.getMimeType(fullHttpRequest) == null ? null : HttpUtil.getMimeType(fullHttpRequest).toString();
        Charset charset = HttpUtil.getCharset(fullHttpRequest, StandardCharsets.UTF_8);
        return new DefaultHttpSurgeRequest(uniqueId, charset, clientIp, host, uri, method, contentType, headers, fullHttpRequest);
    }

    /**
     * 获取客户端的ip地址
     */
    private static String getClientIp(ChannelHandlerContext ctx, FullHttpRequest request) {
        String forwardedValue = request.headers().get(Constants.HTTP_FORWARD_SEPARATOR);

        String clientIp = null;
        if(StringUtils.isNotEmpty(forwardedValue)) {
            List<String> values = Arrays.asList(forwardedValue.split(Constants.FORWARD_VALUE_SPLIT));
            if(values.size() >= 1 && StringUtils.isNotBlank(values.get(0))) {
                clientIp = values.get(0);
            }
        }
        if(clientIp == null) {
            InetSocketAddress inetSocketAddress = (InetSocketAddress)ctx.channel().remoteAddress();
            clientIp = inetSocketAddress.getAddress().getHostAddress();
        }
        return clientIp;
    }



    /**
     * 获取服务定义信息
     */
    public static ServiceDefinition getServiceDefinition(HttpSurgeRequest request){
        ServiceDefinition definition = ConfigCacheFactory.getInstance().getServiceDefinition(request.getUniqueId());
        if (definition == null){
            throw new NullException(ResponseCode.SERVICE_DEFINITION_NOT_FOUND);
        }
        return definition;
    }


    /**
     * 根据上下文和服务定义信息获取ServiceInvoker
     */
    private static ServiceInvoker getServiceInoker(HttpSurgeRequest context, ServiceDefinition definition){
        Map<String, ServiceInvoker> invokerMap = definition.getInvokerMap();
        ServiceInvoker serviceInvoker = invokerMap.get(context.getPath());
        if (serviceInvoker == null){
            throw new NullException(ResponseCode.SERVICE_INVOKER_NOT_FOUND);
        }
        return serviceInvoker;
    }

    /**
     * 将上下文信息设置到Context
     */
    private static void putContext(SurgeContext context, ServiceInvoker invoker){
        switch (context.getProtocol()){
            case Protocol.HTTP -> context.putAttribute(AttributeKeyFactory.getHttpInvoker(), invoker);
            case Protocol.RPC -> context.putAttribute(AttributeKeyFactory.getRpcInvoker(), invoker);
            case Protocol.WEBSOCKET -> context.putAttribute(AttributeKeyFactory.getWebSocketInvoker(), invoker);
            default -> context.putAttribute(AttributeKeyFactory.getHttpInvoker(), invoker);
        }
    }
}
