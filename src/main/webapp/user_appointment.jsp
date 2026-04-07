<%@ page import="org.ee.jacarta.hospitalsistem.DAO.DoctorDAO" %>
<%@ page import="org.ee.jacarta.hospitalsistem.DB.DBconnect" %>
<%@ page import="java.awt.*" %>
<%@ page import="org.ee.jacarta.hospitalsistem.entity.Doctor" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <jsp:include page="component/allcss.jsp"/>
    <title>Title</title>
</head>
<body>
<jsp:include page="component/navbar.jsp"/>

<div class="appointment">
    <div class="wrap">
        <h2>Назначения </h2>

        <c:if test="${not empty sucMSG}">
            <p class = "center text-success fs-3">${sucMSG}</p>
            <c:remove var = "sucMSG" scope = "session"/>  <%-- Удалить атрибут сессии, чтобы не висело сообщение--%>
        </c:if>
        <c:if test="${not empty errMSG}">
            <p class = "center text-danger fs-3">${errMSG}</p>
            <c:remove var = "errMSG" scope = "session"/>
        </c:if>

        <form action="addAppointment" method="post" class="row g-3"> <%-- засылаем в AppointmentServlet.java   --%>
            <input type="hidden" name="userid" value="${userOBJ.id}">

            <div class="col-md-6">
                <label for="fio" class="form-label">ФИО</label>
                <input type="text" class="form-control" name="fullname" required id="fio">
            </div>
            <div class="col-md-6">
                <label for="gender" class="form-label">Пол</label>
                <select name="gender" id="gender" class="form-control">
                    <option value="femail">Женский</option>
                    <option value="mail">Мужской</option>
                </select>
            </div>
            <div class="col-md-6">
                <label for="age" class="form-label">Возраст</label>
                <input type="number" class="form-control" name="age" required id="age">
            </div>
            <div class="col-md-6">
                <label for="date" class="form-label">Дата назначения</label>
                <input type="date" class="form-control" name="appoint_date" required id="date">
            </div>
            <div class="col-md-6">
                <label for="email" class="form-label">Email</label>
                <input type="email" class="form-control" name="email" required id="email">
            </div>
            <div class="col-md-6">
                <label for="tel" class="form-label">Телефон</label>
                <input type="text" class="form-control" name="number" required id="tel">
            </div>
            <div class="col-md-6">
                <label for="diseases" class="form-label">Запрос на диагноз</label>
                <input type="text" class="form-control" name="diseases" required id="diseases">
            </div>
            <div class="col-md-6">
                <label for="doctor" class="form-label">Врач</label>
                <select name="doct" id="doctor" class="form-control">
                    <option value="">---Выбор---</option>

                    <% DoctorDAO dao = new DoctorDAO(DBconnect.getCon());
                        java.util.List<Doctor>list = dao.getAllDoctors();
                        for (Doctor doctor: list){
                    %>
                    <option value= "<%=doctor.getId() %>">  <%=doctor.getFullName()%>  ( <%=doctor.getSpecialist()%>)"</option>
                    <%}%>
                </select>
            </div>
            <div class="col-md-12">
                <label for="adress" class="form-label">Адрес</label>
                <textarea name="adress" rows=3 required id="adress" class="form-control"></textarea>
            </div>

            <c:if test="${empty userOBJ}">
                <a href="user_login.jsp" class="btn btn-info">Отправить</a>
            </c:if>
            <c:if test="${not empty userOBJ}">
               <button class="btn btn-info">Отправить</button>
            </c:if>





        </form>


    </div>
</div>





</body>
</html>
