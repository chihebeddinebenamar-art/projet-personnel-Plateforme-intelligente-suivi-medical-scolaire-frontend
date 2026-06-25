<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="../layout/app-infirmier-open.jsp" %>
<c:set var="ctx" value="${pageContext.request.contextPath}" />

<div class="w-100 py-3">
	<div class="d-flex justify-content-between align-items-start flex-wrap gap-2 mb-3">
		<div>
			<h1 class="h3 mb-1">${pageTitle}</h1>
			<p class="text-muted small mb-0">Vaccinations, stock, consultations et urgences.</p>
		</div>
	</div>

	<div class="row row-cols-1 row-cols-sm-2 row-cols-lg-3 g-3 mb-3 infirmier-dashboard-kpi-7">
		<div class="col">
			<button type="button" class="btn p-0 border-0 shadow-none w-100 text-start" data-bs-toggle="modal" data-bs-target="#modalRiskHigh">
				<div class="card h-100 border-0 shadow-sm">
					<div class="card-body">
						<div class="d-flex align-items-center gap-2 mb-2">
							<span class="badge bg-label-danger rounded p-2">🔴</span>
							<span class="text-muted small text-uppercase">Élèves risque élevé</span>
						</div>
						<p class="display-6 mb-1">${countElevesRisqueEleve}</p>
						<p class="small text-muted mb-0">Cliquer pour voir la liste.</p>
					</div>
				</div>
			</button>
		</div>
		<div class="col">
			<button type="button" class="btn p-0 border-0 shadow-none w-100 text-start" data-bs-toggle="modal" data-bs-target="#modalRiskMedium">
				<div class="card h-100 border-0 shadow-sm">
					<div class="card-body">
						<div class="d-flex align-items-center gap-2 mb-2">
							<span class="badge bg-label-warning rounded p-2">🟠</span>
							<span class="text-muted small text-uppercase">Risque moyen</span>
						</div>
						<p class="display-6 mb-1">${countElevesRisqueMoyen}</p>
						<p class="small text-muted mb-0">Cliquer pour voir la liste.</p>
					</div>
				</div>
			</button>
		</div>
		<div class="col">
			<button type="button" class="btn p-0 border-0 shadow-none w-100 text-start" data-bs-toggle="modal" data-bs-target="#modalRiskLow">
				<div class="card h-100 border-0 shadow-sm">
					<div class="card-body">
						<div class="d-flex align-items-center gap-2 mb-2">
							<span class="badge bg-label-success rounded p-2">🟢</span>
							<span class="text-muted small text-uppercase">Risque faible</span>
						</div>
						<p class="display-6 mb-1">${countElevesRisqueFaible}</p>
						<p class="small text-muted mb-0">Cliquer pour voir la liste.</p>
					</div>
				</div>
			</button>
		</div>
		<div class="col">
			<button type="button" class="btn p-0 border-0 shadow-none w-100 text-start" data-bs-toggle="modal" data-bs-target="#modalRiskAll">
				<div class="card h-100 border-0 shadow-sm">
					<div class="card-body">
						<div class="d-flex align-items-center gap-2 mb-2">
							<span class="badge bg-label-secondary rounded p-2"><i class="bx bx-pulse bx-sm"></i></span>
							<span class="text-muted small text-uppercase">Total scanné</span>
						</div>
						<p class="display-6 mb-1">${countElevesRisqueFaible + countElevesRisqueMoyen + countElevesRisqueEleve}</p>
						<p class="small text-muted mb-0">Cliquer pour voir la liste.</p>
					</div>
				</div>
			</button>
		</div>
		<div class="col">
			<button type="button" class="btn p-0 border-0 shadow-none w-100 text-start" data-bs-toggle="modal" data-bs-target="#modalVaccinationsEnAttente">
				<div class="card h-100 border-0 shadow-sm">
					<div class="card-body">
						<div class="d-flex align-items-center gap-2 mb-2">
							<span class="badge bg-label-warning rounded p-2"><i class="bx bx-time-five bx-sm"></i></span>
							<span class="text-muted small text-uppercase">Élèves en attente</span>
						</div>
						<p class="display-6 mb-1">${countElevesVaccinationEnAttente}</p>
						<p class="small text-muted mb-0">Cliquer pour voir la liste.</p>
					</div>
				</div>
			</button>
		</div>
		<div class="col">
			<button type="button" class="btn p-0 border-0 shadow-none w-100 text-start" data-bs-toggle="modal" data-bs-target="#modalStockFaible">
				<div class="card h-100 border-0 shadow-sm">
					<div class="card-body">
						<div class="d-flex align-items-center gap-2 mb-2">
							<span class="badge bg-label-danger rounded p-2"><i class="bx bx-package bx-sm"></i></span>
							<span class="text-muted small text-uppercase">Stock faible (<=3)</span>
						</div>
						<p class="display-6 mb-1">${countStockFaibleTypes}</p>
						<p class="small text-muted mb-0">Cliquer pour voir la liste.</p>
					</div>
				</div>
			</button>
		</div>
		<div class="col">
			<button type="button" class="btn p-0 border-0 shadow-none w-100 text-start" data-bs-toggle="modal" data-bs-target="#modalRappelsVaccinationAVenir">
				<div class="card h-100 border-0 shadow-sm">
					<div class="card-body">
						<div class="d-flex align-items-center gap-2 mb-2">
							<span class="badge bg-label-info rounded p-2"><i class="bx bx-calendar-event bx-sm"></i></span>
							<span class="text-muted small text-uppercase">Rappels vaccination à venir</span>
						</div>
						<p class="display-6 mb-1">${empty countRappelsVaccinationAVenir ? 0 : countRappelsVaccinationAVenir}</p>
						<p class="small text-muted mb-0">Cliquer pour la liste.</p>
					</div>
				</div>
			</button>
		</div>
	</div>

	<%-- Modals liste élèves par risque --%>
	<div class="modal fade" id="modalRiskHigh" tabindex="-1" aria-labelledby="modalRiskHighTitle" aria-hidden="true">
		<div class="modal-dialog modal-dialog-scrollable modal-lg modal-dialog-centered">
			<div class="modal-content">
				<div class="modal-header">
					<h5 class="modal-title" id="modalRiskHighTitle">🔴 Élèves à risque élevé</h5>
					<button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Fermer"></button>
				</div>
				<div class="modal-body p-0">
					<c:choose>
						<c:when test="${empty countElevesRisqueEleve or countElevesRisqueEleve == 0}">
							<p class="small text-muted p-3 mb-0">Aucun élève dans cette catégorie.</p>
						</c:when>
						<c:otherwise>
							<div class="table-responsive">
								<table class="table table-sm table-striped align-middle mb-0">
									<thead class="table-light"><tr><th>Élève</th><th>Classe</th><th>Niveau</th><th>Score</th><th></th></tr></thead>
									<tbody>
										<c:forEach items="${riskElevesRows}" var="row">
											<c:if test="${row.riskLevel == 'HIGH'}">
												<tr>
													<td class="fw-semibold"><c:out value="${row.nomComplet}" /></td>
													<td><c:out value="${row.classeNom}" /></td>
													<td><c:out value="${row.niveauNom}" /></td>
													<td><strong><c:out value="${row.riskScore}" /></strong></td>
													<td><a class="btn btn-sm btn-primary" href="${ctx}/infirmier/ia-recommandations?eleveId=${row.eleveId}">IA</a></td>
												</tr>
											</c:if>
										</c:forEach>
									</tbody>
								</table>
							</div>
						</c:otherwise>
					</c:choose>
				</div>
			</div>
		</div>
	</div>
	<div class="modal fade" id="modalRiskMedium" tabindex="-1" aria-labelledby="modalRiskMediumTitle" aria-hidden="true">
		<div class="modal-dialog modal-dialog-scrollable modal-lg modal-dialog-centered">
			<div class="modal-content">
				<div class="modal-header">
					<h5 class="modal-title" id="modalRiskMediumTitle">🟠 Élèves à risque moyen</h5>
					<button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Fermer"></button>
				</div>
				<div class="modal-body p-0">
					<c:choose>
						<c:when test="${empty countElevesRisqueMoyen or countElevesRisqueMoyen == 0}">
							<p class="small text-muted p-3 mb-0">Aucun élève dans cette catégorie.</p>
						</c:when>
						<c:otherwise>
							<div class="table-responsive">
								<table class="table table-sm table-striped align-middle mb-0">
									<thead class="table-light"><tr><th>Élève</th><th>Classe</th><th>Niveau</th><th>Score</th><th></th></tr></thead>
									<tbody>
										<c:forEach items="${riskElevesRows}" var="row">
											<c:if test="${row.riskLevel == 'MEDIUM'}">
												<tr>
													<td class="fw-semibold"><c:out value="${row.nomComplet}" /></td>
													<td><c:out value="${row.classeNom}" /></td>
													<td><c:out value="${row.niveauNom}" /></td>
													<td><strong><c:out value="${row.riskScore}" /></strong></td>
													<td><a class="btn btn-sm btn-primary" href="${ctx}/infirmier/ia-recommandations?eleveId=${row.eleveId}">IA</a></td>
												</tr>
											</c:if>
										</c:forEach>
									</tbody>
								</table>
							</div>
						</c:otherwise>
					</c:choose>
				</div>
			</div>
		</div>
	</div>
	<div class="modal fade" id="modalRiskLow" tabindex="-1" aria-labelledby="modalRiskLowTitle" aria-hidden="true">
		<div class="modal-dialog modal-dialog-scrollable modal-lg modal-dialog-centered">
			<div class="modal-content">
				<div class="modal-header">
					<h5 class="modal-title" id="modalRiskLowTitle">🟢 Élèves à risque faible</h5>
					<button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Fermer"></button>
				</div>
				<div class="modal-body p-0">
					<c:choose>
						<c:when test="${empty countElevesRisqueFaible or countElevesRisqueFaible == 0}">
							<p class="small text-muted p-3 mb-0">Aucun élève dans cette catégorie.</p>
						</c:when>
						<c:otherwise>
							<div class="table-responsive">
								<table class="table table-sm table-striped align-middle mb-0">
									<thead class="table-light"><tr><th>Élève</th><th>Classe</th><th>Niveau</th><th>Score</th><th></th></tr></thead>
									<tbody>
										<c:forEach items="${riskElevesRows}" var="row">
											<c:if test="${row.riskLevel == 'LOW'}">
												<tr>
													<td class="fw-semibold"><c:out value="${row.nomComplet}" /></td>
													<td><c:out value="${row.classeNom}" /></td>
													<td><c:out value="${row.niveauNom}" /></td>
													<td><strong><c:out value="${row.riskScore}" /></strong></td>
													<td><a class="btn btn-sm btn-primary" href="${ctx}/infirmier/ia-recommandations?eleveId=${row.eleveId}">IA</a></td>
												</tr>
											</c:if>
										</c:forEach>
									</tbody>
								</table>
							</div>
						</c:otherwise>
					</c:choose>
				</div>
			</div>
		</div>
	</div>
	<div class="modal fade" id="modalRiskAll" tabindex="-1" aria-labelledby="modalRiskAllTitle" aria-hidden="true">
		<div class="modal-dialog modal-dialog-scrollable modal-xl modal-dialog-centered">
			<div class="modal-content">
				<div class="modal-header">
					<h5 class="modal-title" id="modalRiskAllTitle">Tous les élèves (score de risque)</h5>
					<button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Fermer"></button>
				</div>
				<div class="modal-body p-0">
					<c:choose>
						<c:when test="${empty riskElevesRows}">
							<p class="small text-muted p-3 mb-0">Aucun élève à afficher.</p>
						</c:when>
						<c:otherwise>
							<div class="table-responsive">
								<table class="table table-sm table-striped align-middle mb-0">
									<thead class="table-light"><tr><th>Élève</th><th>Classe</th><th>Niveau</th><th>Risque</th><th>Score</th><th></th></tr></thead>
									<tbody>
										<c:forEach items="${riskElevesRows}" var="row">
											<tr>
												<td class="fw-semibold"><c:out value="${row.nomComplet}" /></td>
												<td><c:out value="${row.classeNom}" /></td>
												<td><c:out value="${row.niveauNom}" /></td>
												<td>
													<c:choose>
														<c:when test="${row.riskLevel == 'HIGH'}"><span class="badge bg-danger">🔴</span></c:when>
														<c:when test="${row.riskLevel == 'MEDIUM'}"><span class="badge bg-warning text-dark">🟠</span></c:when>
														<c:otherwise><span class="badge bg-success">🟢</span></c:otherwise>
													</c:choose>
												</td>
												<td><strong><c:out value="${row.riskScore}" /></strong></td>
												<td><a class="btn btn-sm btn-primary" href="${ctx}/infirmier/ia-recommandations?eleveId=${row.eleveId}">IA</a></td>
											</tr>
										</c:forEach>
									</tbody>
								</table>
							</div>
						</c:otherwise>
					</c:choose>
				</div>
			</div>
		</div>
	</div>

	<div class="row row-cols-1 row-cols-sm-2 row-cols-xl-3 g-3 mb-3">
		<div class="col">
			<div class="card h-100 border-0 shadow-sm">
				<div class="card-body">
					<div class="d-flex align-items-center gap-2 mb-2">
						<span class="badge bg-label-primary rounded p-2"><i class="bx bx-plus-medical bx-sm"></i></span>
						<span class="text-muted small text-uppercase">Vaccinations</span>
					</div>
					<p class="display-6 mb-1">${vacTotal}</p>
					<p class="small text-muted mb-1">Sans date de vaccination : <strong>${vacEnAttente}</strong></p>
					<p class="small mb-2"><span class="badge bg-label-success">${vacPctReal}%</span> réalisées · <span class="badge bg-label-warning">${vacPctAtt}%</span> en attente</p>
					<div class="small text-muted mt-2">Réalisées</div>
					<progress class="w-100" value="${vacPctReal}" max="100"></progress>
					<div class="small text-muted">En attente</div>
					<progress class="w-100" value="${vacPctAtt}" max="100"></progress>
				</div>
			</div>
		</div>
		<div class="col">
			<div class="card h-100 border-0 shadow-sm">
				<div class="card-body">
					<div class="d-flex align-items-center gap-2 mb-2">
						<span class="badge bg-label-primary rounded p-2"><i class="bx bx-line-chart bx-sm"></i></span>
						<span class="text-muted small text-uppercase">Taux de vaccination</span>
					</div>
					<p class="display-6 mb-1">${vacCoveragePct}%</p>
					<p class="small text-muted mb-0">Élèves vaccinés : <strong>${vacCoverageEleves}</strong> / ${vacCoverageElevesTotal}</p>
					<progress class="w-100 mt-2" value="${vacCoveragePct}" max="100"></progress>
				</div>
			</div>
		</div>
		<div class="col">
			<div class="card h-100 border-0 shadow-sm">
				<div class="card-body">
					<div class="d-flex align-items-center gap-2 mb-2">
						<span class="badge bg-label-warning rounded p-2"><i class="bx bx-bell bx-sm"></i></span>
						<span class="text-muted small text-uppercase">Rappels</span>
					</div>
					<p class="display-6 mb-1">${countRappels}</p>
					<p class="small text-muted mb-1">Prochains 7 jours : <strong>${empty countRappelsProchain7J ? 0 : countRappelsProchain7J}</strong></p>
					<p class="small text-muted mb-0">En retard : <strong>${empty countRappelsEnRetard ? 0 : countRappelsEnRetard}</strong></p>
					<c:if test="${countRappels > 0}">
						<div class="small text-muted mt-2">Part prochains 7 jours</div>
						<progress class="w-100" value="${(empty countRappelsProchain7J ? 0 : countRappelsProchain7J) * 100.0 / countRappels}" max="100"></progress>
						<div class="small text-muted">Part en retard</div>
						<progress class="w-100" value="${(empty countRappelsEnRetard ? 0 : countRappelsEnRetard) * 100.0 / countRappels}" max="100"></progress>
					</c:if>
				</div>
			</div>
		</div>
		<div class="col">
			<div class="card h-100 border-0 shadow-sm">
				<div class="card-body">
					<div class="d-flex align-items-center gap-2 mb-2">
						<span class="badge bg-label-info rounded p-2"><i class="bx bx-notepad bx-sm"></i></span>
						<span class="text-muted small text-uppercase">Consultations</span>
					</div>
					<p class="display-6 mb-1">${countConsultations}</p>
					<p class="small text-muted mb-2">Part vs émergences : ${activiteConsultPct}% / ${activiteAccidentPct}%</p>
					<p class="small text-muted mb-1">Derniers 30 jours : <strong>${empty countConsultations30j ? 0 : countConsultations30j}</strong></p>
					<p class="small text-muted mb-1">Avec fièvre (>=38°C) : <strong>${empty countConsultationsFievre ? 0 : countConsultationsFievre}</strong></p>
					<p class="small text-muted mb-0">Vomissement/diarrhée : <strong>${empty countConsultationsSymptomes ? 0 : countConsultationsSymptomes}</strong></p>
					<progress class="w-100 mt-2" value="${activiteConsultPct}" max="100"></progress>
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
					<p class="display-6 mb-1">${countAccidents}</p>
					<p class="small text-muted mb-0">Derniers 30 jours : <strong>${empty countAccidents30j ? 0 : countAccidents30j}</strong></p>
				</div>
			</div>
		</div>

		<div class="col">
			<div class="card h-100 border-0 shadow-sm">
				<div class="card-body">
					<div class="d-flex align-items-center gap-2 mb-2">
						<span class="badge bg-label-success rounded p-2"><i class="bx bx-package bx-sm"></i></span>
						<span class="text-muted small text-uppercase">Stock (doses)</span>
					</div>
					<p class="display-6 mb-1">${stockDosesTotal}</p>
					<p class="small text-muted mb-2">Types : ${stockTypesCount} · à zéro : ${stockTypesVides}</p>
					<p class="small text-muted mb-0">Types critiques (1-10) : <strong>${empty stockTypesCritiques ? 0 : stockTypesCritiques}</strong></p>
				</div>
			</div>
		</div>
		<div class="col">
			<div class="card h-100 border-0 shadow-sm">
				<div class="card-body">
					<div class="d-flex align-items-center gap-2 mb-2">
						<span class="badge bg-label-secondary rounded p-2"><i class="bx bx-plus-medical bx-sm"></i></span>
						<span class="text-muted small text-uppercase">Statistiques maladies</span>
					</div>
					<p class="small text-muted mb-1">Total maladies enregistrées : <strong>${countMaladiesTotal}</strong></p>
					<p class="small text-muted mb-1">Allergies : <strong>${countAllergies}</strong> (${maladiesAllergiesPct}%)</p>
					<p class="small text-muted mb-1">Maladies chroniques : <strong>${countChroniques}</strong> (${maladiesChroniquesPct}%)</p>
					<p class="small text-muted mb-0">Élèves concernés : <strong>${countElevesAvecMaladies}</strong></p>
					<div class="small text-muted mt-2">Part allergies</div>
					<progress class="w-100" value="${maladiesAllergiesPct}" max="100"></progress>
					<div class="small text-muted">Part chroniques</div>
					<progress class="w-100" value="${maladiesChroniquesPct}" max="100"></progress>
				</div>
			</div>
		</div>
	</div>

	<div class="modal fade" id="modalVaccinationsEnAttente" tabindex="-1" aria-labelledby="modalVaccinationsEnAttenteTitle" aria-hidden="true">
		<div class="modal-dialog modal-dialog-scrollable modal-xl modal-dialog-centered">
			<div class="modal-content">
				<div class="modal-header">
					<h5 class="modal-title" id="modalVaccinationsEnAttenteTitle">Élèves avec vaccination en attente</h5>
					<button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Fermer"></button>
				</div>
				<div class="modal-body p-0">
					<c:choose>
						<c:when test="${empty pendingVaccinationRows}">
							<p class="small text-muted p-3 mb-0">Aucun élève en attente pour le moment.</p>
						</c:when>
						<c:otherwise>
							<div class="table-responsive">
								<table class="table table-sm table-striped align-middle mb-0">
									<thead class="table-light">
										<tr>
											<th>Élève</th>
											<th>Classe</th>
											<th>Niveau</th>
											<th>Type vaccin</th>
											<th>Date prévue</th>
											<th>Statut</th>
											<th></th>
										</tr>
									</thead>
									<tbody>
										<c:forEach items="${pendingVaccinationRows}" var="row">
											<tr>
												<td class="fw-semibold"><c:out value="${row.nomComplet}" /></td>
												<td><c:out value="${row.classeNom}" /></td>
												<td><c:out value="${row.niveauNom}" /></td>
												<td><c:out value="${row.typeVaccinNom}" /></td>
												<td><c:out value="${row.datePrevue}" /></td>
												<td>
													<c:choose>
														<c:when test="${row.status == 'EN_ATTENTE'}">
															<span class="badge bg-warning text-dark">En attente</span>
														</c:when>
														<c:otherwise>
															<span class="badge bg-secondary"><c:out value="${row.status}" /></span>
														</c:otherwise>
													</c:choose>
												</td>
												<td>
													<a class="btn btn-sm btn-primary"
													   href="${ctx}/infirmier/vaccinations?edit=${row.vaccinationId}&niveauId=&classeId=&typeVaccinId=&q=&numeroLot=#modal-modifier-vaccination">
														Modifier
													</a>
												</td>
											</tr>
										</c:forEach>
									</tbody>
								</table>
							</div>
						</c:otherwise>
					</c:choose>
				</div>
			</div>
		</div>
	</div>
	<div class="modal fade" id="modalStockFaible" tabindex="-1" aria-labelledby="modalStockFaibleTitle" aria-hidden="true">
		<div class="modal-dialog modal-dialog-scrollable modal-lg modal-dialog-centered">
			<div class="modal-content">
				<div class="modal-header">
					<h5 class="modal-title" id="modalStockFaibleTitle">Produits avec stock faible (<=3)</h5>
					<button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Fermer"></button>
				</div>
				<div class="modal-body p-0">
					<c:choose>
						<c:when test="${empty stockFaibleRows}">
							<p class="small text-muted p-3 mb-0">Aucun produit en stock faible.</p>
						</c:when>
						<c:otherwise>
							<div class="table-responsive">
								<table class="table table-sm table-striped align-middle mb-0">
									<thead class="table-light">
										<tr>
											<th>Produit</th>
											<th>Stock (doses)</th>
											<th></th>
										</tr>
									</thead>
									<tbody>
										<c:forEach items="${stockFaibleRows}" var="row">
											<tr>
												<td class="fw-semibold"><c:out value="${row.nom}" /></td>
												<td><span class="badge bg-danger"><c:out value="${row.quantiteTotale}" /></span></td>
												<td>
													<a class="btn btn-sm btn-primary" href="${ctx}/infirmier/stock-vaccins?edit=${row.typeVaccinId}#modal-modifier-type-vaccin">Modifier</a>
												</td>
											</tr>
										</c:forEach>
									</tbody>
								</table>
							</div>
						</c:otherwise>
					</c:choose>
				</div>
			</div>
		</div>
	</div>

	<div class="modal fade" id="modalRappelsVaccinationAVenir" tabindex="-1" aria-labelledby="modalRappelsVaccinationAvTitle" aria-hidden="true">
		<div class="modal-dialog modal-dialog-scrollable modal-xl modal-dialog-centered">
			<div class="modal-content">
				<div class="modal-header">
					<h5 class="modal-title" id="modalRappelsVaccinationAvTitle">Rappels vaccination à venir</h5>
					<button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Fermer"></button>
				</div>
				<div class="modal-body p-0">
					<c:choose>
						<c:when test="${empty rappelsVaccinationAVenirRows}">
							<p class="small text-muted p-3 mb-0">Aucun rappel à venir (date prévue avant aujourd’hui exclus).</p>
						</c:when>
						<c:otherwise>
							<div class="table-responsive">
								<table class="table table-sm table-striped align-middle mb-0">
									<thead class="table-light">
										<tr>
											<th>Date prévue</th>
											<th>Type vaccin</th>
											<th>Classes</th>
											<th>Remarque</th>
											<th></th>
										</tr>
									</thead>
									<tbody>
										<c:forEach items="${rappelsVaccinationAVenirRows}" var="row">
											<tr>
												<td class="fw-semibold"><c:out value="${row.datePrevue}" /></td>
												<td><c:out value="${row.typeVaccinNom}" /></td>
												<td><c:out value="${row.classesResume}" /></td>
												<td class="small text-muted"><c:out value="${row.remarque}" /></td>
												<td>
													<a class="btn btn-sm btn-outline-info"
													   href="${ctx}/infirmier/rappels-vaccination#modal-detail-rappel-${row.id}">Détails</a>
												</td>
											</tr>
										</c:forEach>
									</tbody>
								</table>
							</div>
						</c:otherwise>
					</c:choose>
				</div>
			</div>
		</div>
	</div>
</div>

<%@ include file="../layout/app-infirmier-close.jsp" %>
<%@ include file="../layout/app-common-scripts.jsp" %>
</body>
</html>
