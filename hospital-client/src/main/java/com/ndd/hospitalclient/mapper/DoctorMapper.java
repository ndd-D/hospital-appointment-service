package com.ndd.hospitalclient.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ndd.hospitalclient.entity.Doctor;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface DoctorMapper extends BaseMapper<Doctor> {
}