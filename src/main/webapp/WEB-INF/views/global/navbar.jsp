<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="ctx" value="${pageContext.request.contextPath}" />
<nav
	class="layout-navbar container-xxl navbar navbar-expand-xl navbar-detached align-items-center bg-navbar-theme"
	id="layout-navbar">

	<div class="layout-menu-toggle navbar-nav align-items-xl-center me-4 me-xl-0 d-xl-none">
		<a class="nav-item nav-link px-0 me-xl-6" href="javascript:void(0)">
			<i class="bx bx-menu bx-md"></i>
		</a>
	</div>

	<div class="navbar-nav-right d-flex align-items-center" id="navbar-collapse">

		<div class="navbar-nav align-items-center">
			<div class="nav-item navbar-search-wrapper mb-0">
				<h3 class="font-weight-bold d-inline text-sm display-inline mb-0">School name</h3>
			</div>
		</div>

		<ul class="navbar-nav flex-row align-items-center ms-auto">

			<li class="nav-item">
				<a class="nav-link p-0 d-inline-flex align-items-center justify-content-center"
				   href="${ctx}/profile" title="Profil" aria-label="Profil">
					<i class="bx bx-user-circle" style="font-size:2rem;color:#48bbb3;"></i>
				</a>
			</li>

		</ul>
	</div>

</nav>
