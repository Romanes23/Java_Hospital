package org.ee.jacarta.hospitalsistem.admin.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.ee.jacarta.hospitalsistem.DAO.SpecDAO;
import org.ee.jacarta.hospitalsistem.DB.DBconnect;

import java.io.IOException;


@WebServlet("/addSpec")
public class AddSpec extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String specName = req.getParameter("specName");
        SpecDAO specDAO = new SpecDAO(DBconnect.getCon());
        HttpSession session = req.getSession();
        boolean f = specDAO.addSpec(specName);
        if (f) {
            session.setAttribute("sucMSG", "Специалист добавлен");
            resp.sendRedirect("admin/index.jsp");
        } else {
            session.setAttribute("errMSG", "Специалист не добавлен");
            resp.sendRedirect("admin/index.jsp");
        }


    }
}
