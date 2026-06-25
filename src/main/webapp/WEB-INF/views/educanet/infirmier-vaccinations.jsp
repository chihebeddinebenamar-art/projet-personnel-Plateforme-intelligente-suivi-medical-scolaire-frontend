<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="../layout/app-infirmier-open.jsp" %>
<c:set var="ctx" value="${pageContext.request.contextPath}" />
<c:set var="qbase" value="${ctx}/infirmier/vaccinations?niveauId=${param.niveauId}&amp;classeId=${param.classeId}&amp;typeVaccinId=${param.typeVaccinId}&amp;q=${param.q}&amp;numeroLot=${param.numeroLot}" />

<div class="w-100 py-3">
	<div class="d-flex justify-content-between mb-3 flex-wrap gap-2">
		<h1 class="h3 mb-0">${pageTitle}</h1>
		<a class="btn btn-educanet-add" href="${qbase}#modal-nouvelle-vaccination">Nouvelle vaccination</a>
	</div>

	<form method="get" action="${ctx}/infirmier/vaccinations" class="row g-2 mb-3 border rounded p-3 bg-white">
		<div class="col-xl-2 col-md-4">
			<label class="form-label small">Niveau</label>
			<select class="form-select form-select-sm" name="niveauId">
				<option value="">Tous</option>
				<c:forEach items="${niveaux}" var="n">
					<option value="${n.id}" <c:if test="${param.niveauId == n.id}">selected="selected"</c:if>>${n.nom}</option>
				</c:forEach>
			</select>
		</div>
		<div class="col-xl-2 col-md-4">
			<label class="form-label small">Classe</label>
			<select class="form-select form-select-sm" name="classeId">
				<option value="">Toutes</option>
				<c:forEach items="${classes}" var="c">
					<option value="${c.id}" <c:if test="${param.classeId == c.id}">selected="selected"</c:if>>${c.nom}</option>
				</c:forEach>
			</select>
		</div>
		<div class="col-xl-2 col-md-4">
			<label class="form-label small">Type vaccin</label>
			<select class="form-select form-select-sm" name="typeVaccinId">
				<option value="">Tous</option>
				<c:forEach items="${typesVaccins}" var="tv">
					<option value="${tv.id}" <c:if test="${param.typeVaccinId == tv.id}">selected="selected"</c:if>>${tv.nom}</option>
				</c:forEach>
			</select>
		</div>
		<div class="col-xl-3 col-md-6">
			<label class="form-label small">Recherche</label>
			<input class="form-control form-control-sm" name="q" value="${param.q}" placeholder="nom, prénom…"/>
		</div>
		<div class="col-xl-2 col-md-4">
			<label class="form-label small">N° lot</label>
			<input class="form-control form-control-sm" name="numeroLot" value="${param.numeroLot}"/>
		</div>
		<div class="col-xl-1 col-md-4 align-self-end">
			<button class="btn btn-sm btn-primary w-100" type="submit">Rechercher</button>
		</div>
	</form>

	<div class="table-responsive shadow-sm rounded bg-white">
		<table class="table table-striped table-sm mb-0 align-middle">
			<thead class="table-light">
				<tr>
					<th>Date prévue</th>
					<th>Date vaccination</th>
					<th>Niveau</th>
					<th>Classe</th>
					<th>Élève</th>
					<th>Type</th>
					<th>Statut</th>
					<th>N° lot</th>
					<th></th>
				</tr>
			</thead>
			<tbody>
				<c:forEach items="${vaccinations}" var="v">
					<tr>
						<td>${v.datePrevue}</td>
						<td>${v.dateVaccination}</td>
						<td>${v.niveauNom}</td>
						<td>${v.classeNom}</td>
						<td>${v.eleveNomComplet}</td>
						<td>${v.typeVaccinNom}</td>
						<td>
							<c:choose>
								<c:when test="${v.status == 'VACCINE'}">Vacciné</c:when>
								<c:when test="${v.status == 'EN_ATTENTE'}">En attente</c:when>
								<c:when test="${v.status == 'MANQUANT'}">En attente</c:when>
								<c:otherwise><c:out value="${v.status}"/></c:otherwise>
							</c:choose>
						</td>
						<td>${v.numeroLot}</td>
						<td class="text-nowrap">
							<a class="btn btn-sm btn-outline-info" href="${qbase}#modal-detail-vaccination-${v.id}">Détails</a>
							<a class="btn btn-sm btn-outline-primary" href="${ctx}/infirmier/vaccinations?edit=${v.id}&amp;niveauId=${param.niveauId}&amp;classeId=${param.classeId}&amp;typeVaccinId=${param.typeVaccinId}&amp;q=${param.q}&amp;numeroLot=${param.numeroLot}#modal-modifier-vaccination">Modifier</a>
							<a class="btn btn-sm btn-outline-danger" href="${qbase}#modal-supprimer-vaccination-${v.id}">Supprimer</a>
						</td>
					</tr>
				</c:forEach>
			</tbody>
		</table>
	</div>
