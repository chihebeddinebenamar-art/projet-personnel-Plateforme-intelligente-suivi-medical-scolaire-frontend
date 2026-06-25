<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="../layout/app-infirmier-open.jsp" %>
<c:set var="ctx" value="${pageContext.request.contextPath}" />
<c:set var="qbase" value="${ctx}/infirmier/consultations?niveauId=${param.niveauId}&amp;classeId=${param.classeId}&amp;q=${param.q}" />

<div class="w-100 py-3">
	<div class="d-flex justify-content-between mb-3 flex-wrap gap-2">
		<h1 class="h3 mb-0">${pageTitle}</h1>
		<a class="btn btn-educanet-add" href="${qbase}#modal-nouvelle-consultation">Nouvelle consultation</a>
	</div>

	<form method="get" action="${ctx}/infirmier/consultations" class="row g-2 mb-3 border rounded p-3 bg-white">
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
					<th>Temp.</th>
					<th>Vomissement</th>
					<th>Diarrhée</th>
					<th>Rapport</th>
					<th>Prochaine consultation</th>
					<th>Traitement</th>
					<th></th>
				</tr>
			</thead>
			<tbody>
				<c:forEach items="${consultations}" var="c">
					<tr>
						<td>${c.dateConsultation}</td>
						<td>${c.eleveNomComplet}</td>
						<td>${c.classeNom}</td>
						<td>${c.niveauNom}</td>
						<td>${c.temperature}</td>
						<td><c:choose><c:when test="${c.vomissement}">Oui</c:when><c:otherwise>Non</c:otherwise></c:choose></td>
						<td><c:choose><c:when test="${c.diarrhee}">Oui</c:when><c:otherwise>Non</c:otherwise></c:choose></td>
						<td>${c.rapport}</td>
						<td>${c.prochaineConsultation}</td>
						<td>${c.traitement}</td>
						<td class="text-nowrap">
							<a class="btn btn-sm btn-outline-info" href="${qbase}#modal-detail-consultation-${c.id}">Détails</a>
							<a class="btn btn-sm btn-outline-primary" href="${ctx}/infirmier/consultations?edit=${c.id}&amp;niveauId=${param.niveauId}&amp;classeId=${param.classeId}&amp;q=${param.q}#modal-modifier-consultation">Modifier</a>
							<a class="btn btn-sm btn-outline-danger" href="${qbase}#modal-supprimer-consultation-${c.id}">Supprimer</a>
						</td>
					</tr>
				</c:forEach>
			</tbody>
		</table>
	</div>
</div>

<c:if test="${not empty successMessage}">
	<div id="modal-retour-consultation-success" class="educanet-modal educanet-modal--visible" role="dialog" aria-modal="true" aria-labelledby="titre-modal-retour-consultation-success">
		<a href="${qbase}" class="educanet-modal__scrim" aria-label="Fermer la fenêtre"></a>
		<div class="educanet-modal__panel bg-white" style="max-width:min(30rem,95vw);">
			<a href="${qbase}" class="educanet-modal__close" aria-label="Fermer">&times;</a>
			<div class="card border-0 mb-0">
				<div class="card-body p-4 text-center">
					<img src="${ctx}/resources/img/valider.webp" alt="Validé" style="width:72px;height:72px;object-fit:contain;" />
					<h2 id="titre-modal-retour-consultation-success" class="h4 mb-2">Succès</h2>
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
	<div id="modal-retour-consultation-error" class="educanet-modal educanet-modal--visible" role="dialog" aria-modal="true" aria-labelledby="titre-modal-retour-consultation-error">
		<a href="${qbase}" class="educanet-modal__scrim" aria-label="Fermer la fenêtre"></a>
		<div class="educanet-modal__panel bg-white" style="max-width:min(30rem,95vw);">
			<a href="${qbase}" class="educanet-modal__close" aria-label="Fermer">&times;</a>
			<div class="card border-0 mb-0">
				<div class="card-body p-4 text-center">
					<img src="${ctx}/resources/img/pasvalide.webp" alt="Pas validé" style="width:72px;height:72px;object-fit:contain;" />
					<h2 id="titre-modal-retour-consultation-error" class="h4 mb-2">Attention</h2>
					<p class="text-muted mb-4">${errorMessage}</p>
					<div class="d-flex justify-content-center gap-2 flex-wrap">
						<a class="btn btn-primary px-4" href="${qbase}">OK</a>
					</div>
				</div>
			</div>
		</div>
	</div>
