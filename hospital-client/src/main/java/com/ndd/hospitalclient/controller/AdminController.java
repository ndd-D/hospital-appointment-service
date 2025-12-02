package com.ndd.hospitalclient.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import com.ndd.hospitalclient.dto.LoginDTO;
import com.ndd.hospitalclient.entity.*;
import com.ndd.hospitalclient.service.*;
import com.ndd.hospitalclient.utils.JwtUtils;
import com.ndd.hospitalclient.utils.MD5Utils;
import com.ndd.hospitalclient.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(allowedHeaders = "*")
@RequestMapping("/admin")//http://localhost:8083
public class AdminController {

    @Autowired private PatientService patientService;
    @Autowired private DoctorService doctorService;
    @Autowired private DepartmentService departmentService;
    @Autowired private AppointmentService appointmentService;
    @Autowired private MedicalRecordService medicalRecordService;
    @Autowired private AdministratorService administratorService;
    @Autowired private HospitalInfoService hospitalInfoService;

    // ---------------------- 患者管理 ----------------------
    @GetMapping("/patients")
    public R patientPage(
            @RequestParam(defaultValue = "1") Integer current,
            @RequestParam(defaultValue = "10") Integer size) {
        return R.ok().data(patientService.page(new Page<>(current, size)));
    }

    @PostMapping("/patients")
    public R addPatient(@RequestBody Patient patient) {
        return patientService.save(patient) ? R.ok() : R.error();
    }

    @PutMapping("/patients/{id}")
    public R updatePatient(@PathVariable Integer id, @RequestBody Patient patient) {
        patient.setPatientId(id);
        return patientService.updateById(patient) ? R.ok() : R.error();
    }

    @DeleteMapping("/patients/{id}")
    public R deletePatient(@PathVariable Integer id) {
        return patientService.removeById(id) ? R.ok() : R.error();
    }

    // ---------------------- 医生管理 ----------------------
    @GetMapping("/doctors")
    public R doctorPage(
            @RequestParam(defaultValue = "1") Integer current,
            @RequestParam(defaultValue = "10") Integer size) {
        return R.ok().data(doctorService.page(new Page<>(current, size)));
    }

    @PostMapping("/doctors")
    public R addDoctor(@RequestBody Doctor doctor) {
        return doctorService.save(doctor) ? R.ok() : R.error();
    }

    @PutMapping("/doctors/{id}")
    public R updateDoctor(@PathVariable Integer id, @RequestBody Doctor doctor) {
        doctor.setDoctorId(id);
        return doctorService.updateById(doctor) ? R.ok() : R.error();
    }

    @DeleteMapping("/doctors/{id}")
    public R deleteDoctor(@PathVariable Integer id) {
        return doctorService.removeById(id) ? R.ok() : R.error();
    }

    // ---------------------- 科室管理 ----------------------
    @GetMapping("/departments")
    public R departmentPage(
            @RequestParam(defaultValue = "1") Integer current,
            @RequestParam(defaultValue = "10") Integer size) {
        return R.ok().data(departmentService.page(new Page<>(current, size)));
    }

    @PostMapping("/departments")
    public R addDepartment(@RequestBody Department department) {
        return departmentService.save(department) ? R.ok() : R.error();
    }

    @PutMapping("/departments/{id}")
    public R updateDepartment(@PathVariable Integer id, @RequestBody Department department) {
        department.setDepartmentId(id);
        return departmentService.updateById(department) ? R.ok() : R.error();
    }

    @DeleteMapping("/departments/{id}")
    public R deleteDepartment(@PathVariable Integer id) {
        return departmentService.removeById(id) ? R.ok() : R.error();
    }

    // ---------------------- 预约管理 ----------------------
    @GetMapping("/appointments")
    public R appointmentPage(
            @RequestParam(defaultValue = "1") Integer current,
            @RequestParam(defaultValue = "10") Integer size) {
        return R.ok().data(appointmentService.page(new Page<>(current, size)));
    }

    @PostMapping("/appointments")
    public R addAppointment(@RequestBody Appointment appointment) {
        return appointmentService.save(appointment) ? R.ok() : R.error();
    }

    @PutMapping("/appointments/{id}")
    public R updateAppointment(@PathVariable Integer id, @RequestBody Appointment appointment) {
        appointment.setAppointmentId(id);
        return appointmentService.updateById(appointment) ? R.ok() : R.error();
    }

