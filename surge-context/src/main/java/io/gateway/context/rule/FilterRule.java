package io.gateway.context.rule;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;

/**
 * @version 1.0.0
 * @description 过滤器配置
 */
@Data
public class FilterRule implements Serializable {
    @Serial
    private static final long serialVersionUID = -8088621615386373396L;
    /**
     * 过滤器唯一ID
     */
    private String id;
    /**
     * 过滤器规则，例如{"timeOut":200,"balance":random}
     */
    private String config;


    @Override
    public  boolean equals(Object o){
        if (this == o) return  true;

        if((o== null) || getClass() != o.getClass()){
            return false;
        }

        FilterRule filterRule =(FilterRule)o;
        return id.equals(filterRule.id);
    }

    @Override
    public  int hashCode(){
        return Objects.hash(id);
    }
}
