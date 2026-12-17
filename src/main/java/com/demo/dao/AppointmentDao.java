
package com.demo.dao;

import java.util.List;
import com.demo.model.Appointment;

public interface AppointmentDao {

    boolean addAppointment(Appointment appointment);

    Appointment getAppointmentById(int id);

    List<Appointment> getAllAppointments();

    boolean updateAppointment(Appointment appointment);

    boolean deleteAppointment(int id);
}
