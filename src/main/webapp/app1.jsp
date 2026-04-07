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




        <%-- При авторизации пользователя  if (user !=null){ session.setAttribute("userOBJ", user); создаем сессию и атрибут сщ значение
          и передаем скрытым полем --%>
        <form action="addApp" method="post" class="row g-3"> <%-- засылаем в AppServlet.java   --%>
            <input type="hidden" name="userid" value="${userOBJ.id}">

            <div class="col-md-6">
                <label for="fio" class="form-label">ФИО</label>
                <input type="text" class="form-control" name="fullname" required id="fio">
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
