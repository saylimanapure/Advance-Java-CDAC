<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Add Product</title>
</head>
<body>

<form:form modelAttribute="product"
           action="save"
           method="post"
           enctype="multipart/form-data">

    Product Id:
    <form:input path="pid"/>
    <br/>

    Product Name:
    <form:input path="pname"/>
    <form:errors path="pname"/>
    <br/>

    Qty:
    <form:input path="qty"/>
    <form:errors path="qty"/>
    <br/>

    Price:
    <form:input path="price"/>
    <form:errors path="price"/>
    <br/>

    MfgDate:
    <form:input path="mfgdate" type="date"/>
    <form:errors path="mfgdate"/>
    <br/>

    Category Id:
    <form:input path="cid"/>
    <br/>

    Image:
    <input type="file" name="image"/>
    <form:errors path="imagefilename"/>
    <br/><br/>

    <button type="submit">Save Product</button>

</form:form>

</body>
</html>
