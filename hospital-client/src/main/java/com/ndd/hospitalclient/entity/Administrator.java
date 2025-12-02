package com.ndd.hospitalclient.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName("administrators")
public class Administrator {
    @TableId(type = IdType.AUTO)
    private Integer adminId;

    private String username;

    private String password;

    private Date createdAt;

    private Date updatedAt;
}