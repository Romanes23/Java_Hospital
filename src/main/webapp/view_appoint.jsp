<<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ page import="java.util.List" %>
<%@ page import="org.ee.jacarta.hospitalsistem.entity.User" %>
<%@ page import="org.ee.jacarta.hospitalsistem.DAO.AppointmentDAO" %>
<%@ page import="org.ee.jacarta.hospitalsistem.DB.DBconnect" %>
<%@ page import="org.ee.jacarta.hospitalsistem.DAO.DoctorDAO" %>
<%@ page import="org.ee.jacarta.hospitalsistem.entity.AppointmentEntity" %>
<%@ page import="org.ee.jacarta.hospitalsistem.entity.Doctor" %>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
    <jsp:include page="component/allcss.jsp" />
</head>
<body>
<c:if test="${empty userOBJ}">
    <c:redirect url="user_login.jsp" />
</c:if>
<jsp:include page="component/navbar.jsp" />
<div class="appointment">
    <div class="wrap">
        <h2>Просмотр назначения</h2>

        <table class="table">
            <tr>
                <th>ФИО</th>
                <th>Пол</th>
                <th>Возраст</th>
                <th>Дата назначения</th>
                <th>Диагноз</th>
                <th>Имя врача</th>
                <th>Статус</th>
            </tr>

            <% User user = (User) session.getAttribute("userOBJ");
                AppointmentDAO appointmentDAO = new AppointmentDAO(DBconnect.getCon());
                DoctorDAO doctorDAO = new DoctorDAO(DBconnect.getCon());
                List<AppointmentEntity> list = appointmentDAO.getAllAppointByLoginUser(user.getId());
                for (AppointmentEntity appointment : list) {
                    Doctor d = doctorDAO.getDoctorById(appointment.getDoctorId());
            %>
            <tr>
                <td><%= appointment.getFullName() %></td>
                <td><%= appointment.getGender() %></td>
                <td><%= appointment.getAge() %></td>
                <td><%= appointment.getAppointDate() %></td>
                <td><%= appointment.getDiseases() %></td>
                <td><%= d.getFullName() %></td>
                <td>
                    <% if("В ожидании".equals(appointment.getStatus())){ %>
                    <a href="#" class="btn btn-info">В ожидании</a>
                    <% } else { %>
                    <%= appointment.getStatus() %>
                    <% } %>
                </td>
            </tr>
            <% } %>
        </table>
    </div>
</div>
</body>
</html