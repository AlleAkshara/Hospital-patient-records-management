package com.demo.service;

import java.util.List;

import com.demo.model.Patient;

public interface PatientService {

    boolean addPatient(Patient patient);

    List<Patient> getAllPatients();

    Patient getPatientById(int id);

    boolean updatePatient(Patient patient);

    boolean deletePatient(int id);
}
