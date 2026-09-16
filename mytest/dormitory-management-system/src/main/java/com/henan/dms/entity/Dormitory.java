package com.henan.dms.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("dormitory")
public class Dormitory implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    private Integer id;

    @NotNull(message = "楼宇ID不能为空")
    private Integer buildingId;

    @NotBlank(message = "宿舍编号不能为空")
    private String name;

    private Integer type;
    private Integer available;
    private String telephone;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
