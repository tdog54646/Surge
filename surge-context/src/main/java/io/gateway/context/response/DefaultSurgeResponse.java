package io.gateway.context.response;

import com.alibaba.fastjson.JSONObject;
import io.gateway.common.constants.Constants;
import io.gateway.common.enums.ResponseCode;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpHeaderValues;
import io.netty.handler.codec.http.HttpResponseStatus;
import org.asynchttpclient.Response;

/**
 * @version 1.0.0
 * @description 响应实现类
 */
public class DefaultSurgeResponse implements SurgeResponse{
    @Override
    public SurgeResponseData getSurgeResponse(Response response) {
        SurgeResponseData resposeData = new SurgeResponseData();
        resposeData.setFutureResponse(response);
        resposeData.setHttpResponseStatus(HttpResponseStatus.valueOf(response.getStatusCode()));
        return resposeData;
    }

    @Override
    public SurgeResponseData getSurgeResponse(ResponseCode code) {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put(Constants.STATUS, code.getStatus().code());
        jsonObject.put(Constants.CODE, code.getCode());
        jsonObject.put(Constants.MESSAGE, code.getMessage());
        SurgeResponseData resposeData = new SurgeResponseData();
        resposeData.setHttpResponseStatus(code.getStatus());
        resposeData.putHeader(HttpHeaderNames.CONTENT_TYPE,HttpHeaderValues.APPLICATION_JSON + ";charset=utf-8");
        resposeData.setContent(jsonObject.toJSONString());
        return resposeData;
    }

    @Override
    public SurgeResponseData getSurgeResponse(ResponseCode code, Object... args) {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put(Constants.STATUS, code.getStatus().code());
        jsonObject.put(Constants.CODE, code.getCode());
        jsonObject.put(Constants.MESSAGE, code.getMessage());
        SurgeResponseData resposeData = new SurgeResponseData();
        resposeData.setHttpResponseStatus(code.getStatus());
        resposeData.putHeader(HttpHeaderNames.CONTENT_TYPE,HttpHeaderValues.APPLICATION_JSON + ";charset=utf-8");
        resposeData.setContent(jsonObject.toJSONString());
        return resposeData;
    }

    @Override
    public SurgeResponseData getSurgeResponse(Object content) {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put(Constants.STATUS, ResponseCode.SUCCESS.getStatus().code());
        jsonObject.put(Constants.CODE, ResponseCode.SUCCESS.getCode());
        jsonObject.put(Constants.DATA, content);
        SurgeResponseData resposeData = new SurgeResponseData();
        resposeData.setHttpResponseStatus(ResponseCode.SUCCESS.getStatus());
        resposeData.putHeader(HttpHeaderNames.CONTENT_TYPE,
                HttpHeaderValues.APPLICATION_JSON + ";charset=utf-8");
        resposeData.setContent(jsonObject.toJSONString());
        return resposeData;
    }
}
