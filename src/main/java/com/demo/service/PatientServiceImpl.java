package com.demo.service;

import java.util.List;

import com.demo.dao.PatientDao;
import com.demo.dao.PatientDaoImpl;
import com.demo.model.Patient;

public class PatientServiceImpl implements PatientService {

    private final PatientDao patientDao;

    public PatientServiceImpl() {
        this.patientDao = new PatientDaoImpl();
    }

    @Override
    public boolean addPatient(Patient patient) {

        if (patient == null ||
            patient.getFullname() == null ||
            patient.getFullname().trim().isEmpty()) {

            throw new IllegalArgumentException(
                "Patient name is required"
            );
        }

        return patientDao.addPatient(patient);
    }

    @Override
    public List<Patient> getAllPatients() {
        return patientDao.getAllPatients();
    }

    @Override
    public Patient getPatientById(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                "Invalid patient ID"
            );
        }

        return patientDao.getPatientById(id);
    }

    @Override
    public boolean updatePatient(Patient patient) {

        if (patient == null || patient.getId() <= 0) {
            throw new IllegalArgumentException(
                "Invalid patient details"
            );
        }

        return patientDao.updatePatient(patient);
    }

    @Override
    public boolean deletePatient(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                "Invalid patient ID"
            );
        }

        return patientDao.deletePatient(id);
    }
}