</c:if>

<c:forEach items="${consultations}" var="c">
	<div id="modal-detail-consultation-${c.id}" class="educanet-modal" role="dialog" aria-modal="true" aria-labelledby="titre-modal-detail-consultation-${c.id}">
		<a href="${qbase}" class="educanet-modal__scrim" aria-label="Fermer la fenêtre"></a>
		<div class="educanet-modal__panel bg-white" style="max-width:min(46rem,95vw);">
			<a href="${qbase}" class="educanet-modal__close" aria-label="Fermer">&times;</a>
			<div class="card border-0 mb-0">
				<div class="card-header border-0 pb-0 pt-3 px-3">
					<h2 id="titre-modal-detail-consultation-${c.id}" class="h5 mb-0 pe-4">Détails de la consultation</h2>
					<p class="small text-muted mb-0 mt-1">Informations de l'enregistrement sélectionné.</p>
				</div>
				<div class="card-body pt-3">
					<div class="row g-3">
						<div class="col-md-4"><label class="form-label text-muted mb-1">Date</label><div class="fw-semibold"><c:out value="${c.dateConsultation}" /></div></div>
						<div class="col-md-4"><label class="form-label text-muted mb-1">Élève</label><div><c:out value="${c.eleveNomComplet}" /></div></div>
						<div class="col-md-4"><label class="form-label text-muted mb-1">Classe / Niveau</label><div><c:out value="${c.classeNom}" /> - <c:out value="${c.niveauNom}" /></div></div>
						<div class="col-md-3"><label class="form-label text-muted mb-1">Température</label><div><c:out value="${c.temperature}" /></div></div>
						<div class="col-md-3"><label class="form-label text-muted mb-1">Vomissement</label><div><c:choose><c:when test="${c.vomissement}">Oui</c:when><c:otherwise>Non</c:otherwise></c:choose></div></div>
						<div class="col-md-3"><label class="form-label text-muted mb-1">Diarrhée</label><div><c:choose><c:when test="${c.diarrhee}">Oui</c:when><c:otherwise>Non</c:otherwise></c:choose></div></div>
						<div class="col-md-3"><label class="form-label text-muted mb-1">Prochaine consultation</label><div><c:out value="${c.prochaineConsultation}" /></div></div>
						<div class="col-12"><label class="form-label text-muted mb-1">Rapport</label><div><c:out value="${c.rapport}" /></div></div>
						<div class="col-12"><label class="form-label text-muted mb-1">Traitement</label><div><c:out value="${c.traitement}" /></div></div>
					</div>
					<div class="d-flex justify-content-end gap-2 flex-wrap pt-4">
						<a class="btn btn-outline-secondary" href="${qbase}">Fermer</a>
						<a class="btn btn-primary" href="${ctx}/infirmier/consultations?edit=${c.id}&amp;niveauId=${param.niveauId}&amp;classeId=${param.classeId}&amp;q=${param.q}#modal-modifier-consultation">Modifier</a>
					</div>
				</div>
			</div>
		</div>
	</div>
</c:forEach>

