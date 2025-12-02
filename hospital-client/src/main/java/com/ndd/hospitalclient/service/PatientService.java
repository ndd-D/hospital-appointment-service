package com.ndd.hospitalclient.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ndd.hospitalclient.entity.Patient;

import java.util.List;

public interface PatientService extends IService<Patient> {
    List<Patient> queryPatientsByIds(List<Integer> patientIds);
}