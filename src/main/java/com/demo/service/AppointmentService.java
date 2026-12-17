
package com.demo.service;

import java.util.List;
import com.demo.model.Appointment;

public interface AppointmentService {

    boolean addAppointment(Appointment appointment);

    Appointment getAppointmentById(int id);

    List<Appointment> getAllAppointments();

    boolean updateAppointment(Appointment appointment);

    boolean deleteAppointment(int id);
}
