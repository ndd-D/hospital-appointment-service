package com.ndd.hospitalclient.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ndd.hospitalclient.entity.Administrator;
import com.ndd.hospitalclient.mapper.AdministratorMapper;
import com.ndd.hospitalclient.service.AdministratorService;
import org.springframework.stereotype.Service;

@Service
public class AdministratorServiceImpl extends ServiceImpl<AdministratorMapper, Administrator> implements AdministratorService {

}