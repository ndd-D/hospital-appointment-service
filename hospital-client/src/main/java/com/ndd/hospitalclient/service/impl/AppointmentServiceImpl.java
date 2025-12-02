package com.ndd.hospitalclient.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import com.ndd.hospitalclient.entity.Appointment;
import com.ndd.hospitalclient.entity.Doctor;
import com.ndd.hospitalclient.mapper.AppointmentMapper;
import com.ndd.hospitalclient.service.AppointmentService;
import com.ndd.hospitalclient.service.DoctorService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

/**
 * 预约服务实现类
 */
@Slf4j
@Service
public class AppointmentServiceImpl extends ServiceImpl<AppointmentMapper, Appointment> implements AppointmentService {

    @Autowired
    private AppointmentMapper appointmentMapper;
    @Autowired
    private DoctorService doctorService;

    @Override
    public List<Appointment> getCurrentDayAppointmentsByDoctorId(Integer doctorId) {
        // 使用 MyBatis-Plus 的条件构造器
        LambdaQueryWrapper<Appointment> wrapper = new LambdaQueryWrapper<>();
        // 获取当前日期的开始和结束时间
        LocalDateTime startOfToday = LocalDateTime.now().withHour(0).withMinute(0).withSecond(0).withNano(0);
        LocalDateTime endOfToday = LocalDateTime.now().withHour(23).withMinute(59).withSecond(59).withNano(999999999);

        // 将 LocalDateTime 转换为 Date
        Date startDate = Date.from(startOfToday.atZone(ZoneId.systemDefault()).toInstant());
        Date endDate = Date.from(endOfToday.atZone(ZoneId.systemDefault()).toInstant());

        // 构建查询条件
        wrapper.eq(Appointment::getDoctorId,  doctorId)
                .between(Appointment::getAppointmentTime, startDate, endDate)
                .eq(Appointment::getStatus, Appointment.Status.confirmed.getCode());
        log.info("当前医生id："+doctorId+"日期："+startDate+" "+endDate+"----"+appointmentMapper.selectList(wrapper));

        return appointmentMapper.selectList(wrapper);
    }

    @Override
    public boolean submitAppointment(Integer patientId, Integer doctorId, Integer departmentId, Date appointmentTime, Appointment.AppointmentPeriod period) {
        // 检查预约时间是否在允许范围内
        Date now = new Date();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(appointmentTime);
        int dayDiff = getDayDifference(now, appointmentTime);
        if (dayDiff < 0 || dayDiff > 1) {
            throw new IllegalArgumentException("只能预约当前日期和第二天");
        }

        // 获取医生信息
        Doctor doctor = doctorService.getById(doctorId);
        if (doctor == null) {
            throw new IllegalArgumentException("医生不存在");
        }

        // 检查病人当天是否已经预约过该医生
        LambdaQueryWrapper<Appointment> existWrapper = new LambdaQueryWrapper<>();
        existWrapper.eq(Appointment::getPatientId,  patientId)
                .eq(Appointment::getDoctorId, doctorId)
                .eq(Appointment::getAppointmentTime, appointmentTime)
                .eq(Appointment::getStatus, Appointment.Status.confirmed.getCode());
        long existingCount = this.count(existWrapper);
        if (existingCount > 0) {
            throw new RuntimeException("您已预约过该医生的门诊，请勿重复预约");
        }

        // 确定时间段和对应的预约上限
        Integer limit = (period == Appointment.AppointmentPeriod.morning)  ? doctor.getMorningAppointmentLimit()  : doctor.getAfternoonAppointmentLimit();

        // 查询已确认的预约数量
        LambdaQueryWrapper<Appointment> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Appointment::getDoctorId,  doctorId)
                .eq(Appointment::getAppointmentTime, appointmentTime)
                .eq(Appointment::getAppointmentPeriod, period.getCode())
                .eq(Appointment::getStatus, Appointment.Status.confirmed.getCode());
        long count = this.count(wrapper);
        log.info("count:"+count+",limit:"+limit);

        if (count >= limit) {
            throw new RuntimeException("该医生该时间段已约满");
        }
        // 计算排队号码
        int callNumber = (int) count + 1;
        log.info("排队："+callNumber);

        // 创建新的预约记录
        Appointment appointment = new Appointment();

        appointment.setPatientId(patientId);
        appointment.setDoctorId(doctorId);
        appointment.setDepartmentId(departmentId);
        appointment.setAppointmentTime(appointmentTime);
//        appointment.setAppointmentPeriod(period);
        appointment.setCallNumber(callNumber);
//        appointment.setStatus(Appointment.Status.confirmed);
        appointment.setAppointmentPeriod(period); // 转成数字（如morning.getCode()=0）
        appointment.setStatus(Appointment.Status.confirmed);

        return this.save(appointment);
    }

    private int getDayDifference(Date date1, Date date2) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date1);
        int day1 = cal.get(Calendar.DAY_OF_YEAR);
        cal.setTime(date2);
        int day2 = cal.get(Calendar.DAY_OF_YEAR);
        return Math.abs(day1  - day2);
    }

    @Override
    public boolean cancelAppointment(Integer appointmentId) {
        // 更新状态为cancelled
        Appointment appointment = this.getById(appointmentId);
        if (appointment == null) {
            throw new IllegalArgumentException("预约不存在");
        }
        appointment.setStatus(Appointment.Status.cancelled);
        this.updateById(appointment);

        // 重新调整排队号码
        adjustCallNumbers(appointment.getDoctorId(),  appointment.getAppointmentTime(),  appointment.getAppointmentPeriod());
        return true;
    }

    @Override
    public List<Appointment> getAppointmentByPatientId(Integer patientId) {
        LambdaQueryWrapper<Appointment> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Appointment::getPatientId,  patientId);
        return this.list(wrapper);
    }

    private void adjustCallNumbers(Integer doctorId, Date appointmentTime, Appointment.AppointmentPeriod period) {
        // 查询该医生该时间段的所有已确认的预约
        LambdaQueryWrapper<Appointment> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Appointment::getDoctorId,  doctorId)
                .eq(Appointment::getAppointmentTime, appointmentTime)
                .eq(Appointment::getAppointmentPeriod, period.getCode())
                .eq(Appointment::getStatus, Appointment.Status.confirmed.getCode())
                .orderByAsc(Appointment::getCallNumber);

        List<Appointment> appointments = this.list(wrapper);

        // 重新分配callNumber
        for (int i = 0; i < appointments.size();  i++) {
            appointments.get(i).setCallNumber(i  + 1);
        }

        // 批量更新
        this.updateBatchById(appointments);
    }
}