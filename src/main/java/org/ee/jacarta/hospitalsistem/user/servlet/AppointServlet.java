package org.ee.jacarta.hospitalsistem.user.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.ee.jacarta.hospitalsistem.DAO.AppointmentDAO;
import org.ee.jacarta.hospitalsistem.DB.DBconnect;
import org.ee.jacarta.hospitalsistem.entity.AppEntity;
import org.ee.jacarta.hospitalsistem.entity.AppointmentEntity;

import java.io.IOException;
import java.sql.Connection;

@WebServlet("/addAppointment")
public class AppointServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int userid = Integer.parseInt(req.getParameter("userid"));
        String fullname = req.getParameter("fullname");
        String gender = req.getParameter("gender");
        String age = req.getParameter("age");
        String appoint_date = req.getParameter("appoint_date");
        String email = req.getParameter("email");
        String number = req.getParameter("number");
        String diseases = req.getParameter("diseases");
        int doct = Integer.parseInt(req.getParameter("doct"));
        String adress = req.getParameter("adress");

        AppointmentEntity appointmentEntity = new AppointmentEntity(userid, fullname, gender, age, appoint_date, email, number, diseases, doct, adress, "В ожидании" );
        HttpSession session = req.getSession();

        AppointmentDAO appointmentDAO = new AppointmentDAO(DBconnect.getCon());
        if (appointmentDAO.IsertIntoBase( appointmentEntity)){session.setAttribute("sucMSG","Все ОК" );
            resp.sendRedirect("user_appointment.jsp"); }
        else { session.setAttribute("errMSG", "Некорректные данные");
            resp.sendRedirect("user_appointment.jsp");}




    }
}
