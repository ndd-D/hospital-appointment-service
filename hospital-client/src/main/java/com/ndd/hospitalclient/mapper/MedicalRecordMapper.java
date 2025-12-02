package com.ndd.hospitalclient.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ndd.hospitalclient.entity.MedicalRecord;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface MedicalRecordMapper extends BaseMapper<MedicalRecord> {
}