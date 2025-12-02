package com.ndd.hospitalclient.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import com.ndd.hospitalclient.entity.Department;
import com.ndd.hospitalclient.mapper.DepartmentMapper;
import com.ndd.hospitalclient.service.DepartmentService;
import org.springframework.stereotype.Service;

@Service
public class DepartmentServiceImpl extends ServiceImpl<DepartmentMapper, Department> implements DepartmentService {
}