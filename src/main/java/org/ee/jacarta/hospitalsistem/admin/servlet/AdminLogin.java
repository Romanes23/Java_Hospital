package org.ee.jacarta.hospitalsistem.admin.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.ee.jacarta.hospitalsistem.DAO.UserDAO;
import org.ee.jacarta.hospitalsistem.DB.DBconnect;
import org.ee.jacarta.hospitalsistem.entity.User;

import java.io.IOException;
@WebServlet("/adminLogin")
public class AdminLogin extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String email = req.getParameter("email"); //получаем данные из полей формы
        String password = req.getParameter("password");
        HttpSession session =req.getSession();

        if ("uchet-40@yandex.ru".equals(email)&& "Romanes231962".equals(password)  )
        { session.setAttribute("adminOBJ", new User()); //сессию добавляем атрибут и вторым параметром передаем new User() тк у нас есть конструктор без параметров  в классе User
            //Он вивит в сессии те не разлогинивается, пока находится в своей панели admin/index.jsp,
            resp.sendRedirect("admin/index.jsp");   // перенаправляем его в файл index.jsp в папке admin
        }else {session.setAttribute("errMSG", "Ошибка пароля или логина");
            resp.sendRedirect("admin_login.jsp");}

    }
}
