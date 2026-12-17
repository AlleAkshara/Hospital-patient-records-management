package com.demo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.demo.model.Doctor;
import com.demo.util.DBConnection;

public class DoctorDaoImpl implements DoctorDao {

    @Override
    public boolean addDoctor(Doctor doctor) {

        String sql = "INSERT INTO doctors "
                + "(fullname, specialization, experience, phone, email, availability) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, doctor.getFullname());
            ps.setString(2, doctor.getSpecialization());
            ps.setInt(3, doctor.getExperience());
            ps.setString(4, doctor.getPhone());
            ps.setString(5, doctor.getEmail());
            ps.setString(6, doctor.getAvailability());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public Doctor getDoctorById(int id) {

        String sql = "SELECT * FROM doctors WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapDoctor(rs);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public List<Doctor> getAllDoctors() {

        List<Doctor> doctors = new ArrayList<>();

        String sql = "SELECT * FROM doctors";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                doctors.add(mapDoctor(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return doctors;
    }

    @Override
    public boolean updateDoctor(Doctor doctor) {

        String sql = "UPDATE doctors SET fullname=?, specialization=?, "
                + "experience=?, phone=?, email=?, availability=? "
                + "WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, doctor.getFullname());
            ps.setString(2, doctor.getSpecialization());
            ps.setInt(3, doctor.getExperience());
            ps.setString(4, doctor.getPhone());
            ps.setString(5, doctor.getEmail());
            ps.setString(6, doctor.getAvailability());
            ps.setInt(7, doctor.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public boolean deleteDoctor(int id) {

        String sql = "DELETE FROM doctors WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    private Doctor mapDoctor(ResultSet rs) throws SQLException {

        Doctor doctor = new Doctor();

        doctor.setId(rs.getInt("id"));
        doctor.setFullname(rs.getString("fullname"));
        doctor.setSpecialization(rs.getString("specialization"));
        doctor.setExperience(rs.getInt("experience"));
        doctor.setPhone(rs.getString("phone"));
        doctor.setEmail(rs.getString("email"));
        doctor.setAvailability(rs.getString("availability"));

        return doctor;
    }
}