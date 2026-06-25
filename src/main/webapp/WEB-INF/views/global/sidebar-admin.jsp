<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false"%>

<aside id="layout-menu" class="layout-menu menu-vertical menu bg-menu-theme">
	<div class="app-brand demo">
		<a href="${pageContext.request.contextPath}/tableau-bord" class="app-brand-link">
			<img width="200" height="150" src="${pageContext.request.contextPath}/resources/img/elements/logo-educanet-PNG.png" alt="Educanet" />
		</a>
		<a href="javascript:void(0);" class="layout-menu-toggle menu-link text-large ms-auto">
			<i class="bx bx-chevron-left bx-sm d-flex align-items-center justify-content-center"></i>
		</a>
	</div>
	<div class="menu-inner-shadow"></div>

	<ul class="menu-inner py-1">
		<li class="menu-header small text-uppercase"><span class="menu-header-text">Administration</span></li>

		<li class="menu-item">
			<a href="${pageContext.request.contextPath}/tableau-bord" class="menu-link">
				<i class="menu-icon tf-icons bx bx-home-smile"></i>
				<div class="text-truncate">Tableau de bord</div>
			</a>
		</li>

		<li class="menu-item">
			<a href="${pageContext.request.contextPath}/gestion-niveaux" class="menu-link">
				<i class="menu-icon tf-icons bx bx-layer"></i>
				<div class="text-truncate">Niveaux</div>
			</a>
		</li>

		<li class="menu-item">
			<a href="${pageContext.request.contextPath}/gestion-classes" class="menu-link">
				<i class="menu-icon tf-icons bx bx-grid-alt"></i>
				<div class="text-truncate">Classes</div>
			</a>
		</li>

		<li class="menu-item">
			<a href="${pageContext.request.contextPath}/gestion-eleves" class="menu-link">
				<i class="menu-icon tf-icons bx bx-group"></i>
				<div class="text-truncate">Élèves</div>
			</a>
		</li>

		<li class="menu-header small text-uppercase mt-2"><span class="menu-header-text">Session</span></li>
		<li class="menu-item">
			<a href="${pageContext.request.contextPath}/logout" class="menu-link">
				<i class="menu-icon tf-icons bx bx-power-off"></i>
				<div class="text-truncate">Déconnexion</div>
			</a>
		</li>
	</ul>
</aside>
