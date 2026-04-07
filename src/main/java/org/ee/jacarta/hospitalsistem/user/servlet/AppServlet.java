package org.ee.jacarta.hospitalsistem.user.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.ee.jacarta.hospitalsistem.DAO.AppDao;
import org.ee.jacarta.hospitalsistem.DB.DBconnect;
import org.ee.jacarta.hospitalsistem.entity.AppEntity;

import java.io.IOException;
import java.sql.Connection;


@WebServlet("/addApp")
public class AppServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    int user_id = Integer.parseInt(req.getParameter("userid"));
    String full_name = req.getParameter("fullname");

        AppEntity appEntity = new AppEntity(user_id, full_name); // Создали объект сущности appDao
        AppDao appDao = new AppDao(DBconnect.getCon()); // Создали объект //        appDao.AddApp(appEntity);  вызвали метод и передали в него сущность


        HttpSession session = req.getSession();
        if (appDao.AddApp(appEntity)){session.setAttribute("sucMSG","Все ОК" );
       resp.sendRedirect("user_appointment.jsp"); }
        else { session.setAttribute("errMSG", "Некорректные данные");
            resp.sendRedirect("user_appointment.jsp");}



    }
}