<c:forEach items="${consultations}" var="c">
	<div id="modal-supprimer-consultation-${c.id}" class="educanet-modal" role="dialog" aria-modal="true" aria-labelledby="titre-modal-supprimer-consultation-${c.id}">
		<a href="${qbase}" class="educanet-modal__scrim" aria-label="Fermer la fenêtre"></a>
		<div class="educanet-modal__panel bg-white" style="max-width:min(34rem,95vw);">
			<a href="${qbase}" class="educanet-modal__close" aria-label="Fermer">&times;</a>
			<div class="card border-0 mb-0">
				<div class="card-body p-4">
					<h2 id="titre-modal-supprimer-consultation-${c.id}" class="h5 mb-2">Confirmer la suppression</h2>
					<p class="text-muted mb-4">Voulez-vous vraiment supprimer cette consultation ?</p>
					<div class="d-flex justify-content-end gap-2 flex-wrap">
						<a class="btn btn-outline-secondary" href="${qbase}">Annuler</a>
						<form method="post" action="${ctx}/infirmier/consultations/delete" class="d-inline">
							<input type="hidden" name="id" value="${c.id}"/>
							<button class="btn btn-danger" type="submit">Supprimer</button>
						</form>
					</div>
				</div>
			</div>
		</div>
	</div>
</c:forEach>

<div id="modal-modifier-consultation" class="educanet-modal" role="dialog" aria-modal="true" aria-labelledby="titre-modal-modifier-consultation">
	<a href="${qbase}" class="educanet-modal__scrim" aria-label="Fermer la fenêtre"></a>
	<div class="educanet-modal__panel bg-white educanet-modal__panel--wide" style="width:50vw;max-width:50vw;max-height:68vh;box-sizing:border-box;display:flex;flex-direction:column;">
		<a href="${qbase}" class="educanet-modal__close" aria-label="Fermer">&times;</a>
		<div class="card border-0 mb-0" style="display:flex;flex-direction:column;min-height:0;flex:1;">
			<div class="card-header border-0 pb-0 pt-3 px-3" style="flex-shrink:0;">
				<h2 id="titre-modal-modifier-consultation" class="h5 mb-0 pe-4">Modifier une consultation</h2>
				<p class="small text-muted mb-0 mt-1">Mettez à jour les informations de consultation.</p>
			</div>
			<div class="card-body pt-3" style="flex:1;min-height:0;overflow-y:auto;overflow-x:hidden;">
				<c:choose>
					<c:when test="${not empty consultationEditId}">
						<form method="post" action="${ctx}/infirmier/consultations/update" class="row g-3" style="margin-left:0;margin-right:0;">
							<input type="hidden" name="id" value="${consultationEditId}"/>
							<input type="hidden" name="eleveId" value="${consultationForm.eleveId}"/>
							<div class="col-md-4" style="box-sizing:border-box;">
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
							<div class="col-md-4" style="box-sizing:border-box;">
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
							<div class="col-12" style="width:100%;box-sizing:border-box;">
								<label class="form-label">Élève</label>
								<div class="form-control bg-light" style="max-width:100%;">
									<c:set var="hasEleveLabel" value="false" />
									<c:forEach items="${elevesEditModal}" var="e">
										<c:if test="${consultationForm.eleveId == e.id}">
											<c:set var="hasEleveLabel" value="true" />
											<c:out value="${e.nom} ${e.prenom} — ${e.classeNom}" />
										</c:if>
									</c:forEach>
									<c:if test="${hasEleveLabel == false}">Élève non trouvé</c:if>
								</div>
							</div>
							<div class="col-md-3" style="box-sizing:border-box;">
								<label class="form-label">Date</label>
								<input type="date" class="form-control" id="edit-date-consultation" name="dateConsultation" value="${consultationForm.dateConsultation}" max="${todayDate}" required style="width:100%;"
									   onchange="var n=document.getElementById('edit-prochaine-consultation');if(n){n.min=this.value||'';if(n.value&&this.value&&n.value<this.value){n.value=this.value;}}" />
								<div class="form-text">La date de consultation ne peut pas être dans le futur.</div>
							</div>
							<div class="col-md-3" style="box-sizing:border-box;">
								<label class="form-label">Température</label>
								<input type="number" step="0.1" min="35" max="42" class="form-control" name="temperature" value="${consultationForm.temperature}" style="width:100%;" />
								<div class="form-text">Exception 3.1.2 : « Température entre 35 et 42 »</div>
							</div>
							<div class="col-md-3" style="box-sizing:border-box;">
								<label class="form-label">Vomissement</label>
								<select class="form-select" name="vomissement" style="width:100%;">
									<option value="false" <c:if test="${consultationForm.vomissement != true}">selected="selected"</c:if>>Non</option>
									<option value="true" <c:if test="${consultationForm.vomissement == true}">selected="selected"</c:if>>Oui</option>
								</select>
							</div>
							<div class="col-md-3" style="box-sizing:border-box;">
								<label class="form-label">Diarrhée</label>
								<select class="form-select" name="diarrhee" style="width:100%;">
									<option value="false" <c:if test="${consultationForm.diarrhee != true}">selected="selected"</c:if>>Non</option>
									<option value="true" <c:if test="${consultationForm.diarrhee == true}">selected="selected"</c:if>>Oui</option>
								</select>
							</div>
							<div class="col-md-6" style="box-sizing:border-box;">
								<label class="form-label">Rapport</label>
								<textarea class="form-control" name="rapport" rows="4" style="width:100%;min-height:6rem;">${consultationForm.rapport}</textarea>
							</div>
							<div class="col-md-3" style="box-sizing:border-box;">
								<label class="form-label">Prochaine consultation</label>
								<input type="date" class="form-control" id="edit-prochaine-consultation" name="prochaineConsultation" value="${consultationForm.prochaineConsultation}" min="${consultationForm.dateConsultation}" style="width:100%;" />
								<div class="form-text">Exception 3.1.3 : « Date prochaine consultation après date consultation »</div>
							</div>
							<div class="col-md-3" style="box-sizing:border-box;">
								<label class="form-label">Traitement</label>
								<input class="form-control" name="traitement" value="${consultationForm.traitement}" style="width:100%;" />
							</div>
							<div class="col-12 d-flex gap-2 justify-content-end flex-wrap pt-2" style="width:100%;">
								<a class="btn btn-outline-secondary" href="${qbase}">Annuler</a>
								<button class="btn btn-primary" type="submit">Enregistrer</button>
							</div>
						</form>
					</c:when>
					<c:otherwise>
						<p class="text-muted small mb-0">Choisissez une consultation à modifier depuis le tableau.</p>
					</c:otherwise>
				</c:choose>
			</div>
		</div>
	</div>
