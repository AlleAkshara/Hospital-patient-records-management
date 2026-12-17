
package com.demo.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.demo.model.Doctor;
import com.demo.service.DoctorService;
import com.demo.service.DoctorServiceImpl;

@WebServlet("/doctors")
public class DoctorServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private DoctorService doctorService;

    @Override
    public void init() {
        doctorService = new DoctorServiceImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("doctors", doctorService.getAllDoctors());

        request.getRequestDispatcher("/WEB-INF/views/doctor-list.jsp")
               .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        try {
            Doctor doctor = new Doctor();

            doctor.setFullname(request.getParameter("fullname"));
            doctor.setSpecialization(
                    request.getParameter("specialization"));
            doctor.setExperience(
                    Integer.parseInt(request.getParameter("experience")));
            doctor.setPhone(request.getParameter("phone"));
            doctor.setEmail(request.getParameter("email"));
            doctor.setAvailability(request.getParameter("availability"));

            doctorService.addDoctor(doctor);

            response.sendRedirect(
                    request.getContextPath() + "/doctors");

        } catch (NumberFormatException e) {
            request.setAttribute("errorMessage",
                    "Experience must be a valid number.");

            request.getRequestDispatcher(
                    "/WEB-INF/views/doctor-list.jsp")
                    .forward(request, response);
        }
    }
}
