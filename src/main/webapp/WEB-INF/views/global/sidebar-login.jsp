<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false"%>
<aside id="layout-menu" class="layout-menu menu-vertical menu bg-menu-theme">
	<div class="app-brand demo">
		<a href="${pageContext.request.contextPath}/login" class="app-brand-link">
			<img width="200" height="150" src="${pageContext.request.contextPath}/resources/img/elements/logo-educanet-PNG.png" alt="Educanet" />
		</a>
		<span class="layout-menu-toggle menu-link text-large ms-auto d-inline-flex align-items-center justify-content-center text-muted" title="" aria-hidden="true">
			<i class="bx bx-lock-alt bx-sm"></i>
		</span>
	</div>
	<div class="menu-inner-shadow"></div>
	<ul class="menu-inner py-1">
		<li class="menu-header small text-uppercase"><span class="menu-header-text">Accès</span></li>
		<li class="menu-item active">
			<a href="${pageContext.request.contextPath}/login" class="menu-link">
				<i class="menu-icon tf-icons bx bx-log-in-circle"></i>
				<div class="text-truncate">Connexion</div>
			</a>
		</li>
		<li class="menu-header small text-uppercase"><span class="menu-header-text">Rappel</span></li>
		<li class="menu-item ps-3 pe-3 pb-2">
			<div class="small text-muted lh-sm">
				<i class="bx bx-info-circle me-1 align-middle"></i>
				Admin / infirmier : comptes configurés. Parent : téléphone + mot de passe communiqué par l’école.
			</div>
		</li>
	</ul>
</aside>
