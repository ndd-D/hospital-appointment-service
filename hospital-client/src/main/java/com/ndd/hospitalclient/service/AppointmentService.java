package com.ndd.hospitalclient.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ndd.hospitalclient.entity.Appointment;

import java.util.Date;
import java.util.List;

public interface AppointmentService extends IService<Appointment> {
    List<Appointment> getCurrentDayAppointmentsByDoctorId(Integer doctorId);

    boolean submitAppointment(Integer patientId, Integer doctorId, Integer departmentId, Date appointmentTime, Appointment.AppointmentPeriod period);

    boolean cancelAppointment(Integer appointmentId);

    List<Appointment> getAppointmentByPatientId(Integer patientId);
}