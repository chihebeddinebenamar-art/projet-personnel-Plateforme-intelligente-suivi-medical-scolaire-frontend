<%@ page language="java" contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ page isELIgnored="false"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<c:set var="ctx" value="${pageContext.request.contextPath}" />
<!DOCTYPE html>
<html lang="fr" class="light-style">
<head>
	<meta charset="utf-8">
	<meta name="viewport" content="width=device-width, initial-scale=1.0">
	<title>Connexion — Educanet</title>
	<link rel="icon" type="image/x-icon" href="${ctx}/resources/img/icons/logo.png" />
	<link rel="stylesheet" href="${ctx}/resources/vendor/fonts/boxicons.css" />
	<link rel="stylesheet" href="${ctx}/resources/vendor/css/rtl/core.css" />
	<link rel="stylesheet" href="${ctx}/resources/vendor/css/rtl/theme-default.css" />
	<link rel="stylesheet" href="${ctx}/resources/css/demo.css" />
	<link rel="stylesheet" href="${ctx}/resources/vendor/css/rtl/shared.css" />
	<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet"/>
	<link rel="stylesheet" href="${ctx}/resources/css/plateforme-theme.css" />
</head>
<body class="bg-body">
<div class="container py-4 py-md-5">
	<div class="row justify-content-center">
		<div class="col-12 col-md-10 col-lg-8 col-xl-6">
			<div class="card border-0 shadow-sm login-page-card">
				<div class="card-body p-4 p-md-5">
					<div class="mb-3">
						<img src="${ctx}/resources/img/elements/logo-educanet-PNG.png" alt="Educanet" style="max-height:56px;" />
					</div>
					<div class="d-flex align-items-center gap-3 mb-4">
						<span class="badge bg-label-primary rounded p-2"><i class="bx bx-log-in-circle bx-sm"></i></span>
						<div>
							<h1 class="h4 mb-0"><spring:message code="connexion" /></h1>
							<p class="text-muted small mb-0">Plateforme santé et scolarité</p>
						</div>
					</div>

					<c:if test="${param.error != null}">
						<div class="alert alert-danger mb-3" role="alert">Identifiant ou mot de passe incorrect.</div>
					</c:if>
					<c:if test="${param.logout != null}">
					</c:if>
					<c:if test="${errorMessage != null}">
						<div class="alert alert-danger mb-3" role="alert"><spring:message code="invalide" /></div>
					</c:if>

					<form action="${ctx}/login" method="post">
						<div class="mb-3">
							<label class="form-label" for="login-username"><spring:message code="login" /></label>
							<div class="input-group">
								<span class="input-group-text"><i class="bx bx-user text-muted"></i></span>
								<input id="login-username" type="text" class="form-control" name="username"
									   autocomplete="username" required />
							</div>
						</div>
						<div class="mb-4">
							<label class="form-label" for="login-password"><spring:message code="Motdepasse" /></label>
							<div class="input-group flex-nowrap">
								<span class="input-group-text flex-shrink-0"><i class="bx bx-lock-alt text-muted"></i></span>
								<input id="login-password" type="password" class="form-control min-w-0" name="password"
									   autocomplete="current-password" required />
								<label class="input-group-text flex-shrink-0 mb-0" for="login-pw-reveal" title="Afficher ou masquer le mot de passe">
									<input type="checkbox" id="login-pw-reveal" class="visually-hidden" autocomplete="off"
										onchange="var p=document.getElementById('login-password');if(p)p.type=this.checked?'text':'password';" />
									<i class="bx bx-show bx-sm text-muted" aria-hidden="true"></i>
								</label>
							</div>
						</div>
						<button type="submit" class="btn btn-educanet-add w-100 py-2">
							<i class="bx bx-right-arrow-alt me-1"></i><spring:message code="connect" />
						</button>
					</form>
				</div>
			</div>
		</div>
	</div>
</div>
</body>
</html>
