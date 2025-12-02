package com.ndd.hospitalclient.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.EnumValue; // 必须导入
import lombok.Data;
import java.util.Date;

@Data
@TableName("appointments")
public class Appointment {
    @TableId(type = IdType.AUTO)
    private Integer appointmentId;

    private Integer patientId;

    private Integer doctorId;

    private Integer departmentId;

    private Date appointmentTime;

    private AppointmentPeriod appointmentPeriod; // 枚举类型不变

    private Integer callNumber;

    private Status status; // 枚举类型不变

    public enum AppointmentPeriod {
        morning(0),
        afternoon(1);

        @EnumValue
        private final int code;

        AppointmentPeriod(int code) {
            this.code = code;
        }

        public int getCode() {
            return code;
        }
    }

    public enum Status {
        confirmed(0),
        completed(1),
        cancelled(2);

        @EnumValue // 注解加在code字段上
        private final int code;

        Status(int code) {
            this.code = code;
        }

        public int getCode() {
            return code;
        }
    }
}