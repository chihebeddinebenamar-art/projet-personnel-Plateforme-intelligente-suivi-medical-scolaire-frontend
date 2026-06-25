<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false"%>

<aside id="layout-menu" class="layout-menu menu-vertical menu bg-menu-theme">
	<div class="app-brand demo">
		<a href="${pageContext.request.contextPath}/infirmier/tableau-bord" class="app-brand-link">
			<img width="200" height="150" src="${pageContext.request.contextPath}/resources/img/elements/logo-educanet-PNG.png" alt="Educanet" />
		</a>
		<a href="javascript:void(0);" class="layout-menu-toggle menu-link text-large ms-auto">
			<i class="bx bx-chevron-left bx-sm d-flex align-items-center justify-content-center"></i>
		</a>
	</div>
	<div class="menu-inner-shadow"></div>

	<ul class="menu-inner py-1">
		<li class="menu-header small text-uppercase"><span class="menu-header-text">Infirmier scolaire</span></li>

		<li class="menu-item">
			<a href="${pageContext.request.contextPath}/infirmier/tableau-bord" class="menu-link">
				<i class="menu-icon tf-icons bx bx-home-smile"></i>
				<div class="text-truncate">Tableau de bord</div>
			</a>
		</li>

		<li class="menu-item">
			<a href="${pageContext.request.contextPath}/infirmier/vaccinations" class="menu-link">
				<i class="menu-icon tf-icons bx bx-plus-medical"></i>
				<div class="text-truncate">Vaccination</div>
			</a>
		</li>

		<li class="menu-item">
			<a href="${pageContext.request.contextPath}/infirmier/stock-vaccins" class="menu-link">
				<i class="menu-icon tf-icons bx bx-package"></i>
				<div class="text-truncate">Stock vaccins</div>
			</a>
		</li>

		<li class="menu-item">
			<a href="${pageContext.request.contextPath}/infirmier/rappels-vaccination" class="menu-link">
				<i class="menu-icon tf-icons bx bx-bell"></i>
				<div class="text-truncate">Rappels vaccination</div>
			</a>
		</li>

		<li class="menu-item">
			<a href="${pageContext.request.contextPath}/infirmier/consultations" class="menu-link">
				<i class="menu-icon tf-icons bx bx-notepad"></i>
				<div class="text-truncate">Consultation</div>
			</a>
		</li>

		<li class="menu-item">
			<a href="${pageContext.request.contextPath}/infirmier/accidents" class="menu-link">
				<i class="menu-icon tf-icons bx bx-error-alt"></i>
				<div class="text-truncate">Émergence scolaire</div>
			</a>
		</li>

		<li class="menu-item">
			<a href="${pageContext.request.contextPath}/carnet-medical" class="menu-link">
				<i class="menu-icon tf-icons bx bx-book-bookmark"></i>
				<div class="text-truncate">Carnet</div>
			</a>
		</li>

		<li class="menu-item">
			<a href="${pageContext.request.contextPath}/infirmier/maladies" class="menu-link">
				<i class="menu-icon tf-icons bx bx-heart"></i>
				<div class="text-truncate">Maladies</div>
			</a>
		</li>

		<li class="menu-item">
			<a href="${pageContext.request.contextPath}/infirmier/ia-recommandations" class="menu-link">
				<i class="menu-icon tf-icons bx bx-brain"></i>
				<div class="text-truncate">IA recommandations</div>
			</a>
		</li>
		<li class="menu-item">
			<a href="${pageContext.request.contextPath}/infirmier/statistiques" class="menu-link">
				<i class="menu-icon tf-icons bx bx-bar-chart-alt-2"></i>
				<div class="text-truncate">Statistique</div>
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