</div>

<c:if test="${not empty successMessage}">
	<div id="modal-retour-vaccination-success" class="educanet-modal educanet-modal--visible" role="dialog" aria-modal="true" aria-labelledby="titre-modal-retour-vaccination-success">
		<a href="${qbase}" class="educanet-modal__scrim" aria-label="Fermer la fenêtre"></a>
		<div class="educanet-modal__panel bg-white" style="max-width:min(30rem,95vw);">
			<a href="${qbase}" class="educanet-modal__close" aria-label="Fermer">&times;</a>
			<div class="card border-0 mb-0">
				<div class="card-body p-4 text-center">
					<img src="${ctx}/resources/img/valider.webp" alt="Validé" style="width:72px;height:72px;object-fit:contain;" />
					<h2 id="titre-modal-retour-vaccination-success" class="h4 mb-2">Succès</h2>
					<p class="text-muted mb-4">${successMessage}</p>
					<div class="d-flex justify-content-center gap-2 flex-wrap">
						<a class="btn btn-primary px-4" href="${qbase}">OK</a>
					</div>
				</div>
			</div>
		</div>
	</div>
</c:if>
<c:if test="${not empty errorMessage}">
	<div id="modal-retour-vaccination-error" class="educanet-modal educanet-modal--visible" role="dialog" aria-modal="true" aria-labelledby="titre-modal-retour-vaccination-error">
		<a href="${qbase}" class="educanet-modal__scrim" aria-label="Fermer la fenêtre"></a>
		<div class="educanet-modal__panel bg-white" style="max-width:min(30rem,95vw);">
			<a href="${qbase}" class="educanet-modal__close" aria-label="Fermer">&times;</a>
			<div class="card border-0 mb-0">
				<div class="card-body p-4 text-center">
					<img src="${ctx}/resources/img/pasvalide.webp" alt="Pas validé" style="width:72px;height:72px;object-fit:contain;" />
					<h2 id="titre-modal-retour-vaccination-error" class="h4 mb-2">Attention</h2>
					<p class="text-muted mb-4">${errorMessage}</p>
					<div class="d-flex justify-content-center gap-2 flex-wrap">
						<a class="btn btn-primary px-4" href="${qbase}">OK</a>
					</div>
				</div>
			</div>
		</div>
	</div>
</c:if>

