<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="layout/app-admin-open.jsp" %>
<c:set var="ctx" value="${pageContext.request.contextPath}" />
<c:set var="qbase" value="${ctx}/gestion-eleves/carnet?eleveId=${param.eleveId}&amp;niveauId=${param.niveauId}&amp;classeId=${param.classeId}&amp;q=${param.q}" />
<c:set var="retourListe" value="${ctx}/gestion-eleves?niveauId=${param.niveauId}&amp;classeId=${param.classeId}&amp;q=${param.q}" />

<div class="container py-4">
	<div class="d-flex justify-content-between align-items-start flex-wrap gap-2 mb-3">
		<div>
			<h1 class="h3 mb-0">${pageTitle}</h1>
			<p class="text-muted small mb-0">${fiche.eleve.nom} ${fiche.eleve.prenom} — ${fiche.eleve.classeNom} / ${fiche.eleve.niveauNom}</p>
		</div>
		<a class="btn btn-outline-secondary" href="${retourListe}">Retour à la liste</a>
	</div>

	<c:if test="${not empty successMessage}">
		<div class="alert alert-success">${successMessage}</div>
	</c:if>
	<c:if test="${not empty errorMessage}">
		<div class="alert alert-danger">${errorMessage}</div>
	</c:if>

	<div class="card border-0 shadow-sm">
		<div class="card-body">
			<div class="small text-muted mb-3">
				Matricule : ${fiche.eleve.matricule}
				<c:if test="${not empty fiche.eleve.numeroParent}"> — Parent : ${fiche.eleve.numeroParent}</c:if>
			</div>

			<c:set var="carnetTab" value="${empty param.tab ? 'vaccinations' : param.tab}" />

			<ul class="nav nav-tabs mb-3">
				<li class="nav-item">
					<a class="nav-link<c:if test="${carnetTab == 'vaccinations'}"> active</c:if>"
					   href="${qbase}&amp;tab=vaccinations">Vaccinations effectuées</a>
				</li>
				<li class="nav-item">
					<a class="nav-link<c:if test="${carnetTab == 'consultations'}"> active</c:if>"
					   href="${qbase}&amp;tab=consultations">Consultations</a>
				</li>
				<li class="nav-item">
					<a class="nav-link<c:if test="${carnetTab == 'accidents'}"> active</c:if>"
					   href="${qbase}&amp;tab=accidents">Émergences scolaires / accidents</a>
				</li>
				<li class="nav-item">
					<a class="nav-link<c:if test="${carnetTab == 'maladies'}"> active</c:if>"
					   href="${qbase}&amp;tab=maladies">Maladies / Allergies</a>
				</li>
				<li class="nav-item">
					<a class="nav-link<c:if test="${carnetTab == 'carnet'}"> active</c:if>"
					   href="${qbase}&amp;tab=carnet">Carnet numérique</a>
				</li>
			</ul>

			<div class="card shadow-sm border-0 bg-light">
				<div class="card-body">
					<c:if test="${carnetTab == 'vaccinations'}">
						<h2 class="h6 mb-3">Vaccinations effectuées</h2>
						<c:choose>
							<c:when test="${not empty fiche.vaccinations}">
								<div class="table-responsive">
									<table class="table table-sm table-striped mb-0 small">
										<thead class="table-light">
											<tr>
												<th>Date vaccination</th>
												<th>Date prévue</th>
												<th>Type</th>
												<th>Dose</th>
												<th>N° lot</th>
											</tr>
										</thead>
										<tbody>
											<c:forEach items="${fiche.vaccinations}" var="v">
												<tr>
													<td>${v.dateVaccination}</td>
													<td>${v.datePrevue}</td>
													<td><c:out value="${v.typeVaccinNom}"/></td>
													<td>${v.dose}</td>
													<td><c:out value="${v.numeroLot}"/></td>
												</tr>
											</c:forEach>
										</tbody>
									</table>
								</div>
							</c:when>
							<c:otherwise>
								<p class="text-muted small mb-0">Aucune vaccination enregistrée pour cet élève.</p>
							</c:otherwise>
						</c:choose>
					</c:if>

					<c:if test="${carnetTab == 'consultations'}">
						<h2 class="h6 mb-3">Consultations</h2>
						<c:choose>
							<c:when test="${not empty fiche.consultations}">
								<div class="table-responsive">
									<table class="table table-sm table-striped mb-0 small">
										<thead class="table-light">
											<tr>
												<th>Date</th>
												<th>Temp.</th>
												<th>Signes</th>
												<th>Rapport</th>
												<th>Traitement</th>
												<th>Prochaine</th>
											</tr>
										</thead>
										<tbody>
											<c:forEach items="${fiche.consultations}" var="co">
												<tr>
													<td>${co.dateConsultation}</td>
													<td><c:if test="${not empty co.temperature}">${co.temperature} °C</c:if></td>
													<td>
														<c:if test="${co.vomissement}">Vomissement </c:if>
														<c:if test="${co.diarrhee}">Diarrhée</c:if>
														<c:if test="${!co.vomissement and !co.diarrhee}">—</c:if>
													</td>
													<td><c:out value="${co.rapport}"/></td>
													<td><c:out value="${co.traitement}"/></td>
													<td>${co.prochaineConsultation}</td>
												</tr>
											</c:forEach>
										</tbody>
									</table>
								</div>
							</c:when>
							<c:otherwise>
								<p class="text-muted small mb-0">Aucune consultation enregistrée.</p>
							</c:otherwise>
						</c:choose>
					</c:if>

					<c:if test="${carnetTab == 'accidents'}">
						<h2 class="h6 mb-3">Émergences scolaires / accidents</h2>
						<c:choose>
							<c:when test="${not empty fiche.accidents}">
								<div class="table-responsive">
									<table class="table table-sm table-striped mb-0 small">
										<thead class="table-light">
											<tr>
												<th>Date</th>
												<th>Description</th>
												<th>Diagnostic</th>
												<th>Traitement</th>
												<th>État</th>
											</tr>
										</thead>
										<tbody>
											<c:forEach items="${fiche.accidents}" var="a">
												<tr>
													<td>${a.dateAccident}</td>
													<td><c:out value="${a.description}"/></td>
													<td><c:out value="${a.diagnostic}"/></td>
													<td><c:out value="${a.traitement}"/></td>
													<td><c:out value="${a.etat}"/></td>
												</tr>
											</c:forEach>
										</tbody>
									</table>
								</div>
							</c:when>
							<c:otherwise>
								<p class="text-muted small mb-0">Aucun accident ou émergence enregistré.</p>
							</c:otherwise>
						</c:choose>
					</c:if>

					<c:if test="${carnetTab == 'maladies'}">
						<h2 class="h6 mb-3">Maladies / Allergies</h2>
						<c:choose>
							<c:when test="${not empty maladieEditId}">
								<form method="post" action="${ctx}/gestion-eleves/carnet/maladie/update" class="row g-2 mb-3">
									<input type="hidden" name="eleveId" value="${param.eleveId}" />
									<input type="hidden" name="id" value="${maladieEditId}" />
									<input type="hidden" name="niveauId" value="${param.niveauId}" />
									<input type="hidden" name="classeId" value="${param.classeId}" />
									<input type="hidden" name="q" value="${param.q}" />
									<div class="col-md-4">
										<select class="form-select form-select-sm" name="type">
											<option value="ALLERGIE" <c:if test="${maladieForm.type == 'ALLERGIE'}">selected="selected"</c:if>>Allergie</option>
											<option value="MALADIE_CHRONIQUE" <c:if test="${maladieForm.type == 'MALADIE_CHRONIQUE'}">selected="selected"</c:if>>Maladie chronique</option>
										</select>
									</div>
									<div class="col-md-4">
										<input class="form-control form-control-sm" name="libelle" value="${maladieForm.libelle}" placeholder="Libellé" />
									</div>
									<div class="col-md-4">
										<input class="form-control form-control-sm" name="details" value="${maladieForm.details}" placeholder="Détails" />
									</div>
									<div class="col-12">
										<button class="btn btn-sm btn-primary" type="submit">Modifier</button>
										<a class="btn btn-sm btn-outline-secondary" href="${qbase}&amp;tab=maladies">Annuler</a>
									</div>
								</form>
							</c:when>
							<c:otherwise>
								<form method="post" action="${ctx}/gestion-eleves/carnet/maladie" class="row g-2 mb-3">
									<input type="hidden" name="eleveId" value="${param.eleveId}" />
									<input type="hidden" name="niveauId" value="${param.niveauId}" />
									<input type="hidden" name="classeId" value="${param.classeId}" />
									<input type="hidden" name="q" value="${param.q}" />
									<div class="col-md-4">
										<select class="form-select form-select-sm" name="type">
											<option value="ALLERGIE">Allergie</option>
											<option value="MALADIE_CHRONIQUE">Maladie chronique</option>
										</select>
									</div>
									<div class="col-md-4">
										<input class="form-control form-control-sm" name="libelle" placeholder="Libellé" />
									</div>
									<div class="col-md-4">
										<input class="form-control form-control-sm" name="details" placeholder="Détails" />
									</div>
									<div class="col-12">
										<button class="btn btn-sm btn-success" type="submit">Ajouter</button>
									</div>
								</form>
							</c:otherwise>
						</c:choose>

						<ul class="list-group list-group-flush small">
							<c:forEach items="${fiche.maladies}" var="m">
								<li class="list-group-item d-flex justify-content-between">
									<div>
										<strong>${m.type}</strong> - ${m.libelle}<br/>
										<span class="text-muted">${m.details}</span>
									</div>
									<div>
										<a class="btn btn-sm btn-outline-primary"
										   href="${qbase}&amp;tab=maladies&amp;editMaladieId=${m.id}">Modifier</a>
										<form method="post" action="${ctx}/gestion-eleves/carnet/maladie/delete" class="d-inline js-confirm-delete" data-confirm-message="Confirmer la suppression de cette entree ?">
											<input type="hidden" name="eleveId" value="${param.eleveId}" />
											<input type="hidden" name="id" value="${m.id}" />
											<input type="hidden" name="niveauId" value="${param.niveauId}" />
											<input type="hidden" name="classeId" value="${param.classeId}" />
											<input type="hidden" name="q" value="${param.q}" />
											<button class="btn btn-sm btn-outline-danger" type="submit">Supprimer</button>
										</form>
									</div>
								</li>
							</c:forEach>
						</ul>
					</c:if>

					<c:if test="${carnetTab == 'carnet'}">
						<h2 class="h6 mb-3">Carnet numérique</h2>
						<c:choose>
							<c:when test="${not empty fiche.carnetNumeriquePhotoIds}">
								<div class="d-flex flex-wrap gap-3 mb-2">
									<c:forEach items="${fiche.carnetNumeriquePhotoIds}" var="pid">
										<div class="text-center border rounded p-2 bg-light" style="max-width: 340px;">
											<img src="${ctx}${carnetImageUrl}?photoId=${pid}" class="img-fluid border rounded" style="max-height:320px; object-fit:contain;" alt="Carnet numérique" />
											<form method="post" action="${ctx}/gestion-eleves/carnet/carnet-photo-delete" class="mt-2">
												<input type="hidden" name="eleveId" value="${param.eleveId}" />
												<input type="hidden" name="niveauId" value="${param.niveauId}" />
												<input type="hidden" name="classeId" value="${param.classeId}" />
												<input type="hidden" name="q" value="${param.q}" />
												<input type="hidden" name="photoId" value="${pid}" />
												<button type="submit" class="btn btn-sm btn-outline-danger">Supprimer cette photo</button>
											</form>
										</div>
									</c:forEach>
								</div>
							</c:when>
							<c:when test="${fiche.carnetNumeriquePresent}">
								<img src="${ctx}${carnetImageUrl}" class="img-fluid border rounded mb-2" style="max-height:320px;" alt="Carnet numérique" />
							</c:when>
							<c:when test="${!fiche.carnetNumeriquePresent}">
								<p class="text-muted">Aucune image disponible</p>
							</c:when>
						</c:choose>
						<c:if test="${not empty fiche.carnetNumeriqueDescription}">
							<div class="small text-muted mb-2 border rounded p-2 bg-white">
								<strong>Description</strong><br/>
								<c:out value="${fiche.carnetNumeriqueDescription}"/>
							</div>
						</c:if>
						<form method="post" action="${ctx}/gestion-eleves/carnet/carnet-upload" enctype="multipart/form-data" class="mb-2">
							<input type="hidden" name="eleveId" value="${param.eleveId}" />
							<input type="hidden" name="niveauId" value="${param.niveauId}" />
							<input type="hidden" name="classeId" value="${param.classeId}" />
							<input type="hidden" name="q" value="${param.q}" />
							<label class="form-label small mb-0">Nouvelle(s) photo(s) (optionnel si vous modifiez seulement le texte)</label>
							<input type="file" class="form-control form-control-sm mb-2" name="file" accept="image/*" multiple="multiple" />
							<label class="form-label small mb-0">Description / remarques</label>
							<textarea class="form-control form-control-sm mb-2" name="description" rows="3" placeholder="Texte affiché avec le carnet…"><c:out value="${fiche.carnetNumeriqueDescription}"/></textarea>
							<button class="btn btn-sm btn-primary" type="submit">Enregistrer</button>
						</form>
						<c:if test="${fiche.carnetNumeriquePresent}">
							<form method="post" action="${ctx}/gestion-eleves/carnet/carnet-delete">
								<input type="hidden" name="eleveId" value="${param.eleveId}" />
								<input type="hidden" name="niveauId" value="${param.niveauId}" />
								<input type="hidden" name="classeId" value="${param.classeId}" />
								<input type="hidden" name="q" value="${param.q}" />
								<button class="btn btn-sm btn-outline-danger" type="submit">Supprimer</button>
							</form>
						</c:if>
					</c:if>
				</div>
			</div>
		</div>
	</div>
</div>

<%@ include file="layout/app-admin-close.jsp" %>
<%@ include file="layout/app-common-scripts.jsp" %>
</body>
</html>
