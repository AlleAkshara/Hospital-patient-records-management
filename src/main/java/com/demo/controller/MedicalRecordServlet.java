
package com.demo.controller;
import java.io.IOException;
import java.sql.Date;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.demo.model.MedicalRecord;
import com.demo.service.MedicalRecordService;
import com.demo.service.MedicalRecordServiceImpl;

@WebServlet("/medical-records")
public class MedicalRecordServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private MedicalRecordService medicalRecordService;

    @Override
    public void init() throws ServletException {
        medicalRecordService = new MedicalRecordServiceImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        try {
            List<MedicalRecord> records =
                    medicalRecordService.getAllMedicalRecords();

            request.setAttribute("medicalRecords", records);

            request.getRequestDispatcher(
                    "/WEB-INF/views/medical-records.jsp")
                    .forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();

            request.setAttribute("errorMessage",
                    "Unable to load medical records.");

            request.getRequestDispatcher(
                    "/WEB-INF/views/medical-records.jsp")
                    .forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        try {
            MedicalRecord record = new MedicalRecord();

            record.setPatientId(
                    Integer.parseInt(
                            request.getParameter("patientId")));

            record.setDiagnosis(
                    request.getParameter("diagnosis"));

            record.setTreatment(
                    request.getParameter("treatment"));

            record.setMedicines(
                    request.getParameter("medicines"));

            record.setRecordDate(
                    Date.valueOf(
                            request.getParameter("recordDate")));

            boolean result =
                    medicalRecordService.addMedicalRecord(record);

            if (result) {
                response.sendRedirect(
                        request.getContextPath() + "/medical-records");
            } else {
                request.setAttribute("errorMessage",
                        "Failed to save medical record.");

                doGet(request, response);
            }

        } catch (IllegalArgumentException e) {

            request.setAttribute("errorMessage",
                    "Please enter valid medical record details.");

            doGet(request, response);

        } catch (Exception e) {
            e.printStackTrace();

            request.setAttribute("errorMessage",
                    "Something went wrong while saving the record.");

            doGet(request, response);
        }
    }
}
