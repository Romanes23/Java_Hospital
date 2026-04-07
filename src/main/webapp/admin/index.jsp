<%@ page import="org.ee.jacarta.hospitalsistem.DAO.DoctorDAO" %>
<%@ page import="org.ee.jacarta.hospitalsistem.DB.DBconnect" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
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
<section class="admin">

    <div class="wrap">
        <h2>Панель администратора </h2>

        <c:if test="${not empty sucMSG}">
            <p class="center text-success fs-3">${sucMSG}</p>
            <c:remove var="sucMsg" scope="session"/>
        </c:if>
        <c:if test="${not empty errMSG}">
            <p class="center text-danger fs-3">${errMSG}</p>
            <c:remove var="errorMsg" scope="session"/>
        </c:if>
<%
    DoctorDAO dao = new DoctorDAO(DBconnect.getCon());
%>

            <div class="admin__block">

                <div class="admin__element">
                    <img src="../img/admin_1.png" alt="">
                    <h3>Врач</h3>
                    <p><%= dao.countDoctors()%></p>
                </div>
                <div class="admin__element">
                    <img src="../img/admin_2.png" alt="">
                    <h3>Пациенты</h3>
                    <p><%= dao.countUsers()%></p>
                </div>
                <div class="admin__element">
                    <img src="../img/admin_3.png" alt="">
                    <h3>Общее</h3>
                    <p><%= dao.countAppoint()%></p>
                </div>
                <div class="admin__element" data-bs-target="#exampleModal" data-bs-toggle="modal">
                    <img src="../img/admin_4.png" alt="">
                    <h3>Специалист</h3>
                    <p><%= dao.countSpecialists()%></p>
                </div>
            </div>
<%--        <!-- Button trigger modal -->--%>
<%--        <button type="button" class="btn btn-primary" data-bs-toggle="modal" data-bs-target="#exampleModal">--%>
<%--            Launch demo modal--%>
<%--        </button>--%>

        <!-- Modal -->
        <div class="modal fade" id="exampleModal" tabindex="-1" aria-labelledby="exampleModalLabel" aria-hidden="true">
            <div class="modal-dialog">
                <div class="modal-content">
                    <div class="modal-header">
                        <h1 class="modal-title fs-5" id="exampleModalLabel">Специалист</h1>
                        <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                    </div>
                    <div class="modal-body">
                            <form action="../addSpec" method="post">
                                <div class="modal-body">

                                    <div class="form-group">
                                        <label for="spec">Введите имя специалиста</label>
                                        <input type="text" name="specName" class="form-control" id="spec">
                                    </div>
                                </div>
                                <div class="modal-footer">
                                    <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Закрыть</button>
                                    <button class="btn btn-primary">Добавить</button>
                                </div>
                            </form>
                    </div>
<%--                    <div class="modal-footer">--%>
<%--                        <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Закрыть</button>--%>
<%--                        <button type="button" class="btn btn-primary">Сохранить</button>--%>
<%--                    </div>--%>
                </div>
            </div>
        </div>
    </div>

</section>

</body>
</html>
