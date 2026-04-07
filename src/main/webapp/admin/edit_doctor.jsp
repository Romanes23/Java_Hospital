<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page import="org.ee.jacarta.hospitalsistem.entity.Doctor" %>
%@ page import="org.ee.jakarta.hospitalsystem.dao.DoctorDao" %>

<%@ page import="java.util.List" %>
<%@ page import="org.ee.jacarta.hospitalsistem.DAO.DoctorDAO" %>
<%@ page import="org.ee.jacarta.hospitalsistem.DB.DBconnect" %>
<%@ page import="org.ee.jacarta.hospitalsistem.entity.Spec" %>
<%@ page import="org.ee.jacarta.hospitalsistem.DAO.SpecDAO" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>


<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
    <jsp:include page="../component/allcss.jsp"/>
</head>
<body>
<jsp:include page="navbar.jsp"/>

<section class="doctor">
    <div class="wrap">

        <div class="offcanvas offcanvas-start show" data-bs-backdrop="static" tabindex="-1" id="staticBackdrop"
             aria-labelledby="staticBackdropLabel">
            <div class="offcanvas-header">
                <h3 class="offcanvas-title" id="staticBackdropLabel">Редактировать врача</h3>
                <button type="button" class="btn-close" data-bs-dismiss="offcanvas" aria-label="Close"></button>
            </div>
            <div class="offcanvas-body">
                <div>
                    <c:if test="${not empty sucMsg}">
                        <p class="center text-success fs-3">${sucMsg}</p>
                        <c:remove var="sucMsg" scope="session"/>
                    </c:if>
                    <c:if test="${not empty errorMsg}">
                        <p class="center text-danger fs-3">${errorMsg}</p>
                        <c:remove var="errorMsg" scope="session"/>
                    </c:if>

                    <%
                        int id = Integer.parseInt(request.getParameter("id"));
                        DoctorDAO daoEdit = new DoctorDAO(DBconnect.getCon());
                        Doctor doc = daoEdit.getDoctorById(id);
                    %>

                    <form action="../updateDoctor" method="post">
                        <div class="mb-3">
                            <label for="full" class="form-label">Полное имя</label>
                            <input type="text" name="full_name" id="full" class="form-control" required value="<%= doc.getFullName() %>">
                        </div>
                        <div class="mb-3">
                            <label for="dob" class="form-label">Дата рождения</label>
                            <input type="date" name="dob" id="dob" class="form-control" required value="<%= doc.getDob() %>">
                        </div>
                        <div class="mb-3">
                            <label for="qualif" class="form-label">Квалификация</label>
                            <input type="text" name="qualification" id="qualif" class="form-control" required value="<%= doc.getQualification() %>">
                        </div>
                        <div class="mb-3">
                            <label for="special" class="form-label">Специалист</label>
                            <select name="spec" id="special" class="form-control" required>
                                <option value=""><%= doc.getSpecialist() %></option>
                                <%
                                    SpecDAO dao = new SpecDAO(DBconnect.getCon());
                                    List<Spec> list = dao.getAllSpec();
                                    for (Spec s : list) {
                                %>
                                <option><%= s.getSpecName() %>
                                </option>
                                <%
                                    }
                                %>
                            </select>
                            <div class="mb-3">
                                <label for="email" class="form-label">Email</label>
                                <input type="email" name="email" id="email" class="form-control" required value="<%= doc.getEmail() %>">
                            </div>

                            <div class="mb-3">
                                <label for="tel" class="form-label">Телефон</label>
                                <input type="text" name="mobno" id="tel" class="form-control" required value="<%= doc.getMobNo() %>">
                            </div>

                            <div class="mb-3">
                                <label for="psw" class="form-label">Пароль</label>
                                <input type="password" name="password" id="psw" class="form-control" required value="<%= doc.getPassword() %>">
                            </div>

                            <input type="hidden" name="id" value="<%= doc.getId() %>">

                            <button class="btn btn-primary">Обновить</button>
                        </div>
                    </form>
                </div>
            </div>
        </div>




        <table class="table">
            <tr>
                <th scope="col">Имя</th>
                <th scope="col">Дата рождения</th>
                <th scope="col">Квалификация</th>
                <th scope="col">Специализация</th>
                <th scope="col">Email</th>
                <th scope="col">Телефон</th>
                <th scope="col">Действие</th>
            </tr>
            <%
                DoctorDAO dao2 = new DoctorDAO(DBconnect.getCon());
                List<Doctor> list2 = dao2.getAllDoctors();
                for (Doctor s : list2) {
            %>
            <tr>
                <td><%= s.getFullName() %></td>
                <td><%= s.getDob() %></td>
                <td><%= s.getQualification() %></td>
                <td><%= s.getSpecialist() %></td>
                <td><%= s.getEmail() %></td>
                <td><%= s.getMobNo() %></td>
                <td>
                    <a href="edit_doctor.jsp?id=<%= s.getId() %>" class="btn btn-sm btn-info">Изменить</a>
                    <a href="../deleteDoctor?id=<%= s.getId() %>" class="btn btn-sm btn-danger">Удалить</a>
                </td>
            </tr>
            <% } %>
        </table>
    </div>
</section>
</body>
</html>