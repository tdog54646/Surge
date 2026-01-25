package io.gateway.common.constants;

/**
 * @version 1.0.0
 * @description 协议相关常量
 */
public interface Protocol {

    String HTTP = "http";
    String RPC = "rpc";
    String WEBSOCKET = "websocket";

    static boolean isHttp(String protocol){
        return HTTP.equals(protocol);
    }
    static boolean isRpc(String protocol){
        return RPC.equals(protocol);
    }
    static boolean isWebSocket(String protocol){
        return WEBSOCKET.equals(protocol);
    }
}
