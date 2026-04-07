package org.ee.jacarta.hospitalsistem.doctor.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.ee.jacarta.hospitalsistem.DAO.DoctorDAO;
import org.ee.jacarta.hospitalsistem.DAO.UserDAO;
import org.ee.jacarta.hospitalsistem.DB.DBconnect;

import java.io.IOException;

@WebServlet("/doctorChangePassword")
public class DoctorPasswordChange extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        int uid = Integer.parseInt(req.getParameter("uid"));
        String oldPassword = req.getParameter("oldPassword");
        String newPassword =req.getParameter("newPassword");
        DoctorDAO doctorDAO = new DoctorDAO(DBconnect.getCon());
         HttpSession session = req.getSession();

        if(doctorDAO.checkOldPass(uid, oldPassword)){
            if(doctorDAO.chengePass(uid,newPassword)){
                session.setAttribute("sucMSG", "Пароль изменен успешно");
                resp.sendRedirect("doctor/edit_profile.jsp");
            } else { session.setAttribute("errMSG", "Ошибка сервера ");
                resp.sendRedirect("doctor/edit_profile.jsp");}
        }else { session.setAttribute("errMSG", "Не верный пароль ");
            resp.sendRedirect("doctor/edit_profile.jsp");}









    }
}
