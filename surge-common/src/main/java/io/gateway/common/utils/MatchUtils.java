package io.gateway.common.utils;

/**
 * @version 1.0.0
 * @description 匹配工具类
 */
public class MatchUtils {

    private static final AntPathMatcher ANT_PATH_MATCHER = new AntPathMatcher();

    public static boolean isMatch(String pattern, String path){
        return ANT_PATH_MATCHER.match(pattern, path);
    }

}
