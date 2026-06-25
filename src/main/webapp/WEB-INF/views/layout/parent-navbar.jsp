<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="ctx" value="${pageContext.request.contextPath}" />
<c:set var="pnav" value="${empty parentNavActive ? '' : parentNavActive}" />
<nav class="layout-navbar w-100 navbar navbar-expand-xl align-items-center bg-navbar-theme px-3 px-sm-4" id="layout-navbar-parent">
	<button class="navbar-toggler d-xl-none border-0 px-2 shadow-none" type="button" data-bs-toggle="collapse"
		data-bs-target="#navbarParentCollapse" aria-controls="navbarParentCollapse" aria-expanded="false" aria-label="Menu">
		<i class="bx bx-menu bx-md text-heading"></i>
	</button>
	<div class="navbar-nav-right d-flex align-items-center flex-grow-1" id="navbar-collapse-parent">
		<div class="collapse navbar-collapse flex-grow-1" id="navbarParentCollapse">
			<div class="navbar-nav align-items-center flex-wrap gap-1 me-auto py-2 py-xl-0">
				<a href="${ctx}/parent" class="nav-item d-flex align-items-center me-2 text-decoration-none">
					<img src="${ctx}${empty parentLogoUrl ? '/resources/img/elements/logo-educanet-PNG.png' : parentLogoUrl}" alt=""
						class="d-none d-sm-block" style="max-height:42px;width:auto;" />
				</a>
				<div class="nav-item navbar-search-wrapper mb-0">
					<span class="h5 mb-0 text-heading fw-bold"><c:out value="${empty parentSchoolName ? 'Educanet' : parentSchoolName}" /></span>
				</div>
				<a class="nav-link px-2<c:if test="${pnav == 'home'}"> active fw-semibold</c:if>" href="${ctx}/parent">
					<i class="bx bx-home-circle bx-sm me-1 align-middle"></i> Accueil
				</a>
				<a class="nav-link px-2<c:if test="${pnav == 'notifications'}"> active fw-semibold</c:if>" href="${ctx}/parent/notifications">
					<i class="bx bx-bell bx-sm me-1 align-middle"></i> Notifications
					<c:if test="${not empty parentNotificationUnreadCount and parentNotificationUnreadCount > 0}">
						<span class="badge bg-danger rounded-pill ms-1 align-middle"><c:out value="${parentNotificationUnreadCount}" /></span>
					</c:if>
				</a>
				<a class="nav-link px-2<c:if test="${pnav == 'profile'}"> active fw-semibold</c:if>" href="${ctx}/parent/profile"
					style="margin-inline-end: clamp(6rem, 12vw, 9rem);">
					<i class="bx bx-user bx-sm me-1 align-middle"></i> Profil
				</a>
				<c:if test="${not empty numeroParent}">
					<span class="navbar-text small text-muted px-2 py-2 py-xl-0 d-inline-flex align-items-center border-start border-end"
						style="margin-inline-start: clamp(12rem, 12vw, 9rem);">
						<i class="bx bx-phone bx-sm me-1 d-none d-sm-inline text-heading"></i><c:out value="${numeroParent}" />
					</span>
				</c:if>
				<a class="nav-link px-2 text-danger" href="${ctx}/logout" title="Déconnexion">
					<i class="bx bx-power-off bx-sm me-1 align-middle"></i><span class="d-none d-sm-inline">Déconnexion</span>
				</a>
			</div>
		</div>
	</div>
</nav>
