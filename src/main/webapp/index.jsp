<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
안녕하세요<br>
<!-- <a href="main.do">main.do요청</a>	|  -->
<a href="index.do?cmd=M001">메인</a>	| 
<a href="boardList.do?cmd=B001">게시판</a> 	|
<a href="loginForm.do?cmd=L001">로그인</a>
<br>
<form action="test.do" method="post">
	<input type="submit" value="post 요청"/>
</form>
<c:forEach var="subject" items="${ data }" varStatus="i">
	<c:out value="${ i.count }. ${ subject }"/><br>
</c:forEach>
</body>
</html>