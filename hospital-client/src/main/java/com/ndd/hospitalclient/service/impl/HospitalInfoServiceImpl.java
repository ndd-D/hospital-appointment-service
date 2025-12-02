package com.ndd.hospitalclient.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import com.ndd.hospitalclient.entity.HospitalInfo;
import com.ndd.hospitalclient.mapper.HospitalInfoMapper;
import com.ndd.hospitalclient.service.HospitalInfoService;
import org.springframework.stereotype.Service;

@Service
public class HospitalInfoServiceImpl extends ServiceImpl<HospitalInfoMapper, HospitalInfo> implements HospitalInfoService {
}