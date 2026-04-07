<%@ page import="org.ee.jacarta.hospitalsistem.DAO.AppointmentDAO" %>
<%@ page import="org.ee.jacarta.hospitalsistem.DB.DBconnect" %>
<%@ page import="org.ee.jacarta.hospitalsistem.DAO.DoctorDAO" %>
<%@ page import="org.ee.jacarta.hospitalsistem.entity.AppointmentEntity" %>
<%@ page import="java.awt.*" %>
<%@ page import="java.util.List" %>
<%@ page import="org.ee.jacarta.hospitalsistem.entity.Doctor" %><%--
  Файл для работы с пациентами через панель администратора
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
    <jsp:include page="../component/allcss.jsp"/>
</head>
<body>
<jsp:include page="navbar.jsp"/>

<c:if test="${empty adminOBJ}">
    <c:redirect url="../admin_login.jsp"/>
</c:if>

<section class="doctor">
    <div class="wrap">
        <h2>Данные пациента</h2>

        <table class="table">
            <tr>
                <th>ФИО</th>
                <th>Пол</th>
                <th>Возраст</th>
                <th>Дата назначения</th>
                <th>Email</th>
                <th>Телефон</th>
                <th>Диагноз</th>
                <th>Имя врача</th>
                <th>Адрес</th>
                <th>Статус</th>
            </tr>

            <%
               AppointmentDAO dao = new AppointmentDAO(DBconnect.getCon());
               DoctorDAO dao2 = new DoctorDAO(DBconnect.getCon());
                List<AppointmentEntity> list = dao.getAllAppoint();
               for(AppointmentEntity appointment : list) {
                   Doctor d = dao2.getDoctorById(appointment.getDoctorId());
            %>

            <tr>
                <td><%= appointment.getFullName() %></td>
                <td><%= appointment.getGender() %></td>
                <td><%= appointment.getAge() %></td>
                <td><%= appointment.getAppointDate() %></td>
                <td><%= appointment.getEmail() %></td>
                <td><%= appointment.getPhNo() %></td>
                <td><%= appointment.getDiseases() %></td>
                <td><%= d.getFullName() %></td>
                <td><%= appointment.getAdress() %></td>
                <td><%= appointment.getStatus() %></td>
            </tr>

            <% } %>
        </table>
    </div>
</section>

</body>
</html>