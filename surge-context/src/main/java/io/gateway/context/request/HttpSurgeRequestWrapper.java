package io.gateway.context.request;

import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.http.FullHttpRequest;
import lombok.Data;

/**
 * @version 1.0.0
 * @description 请求包装类
 */
@Data
public class HttpSurgeRequestWrapper {

    /**
     * 真正发出请求的对象
     */
    private FullHttpRequest fullHttpRequest;

    /**
     * Netty中的上下文对象
     */
    private ChannelHandlerContext ctx;

}