    @DeleteMapping("/appointments/{id}")
    public R deleteAppointment(@PathVariable Integer id) {
        return appointmentService.removeById(id) ? R.ok() : R.error();
    }

    // ---------------------- 病历管理 ----------------------
    @GetMapping("/medical-records")
    public R medicalRecordPage(
            @RequestParam(defaultValue = "1") Integer current,
            @RequestParam(defaultValue = "10") Integer size) {
        return R.ok().data(medicalRecordService.page(new Page<>(current, size)));
    }

    @PostMapping("/medical-records")
    public R addMedicalRecord(@RequestBody MedicalRecord medicalRecord) {
        return medicalRecordService.save(medicalRecord) ? R.ok() : R.error();
    }

    @PutMapping("/medical-records/{id}")
    public R updateMedicalRecord(@PathVariable Integer id, @RequestBody MedicalRecord medicalRecord) {
        medicalRecord.setRecordId(id);
        return medicalRecordService.updateById(medicalRecord) ? R.ok() : R.error();
    }

    @DeleteMapping("/medical-records/{id}")
    public R deleteMedicalRecord(@PathVariable Integer id) {
        return medicalRecordService.removeById(id) ? R.ok() : R.error();
    }

    // ---------------------- 管理员管理 ----------------------
    @GetMapping("/administrators")
    public R administratorPage(
            @RequestParam(defaultValue = "1") Integer current,
            @RequestParam(defaultValue = "10") Integer size) {
        return R.ok().data(administratorService.page(new Page<>(current, size)));
    }

    @PostMapping("/administrators")
    public R addAdministrator(@RequestBody Administrator administrator) {
        return administratorService.save(administrator) ? R.ok() : R.error();
    }

    @PutMapping("/administrators/{id}")
    public R updateAdministrator(@PathVariable Integer id, @RequestBody Administrator administrator) {
        administrator.setAdminId(id);
        return administratorService.updateById(administrator) ? R.ok() : R.error();
    }

    @DeleteMapping("/administrators/{id}")
    public R deleteAdministrator(@PathVariable Integer id) {
        return administratorService.removeById(id) ? R.ok() : R.error();
    }

    // ---------------------- 医院信息管理 ----------------------
    @GetMapping("/hospital-info")
    public R getHospitalInfo(
            @RequestParam(defaultValue = "1") Integer current,
            @RequestParam(defaultValue = "10") Integer size) {
        return R.ok().data(hospitalInfoService.page(new Page<>(current, size)));
    }

    @PostMapping("/hospital-info")
    public R addHospitalInfo(@RequestBody HospitalInfo hospitalInfo) {
        return hospitalInfoService.save(hospitalInfo) ? R.ok() : R.error();
    }

    @PutMapping("/hospital-info/{id}")
    public R updateHospitalInfo(@PathVariable Integer id, @RequestBody HospitalInfo hospitalInfo) {
        hospitalInfo.setInfoId(id);
        return hospitalInfoService.updateById(hospitalInfo) ? R.ok() : R.error();
    }

    @DeleteMapping("/hospital-info/{id}")
    public R deleteHospitalInfo(@PathVariable Integer id) {
        return hospitalInfoService.removeById(id) ? R.ok() : R.error();
    }

    // ---------------------- 管理员登录 ----------------------
    @PostMapping("/login")
    public R login(@RequestBody LoginDTO loginDTO) {
        // 1. 校验前端参数非空
        if (loginDTO.getUsername() == null || loginDTO.getUsername().isEmpty()
                || loginDTO.getPassword() == null || loginDTO.getPassword().isEmpty()) {
            return R.error().message("用户名或密码不能为空");
        }

        // 2. 查询管理员（按用户名）
        Administrator admin = administratorService.getOne(
                new QueryWrapper<Administrator>()
                        .eq("username", loginDTO.getUsername())
        );

        // 3. 密码校验（核心修改：加密后比对）
        if (admin == null) {
            return R.error().message("用户名或密码错误"); // 统一提示，避免暴露用户存在性
        }

        // 前端明文密码 → MD5加密 → 和数据库密文比对
        String encryptPwd = MD5Utils.encrypt(loginDTO.getPassword());

        if (!admin.getPassword().equals(encryptPwd)) {
            return R.error().message("用户名或密码错误");
        }

        // 4. 生成Token（用admin的adminId，避免loginDTO.getId()为空）
        String token = JwtUtils.generateToken(admin.getAdminId(), loginDTO.getUsername());
        return R.ok()
                .data("token", token)
                .data("adminInfo", admin);
    }
}