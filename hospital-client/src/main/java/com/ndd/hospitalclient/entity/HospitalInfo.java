package com.ndd.hospitalclient.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("hospital_info")
public class HospitalInfo {
    @TableId(type = IdType.AUTO)
    private Integer infoId;

    private String name;

    private String address;

    private String phoneNumber;

    private String website;

    private String description;
}