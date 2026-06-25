<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="../layout/app-infirmier-open.jsp" %>
<c:set var="ctx" value="${pageContext.request.contextPath}" />
<c:set var="qbase" value="${ctx}/infirmier/accidents?niveauId=${param.niveauId}&amp;classeId=${param.classeId}&amp;q=${param.q}" />

<div class="w-100 py-3">
	<div class="d-flex justify-content-between mb-3 flex-wrap gap-2">
		<h1 class="h3 mb-0">${pageTitle}</h1>
		<a class="btn btn-educanet-add" href="${qbase}#modal-nouvel-accident">Nouvelle fiche</a>
	</div>

	<form method="get" action="${ctx}/infirmier/accidents" class="row g-2 mb-3 border rounded p-3 bg-white">
		<div class="col-md-3">
			<label class="form-label small">Niveau</label>
			<select class="form-select form-select-sm" name="niveauId">
				<option value="">Tous</option>
				<c:forEach items="${niveaux}" var="n">
					<option value="${n.id}" <c:if test="${param.niveauId == n.id}">selected="selected"</c:if>>${n.nom}</option>
				</c:forEach>
			</select>
		</div>
		<div class="col-md-3">
			<label class="form-label small">Classe</label>
			<select class="form-select form-select-sm" name="classeId">
				<option value="">Toutes</option>
				<c:forEach items="${classes}" var="c">
					<option value="${c.id}" <c:if test="${param.classeId == c.id}">selected="selected"</c:if>>${c.nom}</option>
				</c:forEach>
			</select>
		</div>
		<div class="col-md-4">
			<label class="form-label small">Recherche</label>
			<input class="form-control form-control-sm" name="q" value="${param.q}"/>
		</div>
		<div class="col-md-2 align-self-end">
			<button class="btn btn-sm btn-primary w-100" type="submit">Rechercher</button>
		</div>
	</form>

	<div class="table-responsive shadow-sm rounded bg-white">
		<table class="table table-striped table-sm mb-0">
			<thead>
				<tr>
					<th>Date</th>
					<th>Élève</th>
					<th>Classe</th>
					<th>Niveau</th>
					<th>Description</th>
					<th>Diagnostic</th>
					<th>Traitement</th>
					<th>État</th>
					<th></th>
				</tr>
			</thead>
			<tbody>
				<c:forEach items="${accidents}" var="a">
					<tr>
						<td>${a.dateAccident}</td>
						<td>${a.eleveNomComplet}</td>
						<td>${a.classeNom}</td>
						<td>${a.niveauNom}</td>
						<td>${a.description}</td>
						<td>${a.diagnostic}</td>
						<td>${a.traitement}</td>
						<td>${a.etat}</td>
						<td class="text-nowrap">
							<a class="btn btn-sm btn-outline-info" href="${qbase}#modal-detail-accident-${a.id}">Détails</a>
							<a class="btn btn-sm btn-outline-primary" href="${ctx}/infirmier/accidents?edit=${a.id}&amp;niveauId=${param.niveauId}&amp;classeId=${param.classeId}&amp;q=${param.q}#modal-modifier-accident">Modifier</a>
							<a class="btn btn-sm btn-outline-danger" href="${qbase}#modal-supprimer-accident-${a.id}">Supprimer</a>
						</td>
					</tr>
				</c:forEach>
			</tbody>
		</table>
	</div>
</div>

<c:if test="${not empty successMessage}">
	<div id="modal-retour-accident-success" class="educanet-modal educanet-modal--visible" role="dialog" aria-modal="true" aria-labelledby="titre-modal-retour-accident-success">
		<a href="${qbase}" class="educanet-modal__scrim" aria-label="Fermer la fenêtre"></a>
		<div class="educanet-modal__panel bg-white" style="max-width:min(30rem,95vw);">
			<a href="${qbase}" class="educanet-modal__close" aria-label="Fermer">&times;</a>
			<div class="card border-0 mb-0">
				<div class="card-body p-4 text-center">
					<img src="${ctx}/resources/img/valider.webp" alt="Validé" style="width:72px;height:72px;object-fit:contain;" />
					<h2 id="titre-modal-retour-accident-success" class="h4 mb-2">Succès</h2>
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
	<div id="modal-retour-accident-error" class="educanet-modal educanet-modal--visible" role="dialog" aria-modal="true" aria-labelledby="titre-modal-retour-accident-error">
		<a href="${qbase}" class="educanet-modal__scrim" aria-label="Fermer la fenêtre"></a>
		<div class="educanet-modal__panel bg-white" style="max-width:min(30rem,95vw);">
			<a href="${qbase}" class="educanet-modal__close" aria-label="Fermer">&times;</a>
			<div class="card border-0 mb-0">
				<div class="card-body p-4 text-center">
					<img src="${ctx}/resources/img/pasvalide.webp" alt="Pas validé" style="width:72px;height:72px;object-fit:contain;" />
					<h2 id="titre-modal-retour-accident-error" class="h4 mb-2">Attention</h2>
					<p class="text-muted mb-4">${errorMessage}</p>
					<div class="d-flex justify-content-center gap-2 flex-wrap">
						<a class="btn btn-primary px-4" href="${qbase}">OK</a>
					</div>
				</div>
			</div>
		</div>
	</div>
