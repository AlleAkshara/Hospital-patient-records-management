
package com.demo.controller;

import java.io.IOException;
import java.sql.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.demo.model.Patient;
import com.demo.service.PatientService;
import com.demo.service.PatientServiceImpl;

@WebServlet("/patients")
public class PatientServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private PatientService patientService;

    @Override
    public void init() {
        patientService = new PatientServiceImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if ("new".equals(action)) {
            request.getRequestDispatcher(
                "/WEB-INF/views/patient-form.jsp"
            ).forward(request, response);

        } else {
            request.setAttribute(
                "patients", patientService.getAllPatients()
            );

            request.getRequestDispatcher(
                "/WEB-INF/views/patient-list.jsp"
            ).forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        try {
            Patient patient = new Patient();

            patient.setFullname(request.getParameter("fullname"));
            patient.setDob(Date.valueOf(request.getParameter("dob")));
            patient.setGender(request.getParameter("gender"));
            patient.setBloodGroup(request.getParameter("bloodGroup"));
            patient.setPhone(request.getParameter("phone"));
            patient.setEmail(request.getParameter("email"));
            patient.setAddress(request.getParameter("address"));
            patient.setEmergencyContact(
                request.getParameter("emergencyContact")
            );

            boolean success = patientService.addPatient(patient);

            if (success) {
                response.sendRedirect(
                    request.getContextPath() + "/patients"
                );
            } else {
                request.setAttribute(
                    "errorMessage", "Unable to add patient."
                );

                request.getRequestDispatcher(
                    "/WEB-INF/views/patient-form.jsp"
                ).forward(request, response);
            }

        } catch (Exception e) {
            throw new ServletException("Error adding patient", e);
        }
    }
}
