package org.ee.jacarta.hospitalsistem.DAO;

import org.ee.jacarta.hospitalsistem.entity.Doctor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DoctorDAO {
    private Connection conn;

    public DoctorDAO(Connection conn) {
        this.conn = conn;
    }

    public boolean registerDoctor(Doctor doctor) {
        boolean flag = false;

        try {
            String sql = "insert into doctor(full_name, dob, qualification, specialist, email, mobno, password) values(?,?,?,?,?,?,?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, doctor.getFullName());
            ps.setString(2, doctor.getDob());
            ps.setString(3, doctor.getQualification());
            ps.setString(4, doctor.getSpecialist());
            ps.setString(5, doctor.getEmail());
            ps.setString(6, doctor.getMobNo());
            ps.setString(7, doctor.getPassword());

            int row = ps.executeUpdate();
            if (row == 1) {
                flag = true;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return flag;
    }

    public List<Doctor> getAllDoctors() {
        List<Doctor> doctors = new ArrayList<Doctor>();
        Doctor doctor = null;

        try {
            String sql = "select * from doctor order by id desc";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                doctor = new Doctor();
                doctor.setId(rs.getInt(1));
                doctor.setFullName(rs.getString(2));
                doctor.setDob(rs.getString(3));
                doctor.setQualification(rs.getString(4));
                doctor.setSpecialist(rs.getString(5));
                doctor.setEmail(rs.getString(6));
                doctor.setMobNo(rs.getString(7));
                doctor.setPassword(rs.getString(8));
                doctors.add(doctor);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return doctors;
    }

    public Doctor getDoctorById(int id) {
        Doctor doctor = null;

        try {
            String sql = "select * from doctor where id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                doctor = new Doctor();
                doctor.setId(rs.getInt(1));
                doctor.setFullName(rs.getString(2));
                doctor.setDob(rs.getString(3));
                doctor.setQualification(rs.getString(4));
                doctor.setSpecialist(rs.getString(5));
                doctor.setEmail(rs.getString(6));
                doctor.setMobNo(rs.getString(7));
                doctor.setPassword(rs.getString(8));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return doctor;
    }

    public boolean updateDoctor(Doctor doctor) {
        boolean flag = false;

        try {
            String sql = "update doctor set full_name=?, dob=?, qualification=?, specialist=?, email=?, mobno=?, password=? where id=?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, doctor.getFullName());
            ps.setString(2, doctor.getDob());
            ps.setString(3, doctor.getQualification());
            ps.setString(4, doctor.getSpecialist());
            ps.setString(5, doctor.getEmail());
            ps.setString(6, doctor.getMobNo());
            ps.setString(7, doctor.getPassword());
            ps.setInt(8, doctor.getId());
            int row = ps.executeUpdate();
            if (row == 1) {
                flag = true;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return flag;
    }

    public boolean deleteDoctor(int id) {
        boolean flag = false;

        try {
            String sql = "delete from doctor where id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            int row = ps.executeUpdate();
            if (row == 1) {
                flag = true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return flag;
    }

    public Doctor login(String email, String password) {
        Doctor doctor = null;
        try {
            String sql = "select * from doctor where email = ? and password =?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, email);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                doctor = new Doctor();
                doctor.setId(rs.getInt(1));
                doctor.setFullName(rs.getString(2));
                doctor.setDob(rs.getString(3));
                doctor.setQualification(rs.getString(4));
                doctor.setSpecialist(rs.getString(5));

                doctor.setEmail(rs.getString(6));
                doctor.setMobNo(rs.getString(7));
                doctor.setPassword(rs.getString(8));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return doctor;
    }

    public int countDoctors() {
        int count = 0;
        try {
            String sql = "select * from doctor";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                count++;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return count;
    }

    public int countUsers() {
        int count = 0;
        try {
            String sql = "select * from user_dtls";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                count++;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return count;
    }

    public int countAppoint() {
        int count = 0;
        try {
            String sql = "select * from appointment";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                count++;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return count;
    }
    public int countSpecialists() {
        int count = 0;
        try {
            String sql = "select * from spec";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                count++;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return count;
    }
    public int countAppointByDocId(int did) {
        int count = 0;

        try {
            String sql = "select * from appointment where doctor_id  =?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, did);
            ResultSet rs =ps.executeQuery();
            while (rs.next()) {
                count++;
            }
        } catch (Exception e) {e.printStackTrace(); }
        return count;
    }

    public boolean checkOldPass(int doctorId, String oldPassword){
        boolean flag = false;
        try {
            String sql  ="SELECT * FROM doctor where id = ? and password = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, doctorId);
            ps.setString(2, oldPassword);
            ResultSet rs =ps.executeQuery();
            while (rs.next()){
                flag =true;
            }
        } catch (SQLException e) {e.printStackTrace(); }

        return flag;
    }
    public boolean chengePass(int doctorId, String newPassword){
        boolean flag = false;
        try {
            String sql  ="update doctor set password = ? where id = ? ";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, newPassword);
            ps.setInt(2, doctorId);

            int row =ps.executeUpdate();
            if (row==1){ flag =true;}
        } catch (SQLException e) {e.printStackTrace(); }
        return flag;
    }
    public boolean editDoctorProfile(Doctor doctor) {
        boolean flag = false;

        try{
            String sql = "update doctor set full_name=?, dob=?, specialist=?, email=?, mobno=? where id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, doctor.getFullName());
            ps.setString(2, doctor.getDob());
            ps.setString(3, doctor.getSpecialist());
            ps.setString(4, doctor.getEmail());
            ps.setString(5, doctor.getMobNo());
            ps.setInt(6, doctor.getId());

            int row = ps.executeUpdate();
            if(row == 1) {
                flag = true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return flag;
    }


}