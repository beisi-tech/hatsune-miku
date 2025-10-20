package com.karson.common.model;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 实体类型字典表
 * @author ZKS
 * @TableName ar_entity_type_dict
 */
@TableName(value ="ar_entity_type_dict")
@Data
public class EntityTypeDict implements Serializable {
    /**
     * 实体类型id
     */
    @TableId
    private Integer id;

    /**
     * 类型名称，如标签/作者/社团
     */
    private String typeName;

    /**
     * 对应的表名
     */
    private String typeTable;
    /**
     * 召回系数
     */
    private Integer recalledCount;
    /**
     * 
     */
    private Date createTime;

    /**
     * 
     */
    private Date updateTime;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}