</c:if>

<c:forEach items="${accidents}" var="a">
	<div id="modal-detail-accident-${a.id}" class="educanet-modal" role="dialog" aria-modal="true" aria-labelledby="titre-modal-detail-accident-${a.id}">
		<a href="${qbase}" class="educanet-modal__scrim" aria-label="Fermer la fenêtre"></a>
		<div class="educanet-modal__panel bg-white" style="max-width:min(46rem,95vw);">
			<a href="${qbase}" class="educanet-modal__close" aria-label="Fermer">&times;</a>
			<div class="card border-0 mb-0">
				<div class="card-header border-0 pb-0 pt-3 px-3">
					<h2 id="titre-modal-detail-accident-${a.id}" class="h5 mb-0 pe-4">Détails de l'émergence</h2>
					<p class="small text-muted mb-0 mt-1">Informations de l'enregistrement sélectionné.</p>
				</div>
				<div class="card-body pt-3">
					<div class="row g-3">
						<div class="col-md-4"><label class="form-label text-muted mb-1">Date</label><div class="fw-semibold"><c:out value="${a.dateAccident}" /></div></div>
						<div class="col-md-4"><label class="form-label text-muted mb-1">Élève</label><div><c:out value="${a.eleveNomComplet}" /></div></div>
						<div class="col-md-4"><label class="form-label text-muted mb-1">Classe / Niveau</label><div><c:out value="${a.classeNom}" /> - <c:out value="${a.niveauNom}" /></div></div>
						<div class="col-12"><label class="form-label text-muted mb-1">Description</label><div><c:out value="${a.description}" /></div></div>
						<div class="col-md-6"><label class="form-label text-muted mb-1">Diagnostic</label><div><c:out value="${a.diagnostic}" /></div></div>
						<div class="col-md-6"><label class="form-label text-muted mb-1">Traitement</label><div><c:out value="${a.traitement}" /></div></div>
						<div class="col-md-4"><label class="form-label text-muted mb-1">État</label><div class="fw-semibold"><c:out value="${a.etat}" /></div></div>
					</div>
					<div class="d-flex justify-content-end gap-2 flex-wrap pt-4">
						<a class="btn btn-outline-secondary" href="${qbase}">Fermer</a>
						<a class="btn btn-primary" href="${ctx}/infirmier/accidents?edit=${a.id}&amp;niveauId=${param.niveauId}&amp;classeId=${param.classeId}&amp;q=${param.q}#modal-modifier-accident">Modifier</a>
					</div>
				</div>
			</div>
		</div>
	</div>
</c:forEach>

<c:forEach items="${accidents}" var="a">
	<div id="modal-supprimer-accident-${a.id}" class="educanet-modal" role="dialog" aria-modal="true" aria-labelledby="titre-modal-supprimer-accident-${a.id}">
		<a href="${qbase}" class="educanet-modal__scrim" aria-label="Fermer la fenêtre"></a>
		<div class="educanet-modal__panel bg-white" style="max-width:min(34rem,95vw);">
			<a href="${qbase}" class="educanet-modal__close" aria-label="Fermer">&times;</a>
			<div class="card border-0 mb-0">
				<div class="card-body p-4">
					<h2 id="titre-modal-supprimer-accident-${a.id}" class="h5 mb-2">Confirmer la suppression</h2>
					<p class="text-muted mb-4">Voulez-vous vraiment supprimer cette fiche d'accident ?</p>
					<div class="d-flex justify-content-end gap-2 flex-wrap">
						<a class="btn btn-outline-secondary" href="${qbase}">Annuler</a>
						<form method="post" action="${ctx}/infirmier/accidents/delete" class="d-inline">
							<input type="hidden" name="id" value="${a.id}"/>
							<button class="btn btn-danger" type="submit">Supprimer</button>
						</form>
					</div>
				</div>
			</div>
		</div>
	</div>
