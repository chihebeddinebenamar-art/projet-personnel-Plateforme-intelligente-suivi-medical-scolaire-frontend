<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="../layout/app-infirmier-open.jsp" %>
<c:set var="ctx" value="${pageContext.request.contextPath}" />
<style>
	.ai-hero {
		background: linear-gradient(135deg, rgba(72,187,179,.14), rgba(3,195,236,.10));
		border: 1px solid rgba(72,187,179,.25);
		border-radius: 12px;
	}
	.ai-soft-card {
		border-radius: 12px;
	}
	.ai-section-title {
		letter-spacing: .04em;
		font-weight: 700;
	}
	.ai-block {
		border: 1px solid #e8edf3;
		border-radius: 10px;
		background: #fafbfc;
		padding: 0.9rem;
		white-space: pre-wrap;
	}
</style>

<div class="w-100 py-3">
	<div class="ai-hero p-3 mb-3">
		<div class="d-flex justify-content-between align-items-start flex-wrap gap-2">
		<div>
			<h1 class="h3 mb-1">${pageTitle}</h1>
			<p class="text-muted small mb-0">Analyse patient intelligente avec recommandations non critiques et planning vaccinal.</p>
		</div>
	</div>
	</div>

	<form method="get" action="${ctx}/infirmier/ia-recommandations" class="row g-2 mb-3 border rounded p-3 bg-white">
		<div class="col-md-4">
			<label class="form-label small">Niveau</label>
			<select class="form-select form-select-sm" name="niveauId">
				<option value="">Tous</option>
				<c:forEach items="${niveaux}" var="n">
					<option value="${n.id}" <c:if test="${selectedNiveauId == n.id}">selected="selected"</c:if>>${n.nom}</option>
				</c:forEach>
			</select>
		</div>
		<div class="col-md-4">
			<label class="form-label small">Classe</label>
			<select class="form-select form-select-sm" name="classeId">
				<option value="">Toutes</option>
				<c:forEach items="${classes}" var="cl">
					<option value="${cl.id}" <c:if test="${selectedClasseId == cl.id}">selected="selected"</c:if>>${cl.nom}</option>
				</c:forEach>
			</select>
		</div>
		<div class="col-md-4 d-flex align-items-end">
			<button class="btn btn-sm btn-outline-primary w-100" type="submit">Filtrer les élèves</button>
		</div>
	</form>

	<form method="post" action="${ctx}/infirmier/ia-recommandations/generate" class="row g-2 mb-3 border rounded p-3 bg-white">
		<input type="hidden" name="niveauId" value="${selectedNiveauId}" />
		<input type="hidden" name="classeId" value="${selectedClasseId}" />
		<div class="col-md-9">
			<label class="form-label">Élève</label>
			<select class="form-select" name="eleveId" required>
				<option value="">Choisir un élève</option>
				<c:forEach items="${eleves}" var="e">
					<option value="${e.id}" <c:if test="${selectedEleveId == e.id}">selected="selected"</c:if>>
						<c:out value="${e.nom} ${e.prenom} — ${e.classeNom}"/>
					</option>
				</c:forEach>
			</select>
		</div>
		<div class="col-md-3 d-flex align-items-end">
			<button class="btn btn-primary w-100" type="submit">Générer recommandations IA</button>
		</div>
	</form>

	<c:if test="${not empty errorMessage}">
		<div class="alert alert-danger">${errorMessage}</div>
	</c:if>

	<c:if test="${not empty eleveRiskAssessment and eleveRiskAssessment.riskLevel == 'HIGH'}">
		<div class="alert alert-danger border-0 shadow-sm d-flex align-items-center gap-2 mb-3" role="alert">
			<span class="fs-4" aria-hidden="true">⚠️</span>
			<div>
				<strong>Élève à surveiller en priorité</strong>
				<div class="small mb-0">Risque élevé selon les indicateurs consultations / maladies / accidents (aide à la décision, non diagnostique).</div>
			</div>
		</div>
	</c:if>

	<c:if test="${not empty parentRiskNotifyResult}">
		<div class="alert ${parentRiskNotifyResult.ok ? 'alert-success' : 'alert-warning'} border-0 shadow-sm mb-3" role="status">
			<strong>Notification parent</strong>
			<div class="small mb-0"><c:out value="${parentRiskNotifyResult.message}" /></div>
		</div>
	</c:if>

	<c:if test="${not empty eleveRiskAssessment}">
		<div class="card border-0 shadow-sm mb-3 ai-soft-card">
			<div class="card-body">
				<h2 class="h6 text-uppercase text-muted mb-3 ai-section-title">Analyse de risque</h2>
				<div class="d-flex flex-wrap align-items-center gap-2 mb-2">
					<c:choose>
						<c:when test="${eleveRiskAssessment.riskLevel == 'HIGH'}">
							<span class="badge bg-danger rounded-pill px-3 py-2">🔴 Risque élevé</span>
						</c:when>
						<c:when test="${eleveRiskAssessment.riskLevel == 'MEDIUM'}">
							<span class="badge bg-warning text-dark rounded-pill px-3 py-2">🟠 Risque moyen</span>
						</c:when>
						<c:otherwise>
							<span class="badge bg-success rounded-pill px-3 py-2">🟢 Risque faible</span>
						</c:otherwise>
					</c:choose>
					<span class="text-muted small">Score : <strong>${eleveRiskAssessment.riskScore}</strong> / 100</span>
				</div>
				<p class="mb-3 small"><strong>Message :</strong> <c:out value="${eleveRiskAssessment.followUpMessage}" /></p>
				<c:if test="${not empty eleveRiskAssessment.detectedPatterns}">
					<h3 class="h6 text-muted mb-2">Patterns détectés</h3>
					<ul class="small mb-0 ps-3">
						<c:forEach items="${eleveRiskAssessment.detectedPatterns}" var="pat">
							<li><c:out value="${pat}" /></li>
						</c:forEach>
					</ul>
				</c:if>
			</div>
		</div>
	</c:if>

	<c:if test="${not empty aiResult}">
		<div class="row g-3 mb-3">
			<div class="col-md-4">
				<div class="card border-0 shadow-sm h-100 ai-soft-card">
					<div class="card-body">
						<div class="d-flex align-items-center gap-2 mb-2">
							<span class="badge bg-label-primary rounded p-2"><i class="bx bx-user bx-sm"></i></span>
							<span class="small text-muted text-uppercase">Élève sélectionné</span>
						</div>
						<p class="mb-1 fw-semibold">
							<c:choose>
								<c:when test="${not empty selectedEleve}">
									<c:out value="${selectedEleve.nom} ${selectedEleve.prenom}" />
								</c:when>
								<c:otherwise>Non défini</c:otherwise>
							</c:choose>
						</p>
						<p class="small text-muted mb-0">
							<c:if test="${not empty selectedEleve}">
								<c:out value="${selectedEleve.niveauNom}" /> - <c:out value="${selectedEleve.classeNom}" />
							</c:if>
						</p>
					</div>
				</div>
			</div>
			<div class="col-md-4">
				<div class="card border-0 shadow-sm h-100 ai-soft-card">
					<div class="card-body">
						<div class="d-flex align-items-center gap-2 mb-2">
							<span class="badge bg-label-success rounded p-2"><i class="bx bx-check-shield bx-sm"></i></span>
							<span class="small text-muted text-uppercase">Statut IA</span>
						</div>
						<p class="mb-1 fw-semibold">
							<c:choose>
								<c:when test="${aiResult.ok}"><span class="text-success">Analyse générée</span></c:when>
								<c:otherwise><span class="text-danger">Échec d'analyse</span></c:otherwise>
							</c:choose>
						</p>
						<p class="small text-muted mb-0"><c:out value="${aiResult.message}" /></p>
					</div>
				</div>
			</div>
			<div class="col-md-4">
				<div class="card border-0 shadow-sm h-100 ai-soft-card">
					<div class="card-body">
						<div class="d-flex align-items-center gap-2 mb-2">
							<span class="badge bg-label-info rounded p-2"><i class="bx bx-pulse bx-sm"></i></span>
							<span class="small text-muted text-uppercase">Bloc statistique</span>
						</div>
						<p class="small mb-0">La section statistiques inclut couverture vaccinale, distribution maladies et groupes à risque.</p>
					</div>
				</div>
			</div>
		</div>

		<div class="card border-0 shadow-sm mb-3 ai-soft-card">
			<div class="card-body">
				<h3 class="h6 text-uppercase text-muted mb-2 ai-section-title">Résumé patient</h3>
				<div class="ai-block small"><c:out value="${aiResult.patientSummary}" /></div>
			</div>
		</div>

		<div class="card border-0 shadow-sm mb-3 ai-soft-card">
			<div class="card-body">
				<h3 class="h6 text-uppercase text-muted mb-2 ai-section-title">Analyse statistique enrichie</h3>
				<div class="ai-block small"><c:out value="${aiResult.statisticalSummary}" /></div>
			</div>
		</div>

		<div class="card border-0 shadow-sm mb-3 ai-soft-card">
			<div class="card-body">
				<h3 class="h6 text-uppercase text-muted mb-2 ai-section-title">Règles métier appliquées</h3>
				<div class="ai-block small"><c:out value="${aiResult.businessRules}" /></div>
			</div>
		</div>

		<div class="card border-0 shadow-sm mb-3 ai-soft-card">
			<div class="card-body">
				<h3 class="h6 text-uppercase text-muted mb-2 ai-section-title">Recommandations médicales non critiques</h3>
				<div class="ai-block small"><c:out value="${aiResult.recommendations}" /></div>
			</div>
		</div>

		<div class="card border-0 shadow-sm mb-3 ai-soft-card">
			<div class="card-body">
				<h3 class="h6 text-uppercase text-muted mb-2 ai-section-title">Planning vaccination proposé</h3>
				<div class="ai-block small"><c:out value="${aiResult.vaccinationPlan}" /></div>
			</div>
		</div>

		<div class="card border-0 shadow-sm ai-soft-card">
			<div class="card-body">
				<h3 class="h6 text-uppercase text-muted mb-2 ai-section-title">Conseils de prévention</h3>
				<div class="ai-block small"><c:out value="${aiResult.preventionAdvice}" /></div>
			</div>
		</div>
	</c:if>
</div>