</div>

<div id="modal-nouvelle-consultation" class="educanet-modal" role="dialog" aria-modal="true" aria-labelledby="titre-modal-consultation">
	<a href="${qbase}" class="educanet-modal__scrim" aria-label="Fermer la fenêtre"></a>
	<div class="educanet-modal__panel bg-white educanet-modal__panel--wide" style="width:50vw;max-width:50vw;max-height:68vh;box-sizing:border-box;display:flex;flex-direction:column;">
		<a href="${qbase}" class="educanet-modal__close" aria-label="Fermer">&times;</a>
		<div class="card border-0 mb-0" style="display:flex;flex-direction:column;min-height:0;flex:1;">
			<div class="card-header border-0 pb-0 pt-3 px-3" style="flex-shrink:0;">
				<h2 id="titre-modal-consultation" class="h5 mb-0 pe-4">Nouvelle consultation</h2>
				<p class="small text-muted mb-0 mt-1">Renseignez les élèves et les informations de consultation.</p>
			</div>
			<div class="card-body pt-3" style="flex:1;min-height:0;overflow-y:auto;overflow-x:hidden;">
				<form method="post" action="${ctx}/infirmier/consultations/create" class="row g-3" style="margin-left:0;margin-right:0;">
					<input type="hidden" name="addNiveauId" value="${modalNiveauId}" />
					<input type="hidden" name="addClasseId" value="${modalClasseId}" />
					<input type="hidden" name="eleveId" value="${modalAddEleveId}" />
					<div class="col-md-4">
						<label class="form-label" for="ajout-cons-niveau-id">Niveau</label>
						<select id="ajout-cons-niveau-id" class="form-select" name="addNiveauId" form="consultation-modal-filtres" required onchange="this.form.requestSubmit()">
							<option value="">—</option>
							<c:forEach items="${niveaux}" var="n">
								<option value="${n.id}" <c:if test="${modalNiveauId == n.id}">selected="selected"</c:if>>${n.nom}</option>
							</c:forEach>
						</select>
					</div>
					<div class="col-md-4">
						<label class="form-label" for="ajout-cons-classe-id">Classe</label>
						<select id="ajout-cons-classe-id" class="form-select" name="addClasseId" form="consultation-modal-filtres" <c:if test="${empty modalNiveauId}">disabled="disabled"</c:if> onchange="this.form.requestSubmit()">
							<option value="" <c:if test="${empty modalClasseId}">selected="selected"</c:if>>Choisir une classe</option>
							<c:forEach items="${classesModal}" var="c">
								<option value="${c.id}" <c:if test="${modalClasseId == c.id}">selected="selected"</c:if>>${c.nom}</option>
							</c:forEach>
						</select>
					</div>
					<div class="col-12">
						<label class="form-label" for="ajout-cons-eleve-id">Élève</label>
						<select id="ajout-cons-eleve-id" class="form-select" name="addEleveId" form="consultation-modal-filtres" onchange="this.form.requestSubmit()" <c:if test="${empty modalClasseId or empty elevesModal}">disabled="disabled"</c:if>>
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
						<input type="date" class="form-control" id="create-date-consultation" name="dateConsultation" max="${todayDate}" required
							   onchange="var n=document.getElementById('create-prochaine-consultation');if(n){n.min=this.value||'';if(n.value&&this.value&&n.value<this.value){n.value=this.value;}}" />
						<div class="form-text">La date de consultation ne peut pas être dans le futur.</div>
					</div>
					<div class="col-md-3">
						<label class="form-label">Température</label>
						<input type="number" step="0.1" min="35" max="42" class="form-control" name="temperature" />
						<div class="form-text">Exception 3.1.2 : « Température entre 35 et 42 »</div>
					</div>
					<div class="col-md-3">
						<label class="form-label">Vomissement</label>
						<select class="form-select" name="vomissement">
							<option value="false">Non</option>
							<option value="true">Oui</option>
						</select>
					</div>
					<div class="col-md-3">
						<label class="form-label">Diarrhée</label>
						<select class="form-select" name="diarrhee">
							<option value="false">Non</option>
							<option value="true">Oui</option>
						</select>
					</div>
					<div class="col-md-6">
						<label class="form-label">Rapport</label>
						<textarea class="form-control" name="rapport" rows="4"></textarea>
					</div>
					<div class="col-md-3">
						<label class="form-label">Prochaine consultation</label>
						<input type="date" class="form-control" id="create-prochaine-consultation" name="prochaineConsultation" />
						<div class="form-text">Exception 3.1.3 : « Date prochaine consultation après date consultation »</div>
					</div>
					<div class="col-md-3">
						<label class="form-label">Traitement</label>
						<input class="form-control" name="traitement" />
					</div>
					<div class="col-12 d-flex gap-2 justify-content-end flex-wrap pt-2">
						<a class="btn btn-outline-secondary" href="${qbase}">Annuler</a>
						<button class="btn btn-primary" type="submit" <c:if test="${empty modalClasseId or empty elevesModal}">disabled="disabled"</c:if>>Enregistrer</button>
					</div>
				</form>
				<form id="consultation-modal-filtres" method="get" action="${ctx}/infirmier/consultations#modal-nouvelle-consultation" class="d-none">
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
