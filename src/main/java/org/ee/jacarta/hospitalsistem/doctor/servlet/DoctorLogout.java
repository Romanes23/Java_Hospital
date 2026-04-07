package org.ee.jacarta.hospitalsistem.doctor.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/doctorLogout")

public class DoctorLogout extends HttpServlet{

    @Override


    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session =req.getSession();
        session.removeAttribute("doctorOBJ");
        session.setAttribute("sucMSG", "Врач вышел из учетной записи");
        resp.sendRedirect("doctor_login.jsp");
    }
}


