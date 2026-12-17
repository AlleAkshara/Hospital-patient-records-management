
package com.demo.controller;

import java.io.IOException;
import java.sql.Date;
import java.sql.Time;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.demo.model.Appointment;
import com.demo.service.AppointmentService;
import com.demo.service.AppointmentServiceImpl;

@WebServlet("/appointments")
public class AppointmentServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private AppointmentService appointmentService;

    @Override
    public void init() throws ServletException {
        appointmentService = new AppointmentServiceImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        try {
            List<Appointment> appointments =
                    appointmentService.getAllAppointments();

            request.setAttribute("appointments", appointments);

            request.getRequestDispatcher(
                    "/WEB-INF/views/appointment-list.jsp")
                    .forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();

            request.setAttribute("errorMessage",
                    "Unable to load appointments.");

            request.getRequestDispatcher(
                    "/WEB-INF/views/appointment-list.jsp")
                    .forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        try {
            Appointment appointment = new Appointment();

            appointment.setPatientId(
                    Integer.parseInt(
                            request.getParameter("patientId")));

            appointment.setDoctorId(
                    Integer.parseInt(
                            request.getParameter("doctorId")));

            appointment.setAppointmentDate(
                    Date.valueOf(
                            request.getParameter("appointmentDate")));

            appointment.setAppointmentTime(
                    Time.valueOf(
                            request.getParameter("appointmentTime")));

            appointment.setStatus("Scheduled");

            appointment.setReason(
                    request.getParameter("reason"));

            boolean result =
                    appointmentService.addAppointment(appointment);

            if (result) {
                response.sendRedirect(
                        request.getContextPath() + "/appointments");
            } else {
                request.setAttribute("errorMessage",
                        "Failed to book appointment. Please try again.");

                request.getRequestDispatcher(
                        "/WEB-INF/views/appointment-list.jsp")
                        .forward(request, response);
            }

        } catch (IllegalArgumentException e) {

            request.setAttribute("errorMessage",
                    "Please enter valid appointment details.");

            request.getRequestDispatcher(
                    "/WEB-INF/views/appointment-list.jsp")
                    .forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();

            request.setAttribute("errorMessage",
                    "Something went wrong while booking the appointment.");

            request.getRequestDispatcher(
                    "/WEB-INF/views/appointment-list.jsp")
                    .forward(request, response);
        }
    }
}
