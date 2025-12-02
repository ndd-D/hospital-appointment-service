package com.ndd.hospitalclient.controller;

import com.ndd.hospitalclient.entity.Appointment;
import com.ndd.hospitalclient.entity.Department;
import com.ndd.hospitalclient.entity.Doctor;
import com.ndd.hospitalclient.entity.MedicalRecord;
import com.ndd.hospitalclient.service.AppointmentService;
import com.ndd.hospitalclient.service.DepartmentService;
import com.ndd.hospitalclient.service.DoctorService;
import com.ndd.hospitalclient.service.MedicalRecordService;
import com.ndd.hospitalclient.utils.JwtUtils;
import com.ndd.hospitalclient.utils.R;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@CrossOrigin(allowedHeaders = "*")
@RequestMapping("/patient")
public class PatientController {
    @Autowired
    private MedicalRecordService medicalRecordService;
    @Autowired
    private AppointmentService appointmentService;
    @Autowired
    private DoctorService doctorService;
    @Autowired
    private DepartmentService departmentService;

    //获取病历信息
    @GetMapping("/medicalRecord")
    public R getMedicalRecord(@RequestHeader("Authorization") String token) {
        token = token.substring(7);
        Integer patientId = JwtUtils.getPatientIdFromToken(token);
        List<MedicalRecord> medicalRecords = medicalRecordService.getMedicalRecordByPatientId(patientId);
        return R.ok().data(medicalRecords);
    }

    //提交预约
    @PostMapping("/appointment")
    public R submitAppointment(@RequestHeader("Authorization") String token, @RequestBody Appointment appointment) {
        token = token.substring(7);
        Integer patientId = JwtUtils.getPatientIdFromToken(token);
        System.out.println(patientId);
        return appointmentService.submitAppointment(
                patientId,
                appointment.getDoctorId(),
                appointment.getDepartmentId(),
                appointment.getAppointmentTime(),
                appointment.getAppointmentPeriod()
        ) ? R.ok() : R.error();
    }

    //取消预约
    @PutMapping("/appointment/{appointmentId}")
    public R cancelAppointment(@PathVariable Integer appointmentId) {
        return appointmentService.cancelAppointment(appointmentId) ? R.ok() : R.error();
    }

    //获取预约信息
    @GetMapping("/appointment")
    public R getAppointment(@RequestHeader("Authorization") String token) {
        // 1. 打印原始Token（注意脱敏，仅调试用）
        log.info("原始Token: {}", token);
        token = token.substring(7);
        log.info("截取后Token: {}", token);

        // 2. 解析patientId并打印
        Integer patientId = JwtUtils.getPatientIdFromToken(token);
        log.info("解析出的patientId: {}", patientId);

        // 3. 校验patientId是否为空
        if (patientId == null) {
            log.error("Token解析失败，patientId为空");
            return R.error();
        }

        List<Appointment> appointments = appointmentService.getAppointmentByPatientId(patientId);
        log.info("查询到的预约记录数: {}", appointments.size()); // 打印数据量
        return R.ok().data(appointments);
    }

    //获取预约详细信息
    @GetMapping("/appointment/{appointmentId}")
    public R getAppointmentDetail(@PathVariable Integer appointmentId) {
        Appointment appointment = appointmentService.getById(appointmentId);
        Doctor doctor = doctorService.getById(appointment.getDoctorId());
        Department department = departmentService.getById(appointment.getDepartmentId());
        //合并成列表
        return R.ok().data(List.of(appointment, doctor, department));
    }
}
