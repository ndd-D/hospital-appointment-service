package com.ndd.hospitalclient.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.ndd.hospitalclient.dto.LoginDTO;
import com.ndd.hospitalclient.entity.Appointment;
import com.ndd.hospitalclient.entity.Doctor;
import com.ndd.hospitalclient.entity.MedicalRecord;
import com.ndd.hospitalclient.entity.Patient;
import com.ndd.hospitalclient.service.AppointmentService;
import com.ndd.hospitalclient.service.DoctorService;
import com.ndd.hospitalclient.service.MedicalRecordService;
import com.ndd.hospitalclient.service.PatientService;
import com.ndd.hospitalclient.utils.JwtUtils;
import com.ndd.hospitalclient.utils.MD5Utils;
import com.ndd.hospitalclient.utils.R;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@Slf4j
@RestController
@CrossOrigin(allowedHeaders = "*")
@RequestMapping("/doctor")//http://localhost:8082
public class DoctorController {
    @Autowired
    private DoctorService doctorService;
    @Autowired
    private MedicalRecordService medicalRecordService;
    @Autowired
    private AppointmentService appointmentService;
    @Autowired
    private PatientService patientService;


    @PostMapping("/login")
    public R loginUser(@RequestBody LoginDTO loginDTO) {
        // 1. 先校验前端参数非空（避免空指针）
        if (loginDTO.getUsername() == null || loginDTO.getUsername().trim().isEmpty() ||
                loginDTO.getPassword() == null || loginDTO.getPassword().trim().isEmpty()) {
            return R.error().message("用户名或密码不能为空");
        }

        // 2. 根据用户名查询医生信息
        Doctor doctor = doctorService.getOne(
                new QueryWrapper<Doctor>()
                        .eq("username", loginDTO.getUsername())
        );

        // 3. 密码校验（核心：明文加密后比对）
        if (doctor == null) {
            // 统一提示，避免暴露「用户名是否存在」
            return R.error().message("用户名或密码错误");
        }
        // 调用MD5工具类加密前端明文密码
        String encryptPwd = MD5Utils.encrypt(loginDTO.getPassword());
        if (!doctor.getPassword().equals(encryptPwd)) {
            return R.error().message("用户名或密码错误");
        }

        // 4. 生成Token（用医生表的doctorId，避免依赖loginDTO的空值）
        String token = JwtUtils.generateToken(doctor.getDoctorId(), doctor.getUsername());

        // 5. 返回结果（可隐藏密码等敏感信息）
        return R.ok()
                .data("token", token)
                .data("doctorInfo", doctor);
    }

    @GetMapping("/medicalRecord/{patientId}")
    public R getMedicalRecord(@PathVariable Integer patientId) {
        List<MedicalRecord> medicalRecords = medicalRecordService.getMedicalRecordByPatientId(patientId);
        System.out.println("medical----fuck----"+medicalRecords.isEmpty());
        return R.ok().data(medicalRecords);
    }

    //获取当天预约列表
    @GetMapping("/appointments")
    public R getCurrentPatients(@RequestHeader("Authorization") String token) {
        // 1. 打印关键信息，验证Token解析结果
        log.info("原始Authorization: {}", token);
        if (!token.startsWith("Bearer ")) {
            log.error("Token格式错误，未以Bearer 开头");
            return R.error();
        }
        token = token.substring(7);
        log.info("截取后Token: {}", token);

        // 2. 解析doctorId并打印（关键！先确认ID是否有效）
        Integer doctorId = JwtUtils.getDoctorIdFromToken(token);
        log.info("解析出的doctorId: {}", doctorId);

        // 3. 先校验doctorId合法性
        if (doctorId == null || doctorId <= 0) {
            log.error("doctorId解析失败或无效：{}", doctorId);
            return R.error();
        }

        // 4. 执行查询并打印结果数量
        List<Appointment> appointments = appointmentService.getCurrentDayAppointmentsByDoctorId(doctorId);
        log.info("医生ID:{} 当日预约记录数: {}", doctorId, appointments.size());
        return R.ok().data(appointments);
    }

    //根据病人id获取病人信息
    @GetMapping("/patient/{patientId}")
    public R queryPatientById(@PathVariable Integer patientId) {
        Patient patient = patientService.getById(patientId);
        return R.ok().data(patient);
    }

    //修改预约状态
    @PutMapping("/appointment/{appointmentId}")
    public R updateAppointmentStatus(@PathVariable Integer appointmentId) {
        Appointment appointment = appointmentService.getById(appointmentId);
        appointment.setStatus(Appointment.Status.completed);
        appointmentService.updateById(appointment);
        return R.ok();
    }

    //编写病历
    @PostMapping("/medicalRecord")
    public R addMedicalRecord(@RequestBody MedicalRecord medicalRecord, @RequestHeader("Authorization") String token) {
        token = token.substring(7);
        Integer doctorId = JwtUtils.getDoctorIdFromToken(token);
        medicalRecord.setDoctorId(doctorId);
        return medicalRecordService.save(medicalRecord) ? R.ok() : R.error();
    }

    //查看自己写的病历
    @GetMapping("/medicalRecord")
    public R getMyMedicalRecord(@RequestHeader("Authorization") String token) {
        token = token.substring(7);
        Integer doctorId = JwtUtils.getDoctorIdFromToken(token);
        List<MedicalRecord> medicalRecords = medicalRecordService.getMedicalRecordByDoctorId(doctorId);
        return R.ok().data(medicalRecords);
    }
}
