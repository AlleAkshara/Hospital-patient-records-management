
package com.demo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.demo.model.MedicalRecord;
import com.demo.util.DBConnection;

public class MedicalRecordDaoImpl implements MedicalRecordDao {

    @Override
    public boolean addMedicalRecord(MedicalRecord record) {

        String sql = "INSERT INTO medical_records "
                + "(patient_id, doctor_id, diagnosis, treatment, "
                + "medicines, record_date) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, record.getPatientId());
            ps.setInt(2, record.getDoctorId());
            ps.setString(3, record.getDiagnosis());
            ps.setString(4, record.getTreatment());
            ps.setString(5, record.getMedicines());
            ps.setDate(6, record.getRecordDate());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public MedicalRecord getMedicalRecordById(int id) {

        String sql = "SELECT * FROM medical_records WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapMedicalRecord(rs);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public List<MedicalRecord> getAllMedicalRecords() {

        List<MedicalRecord> records = new ArrayList<>();

        String sql = "SELECT * FROM medical_records";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                records.add(mapMedicalRecord(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return records;
    }

    @Override
    public List<MedicalRecord> getMedicalRecordsByPatientId(int patientId) {

        List<MedicalRecord> records = new ArrayList<>();

        String sql = "SELECT * FROM medical_records WHERE patient_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, patientId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    records.add(mapMedicalRecord(rs));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return records;
    }

    @Override
    public boolean updateMedicalRecord(MedicalRecord record) {

        String sql = "UPDATE medical_records SET patient_id=?, "
                + "doctor_id=?, diagnosis=?, treatment=?, "
                + "medicines=?, record_date=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, record.getPatientId());
            ps.setInt(2, record.getDoctorId());
            ps.setString(3, record.getDiagnosis());
            ps.setString(4, record.getTreatment());
            ps.setString(5, record.getMedicines());
            ps.setDate(6, record.getRecordDate());
            ps.setInt(7, record.getId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean deleteMedicalRecord(int id) {

        String sql = "DELETE FROM medical_records WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private MedicalRecord mapMedicalRecord(ResultSet rs)
            throws Exception {

        MedicalRecord record = new MedicalRecord();

        record.setId(rs.getInt("id"));
        record.setPatientId(rs.getInt("patient_id"));
        record.setDoctorId(rs.getInt("doctor_id"));
        record.setDiagnosis(rs.getString("diagnosis"));
        record.setTreatment(rs.getString("treatment"));
        record.setMedicines(rs.getString("medicines"));
        record.setRecordDate(rs.getDate("record_date"));

        return record;
    }
}
