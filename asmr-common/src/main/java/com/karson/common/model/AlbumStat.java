package com.karson.common.model;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@Schema(description = "AlbumStat")
@TableName("ar_album_stat")
public class AlbumStat extends BaseEntity {

	private static final long serialVersionUID = 1L;

	@Schema(description = "专辑id")
	@TableField("album_id")
	private Integer albumId;

	@Schema(description = "统计类型")
	@TableField("stat_type")
	private String statType;

	@Schema(description = "统计数目")
	@TableField("stat_num")
	private Integer statNum;

}