<c:forEach items="${vaccinations}" var="v">
	<div id="modal-detail-vaccination-${v.id}" class="educanet-modal" role="dialog" aria-modal="true" aria-labelledby="titre-modal-detail-vaccination-${v.id}">
		<a href="${qbase}" class="educanet-modal__scrim" aria-label="Fermer la fenêtre"></a>
		<div class="educanet-modal__panel bg-white" style="max-width:min(46rem,95vw);">
			<a href="${qbase}" class="educanet-modal__close" aria-label="Fermer">&times;</a>
			<div class="card border-0 mb-0">
				<div class="card-header border-0 pb-0 pt-3 px-3">
					<h2 id="titre-modal-detail-vaccination-${v.id}" class="h5 mb-0 pe-4">Détails de la vaccination</h2>
					<p class="small text-muted mb-0 mt-1">Informations de l'enregistrement sélectionné.</p>
				</div>
				<div class="card-body pt-3">
					<div class="row g-3">
						<div class="col-md-4"><label class="form-label text-muted mb-1">Date prévue</label><div class="fw-semibold"><c:out value="${v.datePrevue}" /></div></div>
						<div class="col-md-4"><label class="form-label text-muted mb-1">Date vaccination</label><div class="fw-semibold"><c:out value="${v.dateVaccination}" /></div></div>
						<div class="col-md-4"><label class="form-label text-muted mb-1">Statut</label><div class="fw-semibold"><c:out value="${v.status}" /></div></div>
						<div class="col-md-4"><label class="form-label text-muted mb-1">Élève</label><div><c:out value="${v.eleveNomComplet}" /></div></div>
						<div class="col-md-4"><label class="form-label text-muted mb-1">Classe</label><div><c:out value="${v.classeNom}" /></div></div>
						<div class="col-md-4"><label class="form-label text-muted mb-1">Niveau</label><div><c:out value="${v.niveauNom}" /></div></div>
						<div class="col-md-6"><label class="form-label text-muted mb-1">Type vaccin</label><div><c:out value="${v.typeVaccinNom}" /></div></div>
						<div class="col-md-6"><label class="form-label text-muted mb-1">Numéro lot</label><div><c:out value="${v.numeroLot}" /></div></div>
					</div>
					<div class="d-flex justify-content-end gap-2 flex-wrap pt-4">
						<a class="btn btn-outline-secondary" href="${qbase}">Fermer</a>
						<a class="btn btn-primary" href="${ctx}/infirmier/vaccinations?edit=${v.id}&amp;niveauId=${param.niveauId}&amp;classeId=${param.classeId}&amp;typeVaccinId=${param.typeVaccinId}&amp;q=${param.q}&amp;numeroLot=${param.numeroLot}#modal-modifier-vaccination">Modifier</a>
					</div>
				</div>
			</div>
		</div>
	</div>
</c:forEach>

<c:forEach items="${vaccinations}" var="v">
	<div id="modal-supprimer-vaccination-${v.id}" class="educanet-modal" role="dialog" aria-modal="true" aria-labelledby="titre-modal-supprimer-vaccination-${v.id}">
		<a href="${qbase}" class="educanet-modal__scrim" aria-label="Fermer la fenêtre"></a>
		<div class="educanet-modal__panel bg-white" style="max-width:min(34rem,95vw);">
			<a href="${qbase}" class="educanet-modal__close" aria-label="Fermer">&times;</a>
			<div class="card border-0 mb-0">
				<div class="card-body p-4">
					<h2 id="titre-modal-supprimer-vaccination-${v.id}" class="h5 mb-2">Confirmer la suppression</h2>
					<p class="text-muted mb-4">Voulez-vous vraiment supprimer cette vaccination ?</p>
					<div class="d-flex justify-content-end gap-2 flex-wrap">
						<a class="btn btn-outline-secondary" href="${qbase}">Annuler</a>
						<form method="post" action="${ctx}/infirmier/vaccinations/delete" class="d-inline">
							<input type="hidden" name="id" value="${v.id}"/>
							<button class="btn btn-danger" type="submit">Supprimer</button>
						</form>
					</div>
				</div>
			</div>
		</div>
	</div>
</c:forEach>

