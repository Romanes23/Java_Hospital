

<%@ page import="java.util.List" %>
<%@ page import="org.ee.jacarta.hospitalsistem.DAO.SpecDAO" %>
<%@ page import="org.ee.jacarta.hospitalsistem.entity.Spec" %>
<%@ page import="org.ee.jacarta.hospitalsistem.DB.DBconnect" %>
<%@ page import="org.ee.jacarta.hospitalsistem.entity.Doctor" %>
<%@ page import="org.ee.jacarta.hospitalsistem.DAO.DoctorDAO" %>
<%--<%@ page import="org.ee.jakarta.hospitalsystem.dao.DoctorDao" %>--%>
<%--<%@ page import="org.ee.jakarta.hospitalsystem.entity.Doctor" %>--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Title</title>
    <jsp:include page="../component/allcss.jsp"/>
</head>
<body>
<jsp:include page="navbar.jsp"/>

<section class="doctor">
    <div class="wrap">

        <button class="btn btn-primary btn-info btn-doctor" type="button" data-bs-toggle="offcanvas"
                data-bs-target="#staticBackdrop" aria-controls="staticBackdrop">
            Добавить врача
        </button>

        <div class="offcanvas offcanvas-start" data-bs-backdrop="static" tabindex="-1" id="staticBackdrop"
             aria-labelledby="staticBackdropLabel">
            <div class="offcanvas-header">
                <h3 class="offcanvas-title" id="staticBackdropLabel">Добавить врача</h3>
                <button type="button" class="btn-close" data-bs-dismiss="offcanvas" aria-label="Close"></button>
            </div>
            <div class="offcanvas-body">
                <div>
                    <form action="../addDoctor" method="post">
                        <div class="mb-3">
                            <label for="full" class="form-label">Полное имя</label>
                            <input type="text" name="full_name" id="full" class="form-control" required>
                        </div>
                        <div class="mb-3">
                            <label for="dob" class="form-label">Дата рождения</label>
                            <input type="date" name="dob" id="dob" class="form-control" required>
                        </div>
                        <div class="mb-3">
                            <label for="qualif" class="form-label">Квалификация</label>
                            <input type="text" name="qualification" id="qualif" class="form-control" required>
                        </div>
                        <div class="mb-3">
                            <label for="special" class="form-label">Специалист</label>
                            <select name="spec" id="special" class="form-control" required>
                                <option value="">--Выбор специалиста --</option>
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
                                <input type="email" name="email" id="email" class="form-control" required>
                            </div>

                            <div class="mb-3">
                                <label for="tel" class="form-label">Телефон</label>
                                <input type="text" name="mobno" id="tel" class="form-control" required>
                            </div>

                            <div class="mb-3">
                                <label for="psw" class="form-label">Пароль</label>
                                <input type="password" name="password" id="psw" class="form-control" required>
                            </div>

                            <button class="btn btn-primary">Отправить</button>
                        </div>
                    </form>
                </div>
            </div>
        </div>


        <c:if test="${not empty sucMSG}">
            <p class="center text-success fs-3">${sucMSG}</p>
            <c:remove var="sucMsg" scope="session"/>
        </c:if>
        <c:if test="${not empty errMSG}">
            <p class="center text-danger fs-3">${errMSG}</p>
            <c:remove var="errorMsg" scope="session"/>
        </c:if>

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