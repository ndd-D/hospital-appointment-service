package com.ndd.hospitalclient.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import com.ndd.hospitalclient.entity.MedicalRecord;
import com.ndd.hospitalclient.mapper.MedicalRecordMapper;
import com.ndd.hospitalclient.service.MedicalRecordService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedicalRecordServiceImpl extends ServiceImpl<MedicalRecordMapper, MedicalRecord> implements MedicalRecordService {
    @Override
    public List<MedicalRecord> getMedicalRecordByPatientId(Integer patientId) {
        QueryWrapper<MedicalRecord> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("patientId",  patientId);
        return this.baseMapper.selectList(queryWrapper);
    }

    @Override
    public List<MedicalRecord> getMedicalRecordByDoctorId(Integer doctorId) {
        QueryWrapper<MedicalRecord> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("doctorId",  doctorId);
        return this.baseMapper.selectList(queryWrapper);
    }
}