<div id="modal-modifier-vaccination" class="educanet-modal" role="dialog" aria-modal="true" aria-labelledby="titre-modal-modifier-vaccination">
	<a href="${qbase}" class="educanet-modal__scrim" aria-label="Fermer la fenêtre"></a>
	<div class="educanet-modal__panel bg-white">
		<a href="${qbase}" class="educanet-modal__close" aria-label="Fermer">&times;</a>
		<div class="card border-0 mb-0">
			<div class="card-header border-0 pb-0 pt-3 px-3">
				<h2 id="titre-modal-modifier-vaccination" class="h5 mb-0 pe-4">Modifier une vaccination</h2>
				<p class="small text-muted mb-0 mt-1">Mettez a jour les informations de vaccination.</p>
			</div>
			<div class="card-body pt-3">
				<c:choose>
					<c:when test="${not empty vaccinationEditId}">
						<form method="post" action="${ctx}/infirmier/vaccinations/update" class="row g-3">
							<input type="hidden" name="id" value="${vaccinationEditId}"/>
							<input type="hidden" name="eleveId" value="${vaccinationForm.eleveId}"/>
							<div class="col-md-4">
								<label class="form-label">Niveau</label>
								<div class="form-control bg-light">
									<c:set var="hasNiveauLabel" value="false" />
									<c:forEach items="${niveaux}" var="n">
										<c:if test="${modalEditNiveauId == n.id}">
											<c:set var="hasNiveauLabel" value="true" />
											<c:out value="${n.nom}" />
										</c:if>
									</c:forEach>
									<c:if test="${hasNiveauLabel == false}">—</c:if>
								</div>
							</div>
							<div class="col-md-4">
								<label class="form-label">Classe</label>
								<div class="form-control bg-light">
									<c:set var="hasClasseLabel" value="false" />
									<c:forEach items="${classesEditModal}" var="c">
										<c:if test="${modalEditClasseId == c.id}">
											<c:set var="hasClasseLabel" value="true" />
											<c:out value="${c.nom}" />
										</c:if>
									</c:forEach>
									<c:if test="${hasClasseLabel == false}">—</c:if>
								</div>
							</div>
							<div class="col-md-4">
								<label class="form-label">Type de vaccin</label>
								<select class="form-select" name="typeVaccinId" required>
									<c:forEach items="${typesVaccins}" var="tv">
										<option value="${tv.id}" <c:if test="${vaccinationForm.typeVaccinId == tv.id}">selected="selected"</c:if>>${tv.nom}</option>
									</c:forEach>
								</select>
							</div>
							<div class="col-12">
								<label class="form-label">Élève</label>
								<div class="form-control bg-light">
									<c:set var="hasEleveLabel" value="false" />
									<c:forEach items="${elevesEditModal}" var="e">
										<c:if test="${vaccinationForm.eleveId == e.id}">
											<c:set var="hasEleveLabel" value="true" />
											<c:out value="${e.nom} ${e.prenom} — ${e.classeNom}" />
										</c:if>
									</c:forEach>
									<c:if test="${hasEleveLabel == false}">Élève non trouvé</c:if>
								</div>
							</div>
							<div class="col-md-4">
								<label class="form-label">N° lot</label>
								<input id="edit-numero-lot" class="form-control" name="numeroLot" value="${vaccinationForm.numeroLot}" data-original="${vaccinationForm.numeroLot}" />
								<div id="edit-numero-lot-feedback" class="invalid-feedback">Ce numéro de lot existe déjà, il faut changer.</div>
							</div>
							<div class="col-md-4">
								<label class="form-label">Statut</label>
								<select class="form-select" name="status">
									<option value="VACCINE" <c:if test="${vaccinationForm.status == 'VACCINE'}">selected="selected"</c:if>>Vacciné</option>
									<option value="EN_ATTENTE" <c:if test="${vaccinationForm.status == 'EN_ATTENTE' or vaccinationForm.status == 'MANQUANT'}">selected="selected"</c:if>>En attente</option>
								</select>
							</div>
							<div class="col-md-4">
								<label class="form-label">Date prevue</label>
								<input type="date" class="form-control" name="datePrevue" value="${vaccinationForm.datePrevue}" />
							</div>
							<div class="col-md-4">
								<label class="form-label">Date vaccination</label>
								<input type="date" class="form-control" name="dateVaccination" value="${vaccinationForm.dateVaccination}" />
								<div class="form-text">Optionnelle si le statut est « En attente ». Obligatoire si « Vacciné ».</div>
							</div>
							<div class="col-12 d-flex gap-2 justify-content-end flex-wrap pt-2">
								<a class="btn btn-outline-secondary" href="${qbase}">Annuler</a>
								<button class="btn btn-primary" type="submit">Enregistrer</button>
							</div>
						</form>
					</c:when>
					<c:otherwise>
						<p class="text-muted small mb-0">Choisissez d'abord une vaccination a modifier depuis le tableau.</p>
					</c:otherwise>
				</c:choose>
			</div>
		</div>
	</div>
</div>

