<%--
  Файл для работы с пациентами через панель доктора
--%>

<%@ page import="java.sql.Connection" %>

<%@ page import="java.util.List" %>
<%@ page import="org.ee.jacarta.hospitalsistem.entity.Doctor" %>
<%@ page import="org.ee.jacarta.hospitalsistem.DAO.AppointmentDAO" %>
<%@ page import="org.ee.jacarta.hospitalsistem.DB.DBconnect" %>
<%@ page import="org.ee.jacarta.hospitalsistem.entity.AppointmentEntity" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Title</title>
    <jsp:include page="../component/allcss.jsp" />
</head>
<body>
<jsp:include page="nuvbar.jsp" />

<c:if test="${empty doctorOBJ}">
    <c:redirect url="../doctor_login.jsp" />
</c:if>

<section class="doctor">
    <div class="wrap">
        <h2>Панель обращений</h2>

        <c:if test="${not empty sucMSG}">
            <p class="center text-success fs-3">${sucMSG}</p>
            <c:remove var="sucMSG" scope="session" />
        </c:if>
        <c:if test="${not empty errorMSG}">
            <p class="center text-danger fs-3">${errorMSG}</p>
            <c:remove var="errorMSG" scope="session" />
        </c:if>

        <table class="table">
            <tr>
                <th>ФИО</th>
                <th>Пол</th>
                <th>Возраст</th>
                <th>Дата назначения</th>
                <th>Email</th>
                <th>Телефон</th>
                <th>Диагноз</th>
                <th>Статус</th>
                <th>Действие</th>
            </tr>
            <%
               Doctor doc = (Doctor) session.getAttribute("doctorOBJ");
                AppointmentDAO dao = new AppointmentDAO(DBconnect.getCon());
                List<AppointmentEntity> list = dao.getAllAppointByDoctorLogin(doc.getId());
                for (AppointmentEntity app : list) {
            %>
            <tr>
                <td><%= app.getFullName() %></td>
                <td><%= app.getGender() %></td>
                <td><%= app.getAge() %></td>
                <td><%= app.getAppointDate() %></td>
                <td><%= app.getEmail() %></td>
                <td><%= app.getPhNo() %></td>
                <td><%= app.getDiseases() %></td>
                <td><%= app.getStatus() %></td>
                <td>
                    <%
                        if("В ожидании".equals(app.getStatus())){
                    %>
                    <a href="comment.jsp?id=<%= app.getId() %>" class="btn btn-sm btn-info">Комментарий</a>
                    <% } else { %>
                    <a href="#" class="btn btn-sm disabled">Комментарий</a>
                    <% } %>
                </td>
            </tr>
            <% } %>
        </table>
    </div>
</section>

</body>
</html>