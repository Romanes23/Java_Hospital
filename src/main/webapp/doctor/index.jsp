<%@ page import="org.ee.jacarta.hospitalsistem.entity.Doctor" %>
<%@ page import="org.ee.jacarta.hospitalsistem.DAO.DoctorDAO" %>
<%@ page import="org.ee.jacarta.hospitalsistem.DB.DBconnect" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Title</title>
    <jsp:include page="../component/allcss.jsp"/>
</head>
<body>
<c:if test="${empty doctorOBJ}">
    <c:redirect url="../doctor_login.jsp"/>
</c:if>

<jsp:include page="nuvbar.jsp"/>
<section class="admin">
    <div class="wrap">
        <h2>Панель врача</h2>
<%--        session.setAttribute("doctorOBJ"), устанавливали, когда доктор логинится--%>
        <%
            Doctor d = (Doctor)session.getAttribute("doctorOBJ");
            DoctorDAO dao = new DoctorDAO(DBconnect.getCon());
        %>




        <div class="doctor__block">
            <div class="doctor__element">
                <h4>Врач</h4>
                <h5><%=dao.countDoctors()%></h5>
            </div>
            <div class="doctor__element">
                <h4>Назначение</h4>
                <h5><%=dao.countAppointByDocId(d.getId())%></h5>
            </div>
        </div>

    </div>
</section>

</body>
</html>
