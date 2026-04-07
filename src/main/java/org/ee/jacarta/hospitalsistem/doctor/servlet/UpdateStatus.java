package org.ee.jacarta.hospitalsistem.doctor.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.ee.jacarta.hospitalsistem.DAO.AppointmentDAO;
import org.ee.jacarta.hospitalsistem.DB.DBconnect;

import java.io.IOException;

@WebServlet("/updateStatus")
public class UpdateStatus extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        int did = Integer.parseInt(req.getParameter("did"));
        String com = req.getParameter("com");
        AppointmentDAO dao = new AppointmentDAO(DBconnect.getCon());
        HttpSession session = req.getSession();
        if(dao.UpdateCommentStatus(id,did,com)) {session.setAttribute("sucOBJ", "Коммент обновлен"); resp.sendRedirect("doctor/patient.jsp");
    } else { session.setAttribute("errMSG", "Ошибка сервера"); resp.sendRedirect("doctor/patient.jsp");}



    }
}
