package com.ndd.hospitalclient.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import com.ndd.hospitalclient.entity.Doctor;
import com.ndd.hospitalclient.mapper.DoctorMapper;
import com.ndd.hospitalclient.service.DoctorService;
import org.springframework.stereotype.Service;

@Service
public class DoctorServiceImpl extends ServiceImpl<DoctorMapper, Doctor> implements DoctorService {
}