package org.ee.jacarta.hospitalsistem.user.servlet;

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

@WebServlet("/userRegister")    //взяли из signup.jsp, те на него будем переходить
public class UserRegister extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String fullname = req.getParameter("fullname");  //получаем данные из полей формы
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        User user = new User(fullname,email,password);
        UserDAO userDAO = new UserDAO(DBconnect.getCon());
        HttpSession session =req.getSession();
        boolean f = userDAO.register(user);

        if (f) { session.setAttribute("sucMSG", "Пользователь зарегистрировался успешно");
        resp.sendRedirect("signup.jsp");
        }else {session.setAttribute("errMSG", "Ошибка регистрации");
            resp.sendRedirect("signup.jsp");}


    }
}
