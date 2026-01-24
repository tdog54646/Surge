package io.gateway.context.cache;

/**
 * @version 1.0.0
 * @description 配置缓存工厂类
 */
public class ConfigCacheFactory {

    private static class SingletonHolder {
        private static final ConfigCache INSTANCE = new ContextConfigCache();
    }

    public static ConfigCache getInstance(){
        return SingletonHolder.INSTANCE;
    }
}