</c:forEach>

<div id="modal-modifier-accident" class="educanet-modal" role="dialog" aria-modal="true" aria-labelledby="titre-modal-modifier-accident">
	<a href="${qbase}" class="educanet-modal__scrim" aria-label="Fermer la fenêtre"></a>
	<div class="educanet-modal__panel bg-white">
		<a href="${qbase}" class="educanet-modal__close" aria-label="Fermer">&times;</a>
		<div class="card border-0 mb-0">
			<div class="card-header border-0 pb-0 pt-3 px-3">
				<h2 id="titre-modal-modifier-accident" class="h5 mb-0 pe-4">Modifier une émergence</h2>
				<p class="small text-muted mb-0 mt-1">Mettez à jour la fiche.</p>
			</div>
			<div class="card-body pt-3">
				<c:choose>
					<c:when test="${not empty accidentEditId}">
						<form method="post" action="${ctx}/infirmier/accidents/update" class="row g-3">
							<input type="hidden" name="id" value="${accidentEditId}"/>
							<input type="hidden" name="eleveId" value="${accidentForm.eleveId}"/>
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
									<c:forEach items="${classesEditModal}" var="cl">
										<c:if test="${modalEditClasseId == cl.id}">
											<c:set var="hasClasseLabel" value="true" />
											<c:out value="${cl.nom}" />
										</c:if>
									</c:forEach>
									<c:if test="${hasClasseLabel == false}">—</c:if>
								</div>
							</div>
							<div class="col-md-6">
								<label class="form-label">Élève</label>
								<div class="form-control bg-light">
									<c:set var="hasEleveLabel" value="false" />
									<c:forEach items="${elevesEditModal}" var="e">
										<c:if test="${accidentForm.eleveId == e.id}">
											<c:set var="hasEleveLabel" value="true" />
											<c:out value="${e.nom} ${e.prenom} — ${e.classeNom}" />
										</c:if>
									</c:forEach>
									<c:if test="${hasEleveLabel == false}">Élève non trouvé</c:if>
								</div>
							</div>
							<div class="col-md-3">
								<label class="form-label">Date</label>
								<input type="date" class="form-control" name="dateAccident" value="${accidentForm.dateAccident}" required />
							</div>
							<div class="col-md-3">
								<label class="form-label">État</label>
								<input class="form-control" name="etat" value="${accidentForm.etat}" />
							</div>
							<div class="col-12">
								<label class="form-label">Description</label>
								<textarea class="form-control" name="description" rows="3">${accidentForm.description}</textarea>
							</div>
							<div class="col-md-6">
								<label class="form-label">Diagnostic</label>
								<textarea class="form-control" name="diagnostic" rows="2">${accidentForm.diagnostic}</textarea>
							</div>
							<div class="col-md-6">
								<label class="form-label">Traitement / action</label>
								<textarea class="form-control" name="traitement" rows="2">${accidentForm.traitement}</textarea>
							</div>
							<div class="col-12 d-flex gap-2 justify-content-end flex-wrap pt-2">
								<a class="btn btn-outline-secondary" href="${qbase}">Annuler</a>
								<button class="btn btn-primary" type="submit">Enregistrer</button>
							</div>
						</form>
					</c:when>
					<c:otherwise>
						<p class="text-muted small mb-0">Choisissez une fiche à modifier depuis le tableau.</p>
					</c:otherwise>
				</c:choose>
			</div>
		</div>
	</div>
</div>

