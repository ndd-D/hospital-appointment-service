package com.ndd.hospitalclient.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ndd.hospitalclient.entity.MedicalRecord;

import java.util.List;

public interface MedicalRecordService extends IService<MedicalRecord> {
    List<MedicalRecord> getMedicalRecordByPatientId(Integer patientId);
    List<MedicalRecord> getMedicalRecordByDoctorId(Integer doctorId);
}