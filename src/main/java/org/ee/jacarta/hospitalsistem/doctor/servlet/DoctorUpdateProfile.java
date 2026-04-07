package org.ee.jacarta.hospitalsistem.doctor.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.ee.jacarta.hospitalsistem.DAO.DoctorDAO;
import org.ee.jacarta.hospitalsistem.DB.DBconnect;
import org.ee.jacarta.hospitalsistem.entity.Doctor;

import java.io.IOException;

@WebServlet("/doctorUpdateProfile")
public class DoctorUpdateProfile extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String fullName = req.getParameter("full_name");
        String dob = req.getParameter("dob");
        String spec = req.getParameter("spec");
        String email = req.getParameter("email");
        String phone = req.getParameter("mobno");
     int id = Integer.parseInt(req.getParameter("id"));

        Doctor doctor = new Doctor(id,fullName,dob,spec,email,phone,"");


        DoctorDAO dao = new DoctorDAO(DBconnect.getCon());
        HttpSession session = req.getSession();

        if(dao.editDoctorProfile(doctor)){
            Doctor updatedDoctor = dao.getDoctorById(id);
            session.setAttribute("sucMSG", "Врач обновлен успешно");
            session.setAttribute("doctorOBJ", updatedDoctor);
            resp.sendRedirect("doctor/edit_profile.jsp");
        } else {
            session.setAttribute("errMSG", "Ошибка сервера");
            resp.sendRedirect("doctor/edit_profile.jsp");
        }


    }
}
