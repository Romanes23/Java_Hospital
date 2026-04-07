package org.ee.jacarta.hospitalsistem.user.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.ee.jacarta.hospitalsistem.DAO.UserDAO;
import org.ee.jacarta.hospitalsistem.DB.DBconnect;

import java.io.IOException;


@WebServlet("/userChangePassword")
public class ChangePassword extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
int uid = Integer.parseInt(req.getParameter("uid"));
String oldPassword = req.getParameter("oldPassword");
String newPassword =req.getParameter("newPassword");
        UserDAO userDAO = new UserDAO(DBconnect.getCon());
        HttpSession session = req.getSession();

        if(userDAO.checkOldPass(uid, oldPassword)){
            if(userDAO.chengePass(uid,newPassword)){
                session.setAttribute("sucMSG", "Пароль изменен успешно");
                resp.sendRedirect("change_password.jsp");
            } else { session.setAttribute("errMSG", "Пароль не изменен ");
                resp.sendRedirect("change_password.jsp");}
        }else { session.setAttribute("errMSG", "Не верный пароль ");
            resp.sendRedirect("change_password.jsp");}





    }
}
