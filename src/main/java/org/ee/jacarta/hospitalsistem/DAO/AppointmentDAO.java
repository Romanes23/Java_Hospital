package org.ee.jacarta.hospitalsistem.DAO;

import org.ee.jacarta.hospitalsistem.entity.AppointmentEntity;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AppointmentDAO {
    private Connection connection;

    public AppointmentDAO(Connection connection) {  this.connection = connection; }

    public  boolean IsertIntoBase(AppointmentEntity appointmentEntity){
        boolean flag = false;
        try {
            String sql = "insert into appointment (user_id, full_name, gender, age, appoint_date, email, phno, diseases, doctor_id, adress, status)   values (?,?,?,?,?,?,?,?,?,?,?)";
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, appointmentEntity.getUserId());
            ps.setString(2, appointmentEntity.getFullName());
            ps.setString(3, appointmentEntity.getGender());
            ps.setString(4, appointmentEntity.getAge());
            ps.setString(5, appointmentEntity.getAppointDate());
            ps.setString(6, appointmentEntity.getEmail());
            ps.setString(7, appointmentEntity.getPhNo());
            ps.setString(8, appointmentEntity.getDiseases());
            ps.setInt(9, appointmentEntity.getDoctorId());
            ps.setString(10, appointmentEntity.getAdress());
            ps.setString(11, appointmentEntity.getStatus());

            int row = ps.executeUpdate();
            if (row == 1) { flag = true; }
        }
        catch (SQLException e) { e.printStackTrace();}
        return flag;
    }


            public List<AppointmentEntity> getAllAppointByLoginUser(int userId) {
                List<AppointmentEntity> appointItems = new ArrayList<AppointmentEntity>();
                AppointmentEntity appEntity = null;
                try {
                    String sql = "select * from appointment where user_id =?";
                    PreparedStatement ps = connection.prepareStatement(sql);
                    ps.setInt(1, userId);
                    ResultSet rs = ps.executeQuery();
                    while (rs.next()) {
                        appEntity = new AppointmentEntity();
                        appEntity.setId(rs.getInt(1));
                        appEntity.setUserId(rs.getInt(2));
                        appEntity.setFullName(rs.getString(3));
                        appEntity.setGender(rs.getString(4));
                        appEntity.setAge(rs.getString(5));
                        appEntity.setAppointDate(rs.getString(6));
                        appEntity.setEmail(rs.getString(7));
                        appEntity.setPhNo(rs.getString(8));
                        appEntity.setDiseases(rs.getString(9));
                        appEntity.setDoctorId(rs.getInt(10));
                        appEntity.setStatus(rs.getString(12));
                        appointItems.add(appEntity);
                    }
                } catch (Exception e) {e.printStackTrace(); }
                return appointItems;
            }

    public List<AppointmentEntity> getAllAppointByDoctorLogin(int doctorId) {
        List<AppointmentEntity> appointItems = new ArrayList<AppointmentEntity>();
        AppointmentEntity appEntity = null;
        try {
            String sql = "select * from appointment where doctor_id =?";
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1,doctorId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                appEntity = new AppointmentEntity();
                appEntity.setId(rs.getInt(1));
                appEntity.setUserId(rs.getInt(2));
                appEntity.setFullName(rs.getString(3));
                appEntity.setGender(rs.getString(4));
                appEntity.setAge(rs.getString(5));
                appEntity.setAppointDate(rs.getString(6));
                appEntity.setEmail(rs.getString(7));
                appEntity.setPhNo(rs.getString(8));
                appEntity.setDiseases(rs.getString(9));
                appEntity.setDoctorId(rs.getInt(10));
                appEntity.setStatus(rs.getString(12));
                appointItems.add(appEntity);
            }
        } catch (Exception e) {e.printStackTrace(); }
        return appointItems;
    }

    public AppointmentEntity getAllAppointById(int id) {
        List<AppointmentEntity> appointItems = new ArrayList<AppointmentEntity>();
        AppointmentEntity appEntity = null;
        try {
            String sql = "select * from appointment where id =?";
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                appEntity = new AppointmentEntity();
                appEntity.setId(rs.getInt(1));
                appEntity.setUserId(rs.getInt(2));
                appEntity.setFullName(rs.getString(3));
                appEntity.setGender(rs.getString(4));
                appEntity.setAge(rs.getString(5));
                appEntity.setAppointDate(rs.getString(6));
                appEntity.setEmail(rs.getString(7));
                appEntity.setPhNo(rs.getString(8));
                appEntity.setDiseases(rs.getString(9));
                appEntity.setDoctorId(rs.getInt(10));
                appEntity.setStatus(rs.getString(12));

            }
        } catch (Exception e) {e.printStackTrace(); }
        return  appEntity;
    }



    public  boolean UpdateCommentStatus(int id, int doctorId, String comment){
        boolean flag = false;
        try {
            String sql = "update appointment set status = ? where id = ? and doctor_id = ?";
            PreparedStatement ps = connection.prepareStatement(sql);

            ps.setString(1, comment);
            ps.setInt(2, id);
            ps.setInt(3, doctorId);

            int row = ps.executeUpdate();
            if (row == 1) { flag = true; }
        }
        catch (SQLException e) { e.printStackTrace();}
        return flag;
    }


    public List<AppointmentEntity> getAllAppoint() {
        List<AppointmentEntity> appointItems = new ArrayList<AppointmentEntity>();
        AppointmentEntity appEntity = null;
        try {
            String sql = "select * from appointment order by id desc ";
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                appEntity = new AppointmentEntity();
                appEntity.setId(rs.getInt(1));
                appEntity.setUserId(rs.getInt(2));
                appEntity.setFullName(rs.getString(3));
                appEntity.setGender(rs.getString(4));
                appEntity.setAge(rs.getString(5));
                appEntity.setAppointDate(rs.getString(6));
                appEntity.setEmail(rs.getString(7));
                appEntity.setPhNo(rs.getString(8));
                appEntity.setDiseases(rs.getString(9));
                appEntity.setDoctorId(rs.getInt(10));
                appEntity.setStatus(rs.getString(12));
                appointItems.add(appEntity);
            }
        } catch (Exception e) {e.printStackTrace(); }
        return appointItems;
    }




}
