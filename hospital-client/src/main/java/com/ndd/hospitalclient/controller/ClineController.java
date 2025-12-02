package com.ndd.hospitalclient.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ndd.hospitalclient.dto.LoginDTO;
import com.ndd.hospitalclient.entity.Patient;
import com.ndd.hospitalclient.service.DepartmentService;
import com.ndd.hospitalclient.service.DoctorService;
import com.ndd.hospitalclient.service.HospitalInfoService;
import com.ndd.hospitalclient.service.PatientService;
import com.ndd.hospitalclient.utils.JwtUtils;
import com.ndd.hospitalclient.utils.MD5Utils;
import com.ndd.hospitalclient.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(allowedHeaders = "*")
@RequestMapping("/cline")//http://localhost:8081
public class ClineController {

    @Autowired
    private PatientService patientService;

    @Autowired
    private DoctorService doctorService;

    @Autowired
    private DepartmentService departmentService;

    @Autowired
    private HospitalInfoService hospitalInfoService;

    // 用户登录接口
    @PostMapping("/login")
    public R loginUser(@RequestBody LoginDTO loginDTO) {
        // 1. 校验前端参数非空（手机号+密码是核心）
        if (loginDTO.getPhoneNumber() == null || loginDTO.getPhoneNumber().trim().isEmpty() ||
                loginDTO.getPassword() == null || loginDTO.getPassword().trim().isEmpty()) {
            return R.error().message("手机号或密码不能为空");
        }

        // 2. 根据手机号查询患者信息（注意数据库字段是phone_number，MP默认驼峰转换已适配）
        Patient patient = patientService.getOne(
                new QueryWrapper<Patient>()
                        .eq("phoneNumber", loginDTO.getPhoneNumber())
        );

        // 3. 密码校验（核心：明文加密后比对，和管理员/医生用同一套加密规则）
        if (patient == null) {
            // 统一提示，避免暴露「手机号是否存在」
            return R.error().message("手机号或密码错误");
        }
        // 调用统一的MD5加密工具类（加了盐值的版本）
        String encryptPwd = MD5Utils.encrypt(loginDTO.getPassword());
        if (!patient.getPassword().equals(encryptPwd)) {
            return R.error().message("手机号或密码错误");
        }

        // 4. 生成Token（用患者的patientId，避免空指针）
        String token = JwtUtils.generateToken(patient.getPatientId(), patient.getPhoneNumber());

        // 5. 隐藏敏感信息（密码）后返回
        patient.setPassword(null); // 清空密码，避免前端拿到密文
        return R.ok()
                .message("登录成功")
                .data("token", token)
                .data("patientInfo", patient);
    }

    // 用户注册接口
    @PostMapping("/register")
    public R registerUser(@RequestBody Patient patient) {
        patient.setPassword(MD5Utils.encrypt(patient.getPassword()));
        return patientService.save(patient) ? R.ok() : R.error();
    }

    // 获取所有医生信息
    @GetMapping("/doctors")
    public R doctorPage(
            @RequestParam(defaultValue = "1") Integer current,
            @RequestParam(defaultValue = "10") Integer size) {
        return R.ok().data(doctorService.page(new Page<>(current, size)));
    }

    // 获取所有门诊部门信息
    @GetMapping("/departments")
    public R departmentPage(
            @RequestParam(defaultValue = "1") Integer current,
            @RequestParam(defaultValue = "10") Integer size) {
        return R.ok().data(departmentService.page(new Page<>(current, size)));
    }

    // 获取医院信息（id为1）
    @GetMapping("/hospital-info")
    public R getHospitalInfo() {
        return R.ok().data(hospitalInfoService.getById(1));
    }
}