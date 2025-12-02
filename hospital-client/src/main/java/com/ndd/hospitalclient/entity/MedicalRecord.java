package com.ndd.hospitalclient.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName("medical_records")
public class MedicalRecord {
    @TableId(type = IdType.AUTO)
    private Integer recordId;

    private Integer patientId;

    private Integer doctorId;

    private Integer appointmentId;

    private String diagnosis;

    private String prescription;

    private String notes;

    private Date followUpDate;

    private Integer followUpDepartmentId;

    private String followUpNotes;

    private Date createdAt;
}