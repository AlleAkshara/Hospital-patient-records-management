
package com.demo.service;

import java.util.List;

import com.demo.dao.AppointmentDao;
import com.demo.dao.AppointmentDaoImpl;
import com.demo.model.Appointment;

public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentDao appointmentDao;

    public AppointmentServiceImpl() {
        this.appointmentDao = new AppointmentDaoImpl();
    }

    @Override
    public boolean addAppointment(Appointment appointment) {

        if (appointment == null) {
            throw new IllegalArgumentException(
                    "Appointment cannot be null");
        }

        if (appointment.getPatientId() <= 0
                || appointment.getDoctorId() <= 0) {
            throw new IllegalArgumentException(
                    "Valid patient and doctor IDs are required");
        }

        return appointmentDao.addAppointment(appointment);
    }

    @Override
    public Appointment getAppointmentById(int id) {
        return appointmentDao.getAppointmentById(id);
    }

    @Override
    public List<Appointment> getAllAppointments() {
        return appointmentDao.getAllAppointments();
    }

    @Override
    public boolean updateAppointment(Appointment appointment) {
        return appointmentDao.updateAppointment(appointment);
    }

    @Override
    public boolean deleteAppointment(int id) {
        return appointmentDao.deleteAppointment(id);
    }
}
