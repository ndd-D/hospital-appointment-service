package com.ndd.hospitalclient.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import com.ndd.hospitalclient.entity.Patient;
import com.ndd.hospitalclient.mapper.PatientMapper;
import com.ndd.hospitalclient.service.PatientService;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class PatientServiceImpl extends ServiceImpl<PatientMapper, Patient> implements PatientService {
    @Override
    public List<Patient> queryPatientsByIds(List<Integer> patientIds) {
        if (patientIds == null || patientIds.isEmpty())  {
            return Collections.emptyList();
        }

        LambdaQueryWrapper<Patient> wrapper = new LambdaQueryWrapper<>();
        wrapper.in(Patient::getPatientId,  patientIds);

        return baseMapper.selectList(wrapper);
    }
}