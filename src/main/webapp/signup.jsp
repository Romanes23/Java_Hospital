<%@ taglib prefix="c" uri="jakarta.tags.core" %>  <%-- //ИМЕННО ЭТОТ ПРЕФИКС НУЖЕН--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>User registration</title>
    <jsp:include page="component/allcss.jsp"/>

</head>

<body>
<jsp:include page="component/navbar.jsp"/>

<div class="height">
    <section class="form">
        <h2>Регистрация пациента</h2>

        <c:if test="${not empty sucMSG}">
            <p class = "center text-success fs-3">${sucMSG}</p>
           <c:remove var = "sucMSG" scope = "session"/>  <%-- Удалить атрибут сессии, чтобы не висело сообщение--%>
        </c:if>
        <c:if test="${not empty errMSG}">
            <p class = "center text-danger fs-3">${errMSG}</p>
            <c:remove var = "errMSG" scope = "session"/>
        </c:if>

        <form action="userRegister" method="post">
            <div>
                <label for="fio">ФИО:</label>
                <input type="text" class="form-control" id="fio" name="fullname" requared>
            </div>
            <div>
                <label for="email-adress">Email:</label>
                <input type="email" class="form-control" id="email-adress" name="email" requared>
            </div>
            <div>
                <label for="psw">Пароль:</label>
                <input type="password" class="form-control" id="psw" name="password" requared>
            </div>
            <button class="btn button">Регистрация</button>
        </form>
    </section>
</div>



<jsp:include page="component/footer.jsp"/>
</body>
</html>
