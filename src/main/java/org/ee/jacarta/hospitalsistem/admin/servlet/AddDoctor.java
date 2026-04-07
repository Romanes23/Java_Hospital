package org.ee.jacarta.hospitalsistem.admin.servlet;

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

@WebServlet("/addDoctor")
public class AddDoctor extends HttpServlet {



    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String fullName = req.getParameter("fullname");
        String dob = req.getParameter("dob");
        String qualification = req.getParameter("qualification");
        String spec = req.getParameter("spec");
        String email = req.getParameter("email");
        String phone = req.getParameter("mobno");
        String password = req.getParameter("password");

        DoctorDAO dao = new DoctorDAO(DBconnect.getCon());
          Doctor doctor = new Doctor(fullName, dob, qualification, spec, email, phone, password);
        HttpSession session = req.getSession();

        if(dao.registerDoctor(doctor)){
            session.setAttribute("sucMSG", "Врач добавлен");
            resp.sendRedirect("admin/doctor.jsp");
        } else {
            session.setAttribute("errorMSG", "Врач не добавлен");
            resp.sendRedirect("admin/doctor.jsp");
        }

    }


}