<div id="modal-nouvel-accident" class="educanet-modal" role="dialog" aria-modal="true" aria-labelledby="titre-modal-accident">
	<a href="${qbase}" class="educanet-modal__scrim" aria-label="Fermer la fenêtre"></a>
	<div class="educanet-modal__panel bg-white">
		<a href="${qbase}" class="educanet-modal__close" aria-label="Fermer">&times;</a>
		<div class="card border-0 mb-0">
			<div class="card-header border-0 pb-0 pt-3 px-3">
				<h2 id="titre-modal-accident" class="h5 mb-0 pe-4">Nouvelle émergence</h2>
				<p class="small text-muted mb-0 mt-1">Renseignez les élèves et les détails.</p>
			</div>
			<div class="card-body pt-3">
				<form method="post" action="${ctx}/infirmier/accidents/create" class="row g-3">
					<input type="hidden" name="addNiveauId" value="${modalNiveauId}" />
					<input type="hidden" name="addClasseId" value="${modalClasseId}" />
					<input type="hidden" name="eleveId" value="${modalAddEleveId}" />
					<div class="col-md-4">
						<label class="form-label" for="ajout-acc-niveau-id">Niveau</label>
						<select id="ajout-acc-niveau-id" class="form-select" name="addNiveauId" form="accident-modal-filtres" required onchange="this.form.requestSubmit()">
							<option value="">—</option>
							<c:forEach items="${niveaux}" var="n">
								<option value="${n.id}" <c:if test="${modalNiveauId == n.id}">selected="selected"</c:if>>${n.nom}</option>
							</c:forEach>
						</select>
					</div>
					<div class="col-md-4">
						<label class="form-label" for="ajout-acc-classe-id">Classe</label>
						<select id="ajout-acc-classe-id" class="form-select" name="addClasseId" form="accident-modal-filtres" <c:if test="${empty modalNiveauId}">disabled="disabled"</c:if> onchange="this.form.requestSubmit()">
							<option value="" <c:if test="${empty modalClasseId}">selected="selected"</c:if>>Choisir une classe</option>
							<c:forEach items="${classesModal}" var="c">
								<option value="${c.id}" <c:if test="${modalClasseId == c.id}">selected="selected"</c:if>>${c.nom}</option>
							</c:forEach>
						</select>
					</div>
					<div class="col-12">
						<label class="form-label" for="ajout-acc-eleve-id">Élève</label>
						<select id="ajout-acc-eleve-id" class="form-select" name="addEleveId" form="accident-modal-filtres" onchange="this.form.requestSubmit()" <c:if test="${empty modalClasseId or empty elevesModal}">disabled="disabled"</c:if>>
							<option value="">Choisir un élève</option>
							<c:forEach items="${elevesModal}" var="e">
								<option value="${e.id}" <c:if test="${modalAddEleveId == e.id}">selected="selected"</c:if>>
									<c:out value="${e.nom} ${e.prenom} — ${e.classeNom}"/>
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
							<p class="text-muted small mb-0 mt-1">Aucun élève pour cette classe.</p>
						</c:if>
					</div>
					<div class="col-md-3">
						<label class="form-label">Date</label>
						<input type="date" class="form-control" name="dateAccident" required />
					</div>
					<div class="col-md-3">
						<label class="form-label">État</label>
						<input class="form-control" name="etat" />
					</div>
					<div class="col-12">
						<label class="form-label">Description</label>
						<textarea class="form-control" name="description" rows="3"></textarea>
					</div>
					<div class="col-md-6">
						<label class="form-label">Diagnostic</label>
						<textarea class="form-control" name="diagnostic" rows="2"></textarea>
					</div>
					<div class="col-md-6">
						<label class="form-label">Traitement / action</label>
						<textarea class="form-control" name="traitement" rows="2"></textarea>
					</div>
					<div class="col-12 d-flex gap-2 justify-content-end flex-wrap pt-2">
						<a class="btn btn-outline-secondary" href="${qbase}">Annuler</a>
						<button class="btn btn-primary" type="submit" <c:if test="${empty modalClasseId or empty elevesModal}">disabled="disabled"</c:if>>Enregistrer</button>
					</div>
				</form>
				<form id="accident-modal-filtres" method="get" action="${ctx}/infirmier/accidents#modal-nouvel-accident" class="d-none">
					<input type="hidden" name="niveauId" value="${param.niveauId}" />
					<input type="hidden" name="classeId" value="${param.classeId}" />
					<input type="hidden" name="q" value="${param.q}" />
					<input type="hidden" name="addEleveId" value="${modalAddEleveId}" />
				</form>
			</div>
		</div>
	</div>
</div>

<%@ include file="../layout/app-infirmier-close.jsp" %>
<%@ include file="../layout/app-common-scripts.jsp" %>
</body>
</html>