<div id="modal-nouvelle-vaccination" class="educanet-modal" role="dialog" aria-modal="true" aria-labelledby="titre-modal-vaccination">
	<a href="${qbase}" class="educanet-modal__scrim" aria-label="Fermer la fenêtre"></a>
	<div class="educanet-modal__panel bg-white">
		<a href="${qbase}" class="educanet-modal__close" aria-label="Fermer">&times;</a>
		<div class="card border-0 mb-0">
			<div class="card-header border-0 pb-0 pt-3 px-3">
				<h2 id="titre-modal-vaccination" class="h5 mb-0 pe-4">Nouvelle vaccination</h2>
				<p class="small text-muted mb-0 mt-1">Renseignez l'élève, le type et les dates.</p>
			</div>
			<div class="card-body pt-3">
				<form method="post" action="${ctx}/infirmier/vaccinations/create" class="row g-3">
					<input type="hidden" name="addNiveauId" value="${modalNiveauId}" />
					<input type="hidden" name="addClasseId" value="${modalClasseId}" />
					<input type="hidden" name="eleveId" value="${modalAddEleveId}" />
					<div class="col-md-4">
						<label class="form-label" for="ajout-niveau-id">Niveau</label>
						<select id="ajout-niveau-id" class="form-select" name="addNiveauId" form="vaccination-modal-filtres" required onchange="this.form.requestSubmit()">
							<option value="">—</option>
							<c:forEach items="${niveaux}" var="n">
								<option value="${n.id}" <c:if test="${modalNiveauId == n.id}">selected="selected"</c:if>>${n.nom}</option>
							</c:forEach>
						</select>
					</div>
					<div class="col-md-4">
						<label class="form-label" for="ajout-classe-id">Classe</label>
						<select id="ajout-classe-id" class="form-select" name="addClasseId" form="vaccination-modal-filtres" <c:if test="${empty modalNiveauId}">disabled="disabled"</c:if> onchange="this.form.requestSubmit()">
							<option value="" <c:if test="${empty modalClasseId}">selected="selected"</c:if>>Choisir une classe</option>
							<c:forEach items="${classesModal}" var="c">
								<option value="${c.id}" <c:if test="${modalClasseId == c.id}">selected="selected"</c:if>>${c.nom}</option>
							</c:forEach>
						</select>
					</div>
					<div class="col-md-6">
						<label class="form-label">Type de vaccin</label>
						<select id="ajout-type-vaccin-id" class="form-select" name="addTypeVaccinId" form="vaccination-modal-filtres" required onchange="this.form.requestSubmit()">
							<c:forEach items="${typesVaccins}" var="tv">
								<option value="${tv.id}" <c:if test="${modalTypeVaccinId == tv.id}">selected="selected"</c:if>>${tv.nom}</option>
							</c:forEach>
						</select>
					</div>
					<input type="hidden" name="typeVaccinId" value="${modalTypeVaccinId}" />
					<div class="col-12">
						<label class="form-label" for="ajout-eleve-id">Élève</label>
						<select id="ajout-eleve-id" class="form-select" name="addEleveId" form="vaccination-modal-filtres" onchange="this.form.requestSubmit()" <c:if test="${empty modalClasseId or empty elevesModal}">disabled="disabled"</c:if>>
							<option value="">Choisir un élève</option>
							<c:forEach items="${elevesModal}" var="e">
								<option value="${e.id}" <c:if test="${modalAddEleveId == e.id}">selected="selected"</c:if> <c:if test="${modalVaccinatedEleveIds.contains(e.id)}">disabled="disabled"</c:if>>
									<c:out value="${e.nom} ${e.prenom} — ${e.classeNom}"/>
									<c:if test="${modalVaccinatedEleveIds.contains(e.id)}"> (déjà vacciné)</c:if>
								</option>
							</c:forEach>
						</select>
						<c:if test="${not empty modalAddEleveAllergies or not empty modalAddEleveMaladiesChroniques}">
							<div class="alert alert-warning small mt-2 mb-0">
								<div class="fw-semibold mb-1">Remarque — antécédents de l'élève</div>
								<c:if test="${not empty modalAddEleveAllergies}">
									<div class="mb-0"><strong>Allergies :</strong>
										<c:forEach items="${modalAddEleveAllergies}" var="a" varStatus="st">
											<c:out value="${a.libelle}"/><c:if test="${not empty a.details}"> (<c:out value="${a.details}"/>)</c:if><c:if test="${!st.last}"> ; </c:if>
										</c:forEach>
									</div>
								</c:if>
								<c:if test="${not empty modalAddEleveMaladiesChroniques}">
									<div class="mb-0 mt-1"><strong>Maladies chroniques :</strong>
										<c:forEach items="${modalAddEleveMaladiesChroniques}" var="m" varStatus="st">
											<c:out value="${m.libelle}"/><c:if test="${not empty m.details}"> (<c:out value="${m.details}"/>)</c:if><c:if test="${!st.last}"> ; </c:if>
										</c:forEach>
									</div>
								</c:if>
							</div>
						</c:if>
						<c:if test="${empty modalClasseId}">
							<p class="text-muted small mb-0 mt-1">Choisissez d'abord un niveau puis une classe.</p>
						</c:if>
						<c:if test="${not empty modalClasseId and empty elevesModal}">
							<p class="text-muted small mb-0 mt-1">Aucun élève disponible pour cette classe et ce type de vaccin.</p>
						</c:if>
					</div>
					
					<div class="col-md-4">
						<label class="form-label">Date prévue</label>
						<input type="date" class="form-control" name="addDatePrevue" form="vaccination-modal-filtres" value="${modalAddDatePrevue}" onchange="this.form.requestSubmit()" />
						<input type="hidden" name="datePrevue" value="${modalAddDatePrevue}" />
					</div>
					<div class="col-md-4">
						<label class="form-label">Date vaccination</label>
						<input type="date" class="form-control" name="dateVaccination" />
						
					</div>
					<div class="col-md-4">
						<label class="form-label">Statut</label>
						<select class="form-select" name="status">
							<option value="VACCINE" selected="selected">Vacciné</option>
							<option value="EN_ATTENTE">En attente</option>
						</select>
					</div>
					<div class="col-md-4">
						<label class="form-label">N° lot</label>
						<input id="create-numero-lot" class="form-control" name="numeroLot" value="${modalAddNumeroLot}" />
						<div id="create-numero-lot-feedback" class="invalid-feedback">Ce numéro de lot existe déjà, il faut changer.</div>
					</div>
					<div class="col-12 d-flex gap-2 justify-content-end flex-wrap pt-2">
						<a class="btn btn-outline-secondary" href="${qbase}">Annuler</a>
						<button class="btn btn-primary" type="submit" <c:if test="${empty modalClasseId or empty elevesModal}">disabled="disabled"</c:if>>Enregistrer</button>
					</div>
				</form>
				<form id="vaccination-modal-filtres" method="get" action="${ctx}/infirmier/vaccinations#modal-nouvelle-vaccination" class="d-none">
					<input type="hidden" name="niveauId" value="${param.niveauId}" />
					<input type="hidden" name="classeId" value="${param.classeId}" />
					<input type="hidden" name="typeVaccinId" value="${param.typeVaccinId}" />
					<input type="hidden" name="q" value="${param.q}" />
					<input type="hidden" name="numeroLot" value="${param.numeroLot}" />
					<input type="hidden" name="addDatePrevue" value="${modalAddDatePrevue}" />
					<input type="hidden" name="addEleveId" value="${modalAddEleveId}" />
					<input type="hidden" name="addNumeroLot" value="${modalAddNumeroLot}" />
				</form>
			</div>
		</div>
	</div>
