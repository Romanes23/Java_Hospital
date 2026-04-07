<<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Title</title>
    <jsp:include page="component/allcss.jsp"/>
</head>
<body>
<jsp:include page="component/navbar.jsp"/>

<c:if test="${empty userOBJ}">
    <c:redirect url="user_login.jsp" />
</c:if>

<div class="height">
    <section class="form">
        <h2>Изменить пароль</h2>
        <c:if test="${not empty sucMSG}">
            <p class="center text-success fs-3">${sucMSG}</p>
            <c:remove var="sucMsg" scope="session" />
        </c:if>
        <c:if test="${not empty errMSG}">
            <p class="center text-danger fs-3">${errMSG}</p>
            <c:remove var="errorMsg" scope="session" />
        </c:if>

        <form action="userChangePassword" method="post">
            <div>
                <label for="old">Введите старый пароль</label>
                <input type="password" name="oldPassword" class="form-control" id="old" required>
            </div>
            <div>
                <label for="new">Введите новый пароль</label>
                <input type="password" name="newPassword" class="form-control" id="new" required>
            </div>
            <input type="hidden" name="uid" value="${userOBJ.id}">
            <button class="btn button">Изменить пароль</button>
        </form>
    </section>
</div>
</body>
</html>