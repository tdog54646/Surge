package io.gateway.context.response;

import io.gateway.common.enums.ResponseCode;
import org.asynchttpclient.Response;

/**
 * @version 1.0.0
 * @description 响应顶层接口
 */
public interface SurgeResponse {

    /**
     * 获取网关的响应对象
     */
    SurgeResponseData getSurgeResponse(Response response);

    /**
     * 获取网关的响应对象
     */
    SurgeResponseData getSurgeResponse(ResponseCode code);

    /**
     * 获取网关的响应对象
     */
    SurgeResponseData getSurgeResponse(ResponseCode code, Object ... args);

    /**
     * 获取网关响应对象
     */
    SurgeResponseData getSurgeResponse(Object content);
}
