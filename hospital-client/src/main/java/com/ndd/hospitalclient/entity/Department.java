package com.ndd.hospitalclient.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("departments")
public class Department {
    @TableId(type = IdType.AUTO)
    private Integer departmentId;

    private String name;

    private String description;

    private String departmentAddress;
}