</div>

<%@ include file="../layout/app-infirmier-close.jsp" %>
<%@ include file="../layout/app-common-scripts.jsp" %>
<script>
	(function() {
		const csvLots = "${vaccinationExistingLotsCsv}";
		const existingLots = new Set(
			csvLots
				.split(",")
				.map(v => v.trim().toLowerCase())
				.filter(v => v.length > 0)
		);

		function validateNumeroLotInput(input) {
			if (!input) return true;
			const value = (input.value || "").trim().toLowerCase();
			const originalValue = (input.getAttribute("data-original") || "").trim().toLowerCase();
			const isDuplicate = value.length > 0 && value !== originalValue && existingLots.has(value);
			if (isDuplicate) {
				input.classList.add("is-invalid");
			} else {
				input.classList.remove("is-invalid");
			}
			return !isDuplicate;
		}

		function bindValidation(inputId) {
			const input = document.getElementById(inputId);
			if (!input) return;
			const form = input.closest("form");
			input.addEventListener("input", function() {
				validateNumeroLotInput(input);
			});
			if (!form) return;
			form.addEventListener("submit", function(e) {
				if (!validateNumeroLotInput(input)) {
					e.preventDefault();
					input.focus();
				}
			});
		}

		bindValidation("create-numero-lot");
		bindValidation("edit-numero-lot");
	})();
</script>
</body>
</html>
