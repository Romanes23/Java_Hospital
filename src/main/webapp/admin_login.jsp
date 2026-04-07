<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>  <%-- //ИМЕННО ЭТОТ ПРЕФИКС НУЖЕН--%>

<html>
<head>
    <title>Admin-Login-Page</title>
    <jsp:include page="component/allcss.jsp"/>

</head>

<body>
<jsp:include page="component/navbar.jsp"/>

<div class="height">
    <section class="form">
        <h2>Авторизация администратора</h2>

        <c:if test="${not empty sucMSG}">
            <p class = "center text-success fs-3">${sucMSG}</p>
            <c:remove var = "sucMSG" scope = "session"/>  <%-- Удалить атрибут сессии, чтобы не висело сообщение--%>
        </c:if>

       <c:if test="${not empty errMSG}">   <%-- Здесь добавляем только errMSG, тк если удачно, то переходим на гдавную страницу--%>
            <p class = "center text-danger fs-3">${errMSG}</p>
            <c:remove var = "errMSG" scope = "session"/>
        </c:if>
        <form action="adminLogin" method="post">
            <div>
                <label for="email-adress">Email:</label>
                <input type="email" class="form-control" id="email-adress"name="email" requared>
            </div>
            <div>
                <label for="psw">Пароль:</label>
                <input type="password" class="form-control" id="psw"name="password" requared>
            </div>
            <button class="btn button">Авторизация</button>
        </form>
    </section>
</div>



<jsp:include page="component/footer.jsp"/>
</body>
</html>
