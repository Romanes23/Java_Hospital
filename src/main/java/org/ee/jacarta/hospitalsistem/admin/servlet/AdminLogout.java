package org.ee.jacarta.hospitalsistem.admin.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/adminLogout")  // это из навбара админа
public class AdminLogout extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // нам нужно, чтобы из сессии пропал "adminOBJ" который мы создали при логине
        HttpSession session =req.getSession();
        session.removeAttribute("adminOBJ");
        session.setAttribute("sucMSG","Админ вышел из учетной записи");
        resp.sendRedirect("admin_login.jsp");
    }
}
