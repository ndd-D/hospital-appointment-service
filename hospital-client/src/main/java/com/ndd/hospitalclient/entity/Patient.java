package com.ndd.hospitalclient.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName("patients")
public class Patient {
    @TableId(type = IdType.AUTO)
    private Integer patientId;

    private String username;

    private String password;

    private String email;

    private String phoneNumber;

    private String patientName;

    private Gender gender;

    private Date dateOfBirth;

    private String address;

    private String healthCardNumber;

    private Date createdAt;

    private Date updatedAt;

    public enum Gender {
        male,
        female,
        other
    }
}