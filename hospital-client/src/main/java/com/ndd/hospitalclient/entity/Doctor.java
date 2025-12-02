package com.ndd.hospitalclient.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName("doctors")
public class Doctor {
    @TableId(type = IdType.AUTO)
    private Integer doctorId;

    private String username;

    private String password;

    private String fullName;

    private String specialty;

    private String qualification;

    private String licenseNumber;

    private Date createdAt;

    private Date updatedAt;

    private Integer departmentId;

    // 新增字段：上午可预约人数上限
    private Integer morningAppointmentLimit;

    // 新增字段：下午可预约人数上限
    private Integer afternoonAppointmentLimit;
}