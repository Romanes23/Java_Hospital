<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<div class="main">
    <div class="wrap">
        <ul class="menu">
            <li class="logo"><a href="index.jsp">Главная</a></li>

            <c:if test="${empty userOBJ}">
                <li><a href="admin_login.jsp">Администратор</a></li>
                <li><a href="doctor_login.jsp">Врач</a></li>
                <li><a href="user_appointment.jsp">Назначение</a></li>
                <li><a href="user_login.jsp">Пациент</a></li>
            </c:if>

            <c:if test="${not empty userOBJ}">
                <li><a href="user_appointment.jsp">Назначение</a></li>
                <li><a href="view_appoint.jsp">Просмотр назначение</a></li>

<%--                <li><a href="app1.jsp">Назначение</a></li>--%>
<%--                <li><a href="">Просмотр назначение</a></li>   &lt;%&ndash;          заглушка&ndash;%&gt;--%>
                <li>
                    <div class="dropdown">
                        <button class="btn" type="button" data-bs-toggle="dropdown" aria-expanded="false">
                                ${userOBJ.name}
                        </button>
                        <ul class="dropdown-menu">
                            <li><a class="dropdown-item" href="../change_password.jsp">Изменить пароль</a></li>
                            <li><a class="dropdown-item" href="../userLogout">Выход</a></li>
                        </ul>
                    </div>
                </li>
            </c:if>
        </ul>
    </div>
</div>



