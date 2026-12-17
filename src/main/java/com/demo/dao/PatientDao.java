package com.demo.dao;

import java.util.List;
import com.demo.model.Patient;

public interface PatientDao {

    boolean addPatient(Patient patient);

    Patient getPatientById(int id);

    List<Patient> getAllPatients();

    boolean updatePatient(Patient patient);

    boolean deletePatient(int id);
}