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


@WebServlet("/userLogin")
public class UserLogin extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException,  IOException {
        String email = req.getParameter("email");
        String password =req.getParameter("password");
        HttpSession session =req.getSession();
        UserDAO userDAO = new UserDAO(DBconnect.getCon());
        User user = userDAO.login(email,password);
        if (user !=null){ session.setAttribute("userOBJ", user); resp.sendRedirect("index.jsp");
        } else { session.setAttribute("errMSG", "Некорректные данные"); resp.sendRedirect("user_login.jsp");}

    }
}
