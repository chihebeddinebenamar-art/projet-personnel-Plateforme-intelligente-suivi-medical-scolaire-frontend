<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="../layout/app-admin-open.jsp" %>
<c:set var="ctx" value="${pageContext.request.contextPath}" />

<div class="w-100 py-3">
	<div class="d-flex justify-content-between align-items-start flex-wrap gap-2 mb-3">
		<div>
			<h1 class="h3 mb-1">${pageTitle}</h1>
			<p class="text-muted small mb-0">Synthèse scolarité : effectifs et répartition par niveau.</p>
		</div>
		<a class="btn btn-sm btn-outline-primary" href="${ctx}/tableau-bord">Actualiser</a>
	</div>

	<div class="row row-cols-1 row-cols-md-2 row-cols-xl-4 g-3 mb-4">
		<div class="col">
			<div class="card h-100 border-0 shadow-sm">
				<div class="card-body">
					<div class="d-flex align-items-center gap-2 mb-2">
						<span class="badge bg-label-primary rounded p-2"><i class="bx bx-layer bx-sm"></i></span>
						<span class="text-muted small text-uppercase">Niveaux</span>
					</div>
					<p class="display-6 mb-1">${countNiveaux}</p>
					<p class="small text-muted mb-0">Moyenne classes / niveau : <strong>${empty avgClassesParNiveau ? 0 : avgClassesParNiveau}</strong></p>
					<div class="progress mt-2" style="height:8px;">
						<div class="progress-bar bg-primary" role="progressbar" style="width:${countNiveaux > 0 ? 100 : 0}%;" aria-valuemin="0" aria-valuemax="100"></div>
					</div>
				</div>
			</div>
		</div>
		<div class="col">
			<div class="card h-100 border-0 shadow-sm">
				<div class="card-body">
					<div class="d-flex align-items-center gap-2 mb-2">
						<span class="badge bg-label-info rounded p-2"><i class="bx bx-grid-alt bx-sm"></i></span>
						<span class="text-muted small text-uppercase">Classes</span>
					</div>
					<p class="display-6 mb-1">${countClasses}</p>
					<p class="small text-muted mb-0">Élèves / classe : <strong>${empty avgElevesParClasse ? 0 : avgElevesParClasse}</strong></p>
					<div class="progress mt-2" style="height:8px;">
						<div class="progress-bar bg-info" role="progressbar" style="width:${countClasses > 0 ? 100 : 0}%;" aria-valuemin="0" aria-valuemax="100"></div>
					</div>
				</div>
			</div>
		</div>
		<div class="col">
			<div class="card h-100 border-0 shadow-sm">
				<div class="card-body">
					<div class="d-flex align-items-center gap-2 mb-2">
						<span class="badge bg-label-success rounded p-2"><i class="bx bx-group bx-sm"></i></span>
						<span class="text-muted small text-uppercase">Élèves</span>
					</div>
					<p class="display-6 mb-1">${countEleves}</p>
					<p class="small text-muted mb-0">Par rapport aux classes : <strong>${empty avgElevesParClasse ? 0 : avgElevesParClasse}</strong> / classe</p>
					<p class="small text-muted mb-0">Filles : <strong>${empty countFilles ? 0 : countFilles}</strong> | Garçons : <strong>${empty countGarcons ? 0 : countGarcons}</strong></p>
					<div class="progress mt-2" style="height:8px;">
						<div class="progress-bar bg-success" role="progressbar" style="width:${countEleves > 0 ? 100 : 0}%;" aria-valuemin="0" aria-valuemax="100"></div>
					</div>
				</div>
			</div>
		</div>
		<div class="col">
			<div class="card h-100 border-0 shadow-sm">
				<div class="card-body">
					<div class="d-flex align-items-center gap-2 mb-2">
						<span class="badge bg-label-danger rounded p-2"><i class="bx bx-error-alt bx-sm"></i></span>
						<span class="text-muted small text-uppercase">Émergences</span>
					</div>
					<p class="display-6 mb-1">${empty countAdminEmergences ? 0 : countAdminEmergences}</p>
					<p class="small text-muted mb-0">30 derniers jours : <strong>${empty countAdminEmergences30j ? 0 : countAdminEmergences30j}</strong></p>
					<c:if test="${countAdminEmergences > 0}">
						<div class="progress mt-2" style="height:8px;">
							<div class="progress-bar bg-danger" role="progressbar" style="width:${(empty countAdminEmergences30j ? 0 : countAdminEmergences30j) * 100.0 / countAdminEmergences}%;" aria-valuemin="0" aria-valuemax="100"></div>
						</div>
					</c:if>
				</div>
			</div>
		</div>
	</div>

	<div class="row row-cols-1 row-cols-md-4 g-3 mb-4">
		<div class="col">
			<div class="card h-100 border-0 shadow-sm">
				<div class="card-body">
					<div class="d-flex align-items-center gap-2 mb-2">
						<span class="badge bg-label-danger rounded p-2">🔴</span>
						<span class="text-muted small text-uppercase">Élèves risque élevé</span>
					</div>
					<p class="display-6 mb-1">${countElevesRisqueEleve}</p>
					<p class="small text-muted mb-0">Indicateur santé infirmerie (heuristique).</p>
				</div>
			</div>
		</div>
		<div class="col">
			<div class="card h-100 border-0 shadow-sm">
				<div class="card-body">
					<div class="d-flex align-items-center gap-2 mb-2">
						<span class="badge bg-label-warning rounded p-2">🟠</span>
						<span class="text-muted small text-uppercase">Risque moyen</span>
					</div>
					<p class="display-6 mb-1">${countElevesRisqueMoyen}</p>
				</div>
			</div>
		</div>
		<div class="col">
			<div class="card h-100 border-0 shadow-sm">
				<div class="card-body">
					<div class="d-flex align-items-center gap-2 mb-2">
						<span class="badge bg-label-success rounded p-2">🟢</span>
						<span class="text-muted small text-uppercase">Risque faible</span>
					</div>
					<p class="display-6 mb-1">${countElevesRisqueFaible}</p>
				</div>
			</div>
		</div>
		<div class="col">
			<div class="card h-100 border-0 shadow-sm">
				<div class="card-body">
					<div class="d-flex align-items-center gap-2 mb-2">
						<span class="badge bg-label-secondary rounded p-2"><i class="bx bx-group bx-sm"></i></span>
						<span class="text-muted small text-uppercase">Total</span>
					</div>
					<p class="display-6 mb-1">${countElevesRisqueFaible + countElevesRisqueMoyen + countElevesRisqueEleve}</p>
					<p class="small text-muted mb-0">Somme des profils analysés.</p>
				</div>
			</div>
		</div>
	</div>

	<div class="row g-3 mb-4">
		<div class="col-lg-8">
			<div class="card border-0 shadow-sm h-100">
				<div class="card-header border-0 pb-0"><h2 class="h6 mb-0">Élèves par niveau</h2></div>
				<div class="card-body p-0">
					<table class="table table-sm table-striped mb-0">
						<thead><tr><th>Niveau</th><th class="text-end">Élèves</th><th class="text-end">% effectif</th><th class="text-end">Classes</th></tr></thead>
						<tbody>
							<c:forEach items="${statsParNiveau}" var="row">
								<tr>
									<td>${row.nom}</td>
									<td class="text-end">${row.nbEleves}</td>
									<td class="text-end">${row.pctEleves}%</td>
									<td class="text-end">${row.nbClasses}</td>
								</tr>
							</c:forEach>
						</tbody>
					</table>
				</div>
			</div>
		</div>
		<div class="col-lg-4">
			<div class="card border-0 shadow-sm h-100">
				<div class="card-header border-0 pb-0"><h2 class="h6 mb-0">Répartition visuelle</h2></div>
				<div class="card-body">
					<c:forEach items="${statsParNiveau}" var="row">
						<div class="small text-muted mb-1 d-flex justify-content-between">
							<span>${row.nom}</span><span>${row.pctEleves}%</span>
						</div>
						<div class="progress mb-2" style="height:8px;">
							<div class="progress-bar bg-primary" role="progressbar" style="width:${row.pctEleves}%;" aria-valuemin="0" aria-valuemax="100" aria-valuenow="${row.pctEleves}"></div>
						</div>
					</c:forEach>
				</div>
			</div>
		</div>
	</div>
</div>

<%@ include file="../layout/app-admin-close.jsp" %>
<%@ include file="../layout/app-common-scripts.jsp" %>
</body>
</html>
