<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page isELIgnored="false"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="fr" class="light-style layout-navbar-fixed layout-without-menu layout-menu-fixed layout-compact" dir="ltr"
	data-theme="theme-default" data-assets-path="${pageContext.request.contextPath}/resources/" data-template="vertical-menu-template-no-customizer">
<head>
	<meta charset="UTF-8"/>
	<meta name="viewport" content="width=device-width, initial-scale=1.0">
	<meta name="app-context" content="${pageContext.request.contextPath}" />
	<title><c:out value="${empty pageTitle ? 'Espace parent' : pageTitle}" /> — <c:out value="${empty parentSchoolName ? 'Educanet' : parentSchoolName}" /></title>
	<link rel="icon" type="image/x-icon" href="${pageContext.request.contextPath}/resources/img/icons/logo.png" />
	<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/vendor/fonts/boxicons.css" />
	<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/vendor/fonts/fontawesome.css" />
	<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/vendor/css/rtl/core.css" class="template-customizer-core-css" />
	<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/vendor/css/rtl/theme-default.css" class="template-customizer-theme-css" />
	<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/demo.css" />
	<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/vendor/css/rtl/shared.css" />
	<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/vendor/libs/perfect-scrollbar/perfect-scrollbar.css" />
	<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet"/>
	<link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css" rel="stylesheet"/>
	<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/plateforme-theme.css" />
</head>
<body>
<div class="layout-wrapper layout-content-navbar">
	<div class="layout-container">
		<div class="layout-page">
			<%@ include file="parent-navbar.jsp" %>
			<div class="content-wrapper">
				<div class="container-xxl flex-grow-1 container-p-y">
