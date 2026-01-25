package io.gateway.exector.response;


import io.gateway.common.time.SystemClock;
import io.gateway.context.ctx.SurgeContext;
import io.gateway.context.factory.ResponseFactory;
import io.gateway.context.response.SurgeResponseData;
import io.netty.channel.ChannelFutureListener;
import io.netty.handler.codec.http.FullHttpResponse;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpHeaderValues;

/**
 * @version 1.0.0
 * @description 响应帮助类
 */
public class ResponseHelper {

    public static void sendResponse(SurgeContext context) {

        //	设置响应时间
        context.setServerSendResponseTime(SystemClock.millisClock().now());
        //	释放资源
        context.releaseRequest();

        // 向客户端写回响应
        if(context.isWritten()) {
            FullHttpResponse httpResponse = ResponseFactory.getHttpResponse(context, (SurgeResponseData) context.getResponse());
            if (!context.isKeepAlive()){
                context.getNettyContext().writeAndFlush(httpResponse).addListener(ChannelFutureListener.CLOSE);
            }else{  //如果是长连接
                httpResponse.headers().set(HttpHeaderNames.CONNECTION, HttpHeaderValues.KEEP_ALIVE);
                context.getNettyContext().writeAndFlush(httpResponse);  // 通过Netty回写数据
            }
            context.completed();
        }else if (context.isCompleted()){
            // 完成后执行回调函数
            context.invokeCallback();
        }
    }
}
