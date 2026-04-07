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

@WebServlet("/docLogin")
public class DoctorLogin extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String email = req.getParameter("email");
        String password = req.getParameter("password");
        HttpSession session =req.getSession();
        DoctorDAO userDAO = new DoctorDAO(DBconnect.getCon());
        Doctor doctor = userDAO.login(email,password);
if (doctor!=null){
    session.setAttribute("doctorOBJ", doctor); resp.sendRedirect("doctor/index.jsp");
    } else { session.setAttribute("errMSG", "Некорректные email или password"); resp.sendRedirect("doctor_login.jsp");}


    }
}
