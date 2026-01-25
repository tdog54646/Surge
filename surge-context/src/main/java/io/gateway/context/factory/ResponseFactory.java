package io.gateway.context.factory;


import io.gateway.common.constants.Constants;
import io.gateway.common.enums.ResponseCode;
import io.gateway.context.ctx.SurgeContext;
import io.gateway.context.response.DefaultSurgeResponse;
import io.gateway.context.response.SurgeResponse;
import io.gateway.context.response.SurgeResponseData;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.handler.codec.http.*;

import java.util.Objects;

/**
 * @version 1.0.0
 * @description 获取响应信息工厂类
 */
public class ResponseFactory {

    private static final SurgeResponse Surge_RESPONSE = new DefaultSurgeResponse();

    /**
     * 获取响应对象
     */
    public static FullHttpResponse getHttpResponse(ResponseCode responseCode){
        SurgeResponseData response = Surge_RESPONSE.getSurgeResponse(responseCode);
        DefaultFullHttpResponse httpResponse = new DefaultFullHttpResponse(HttpVersion.HTTP_1_1,
                HttpResponseStatus.INTERNAL_SERVER_ERROR,
                Unpooled.wrappedBuffer(response.getContent().getBytes()));
        httpResponse.headers().set(HttpHeaderNames.CONTENT_TYPE, HttpHeaderValues.APPLICATION_JSON.concat(";charset=utf-8"));
        httpResponse.headers().set(HttpHeaderNames.CONTENT_LENGTH, httpResponse.content().readableBytes());
        return httpResponse;
    }

    /**
     * 获取FullHttpResponse对象
     */
    public static FullHttpResponse getHttpResponse(SurgeContext context, SurgeResponseData response){
        ByteBuf content;
        if(Objects.nonNull(response.getFutureResponse())) {
            content = Unpooled.wrappedBuffer(response.getFutureResponse().getResponseBodyAsByteBuffer());
        }
        else if(response.getContent() != null) {
            content = Unpooled.wrappedBuffer(response.getContent().getBytes());
        }
        else {
            content = Unpooled.wrappedBuffer(Constants.BLANK_SEPARATOR_1.getBytes());
        }
        if(Objects.isNull(response.getFutureResponse())) {
            DefaultFullHttpResponse httpResponse = new DefaultFullHttpResponse(HttpVersion.HTTP_1_1, response.getHttpResponseStatus(),  content);
            httpResponse.headers().add(response.getResponseHeaders());
            httpResponse.headers().add(response.getExtraResponseHeaders());
            httpResponse.headers().set(HttpHeaderNames.CONTENT_LENGTH, httpResponse.content().readableBytes());
            return httpResponse;
        } else {
            response.getFutureResponse().getHeaders().add(response.getExtraResponseHeaders());
            DefaultFullHttpResponse httpResponse = new DefaultFullHttpResponse(HttpVersion.HTTP_1_1,
                    HttpResponseStatus.valueOf(response.getFutureResponse().getStatusCode()),
                    content);
            httpResponse.headers().add(response.getFutureResponse().getHeaders());
            return httpResponse;
        }
    }
}
