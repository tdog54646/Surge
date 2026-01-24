package io.gateway.common.utils;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * @version 1.0.0
 * @description 集合工具类
 */
public class CollectionUtils {

    public static boolean isEmpty(Collection<?> collection){
        return collection == null || collection.isEmpty();
    }
    public static boolean isEmpty(Map<String, List<String>> map){
        return map == null || map.isEmpty();
    }
}
