<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="../layout/app-infirmier-open.jsp" %>
<c:set var="ctx" value="${pageContext.request.contextPath}" />
<c:set var="qbase" value="${ctx}/infirmier/maladies?niveauId=${param.niveauId}&amp;classeId=${param.classeId}&amp;q=${param.q}" />

<div class="w-100 py-3">
	<div class="d-flex justify-content-between mb-3 flex-wrap gap-2">
		<h1 class="h3 mb-0">${pageTitle}</h1>
		<a class="btn btn-educanet-add" href="${qbase}#modal-nouvelle-maladie">Nouvelle entrée</a>
	</div>

	<form method="get" action="${ctx}/infirmier/maladies" class="row g-2 mb-3 border rounded p-3 bg-white">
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
					<th>Type</th>
					<th>Libellé</th>
					<th>Détails</th>
					<th>Élève</th>
					<th>Classe</th>
					<th>Niveau</th>
					<th></th>
				</tr>
			</thead>
			<tbody>
				<c:forEach items="${maladies}" var="m">
					<tr>
						<td>${m.type}</td>
						<td>${m.libelle}</td>
						<td>${m.details}</td>
						<td>${m.eleveNomComplet}</td>
						<td>${m.classeNom}</td>
						<td>${m.niveauNom}</td>
						<td class="text-nowrap">
							<a class="btn btn-sm btn-outline-info" href="${qbase}#modal-detail-maladie-${m.id}">Détails</a>
							<a class="btn btn-sm btn-outline-primary" href="${ctx}/infirmier/maladies?edit=${m.id}&amp;niveauId=${param.niveauId}&amp;classeId=${param.classeId}&amp;q=${param.q}#modal-modifier-maladie">Modifier</a>
							<a class="btn btn-sm btn-outline-danger" href="${qbase}#modal-supprimer-maladie-${m.id}">Supprimer</a>
						</td>
					</tr>
				</c:forEach>
			</tbody>
		</table>
	</div>
</div>

<c:if test="${not empty successMessage}">
	<div id="modal-retour-maladie-success" class="educanet-modal educanet-modal--visible" role="dialog" aria-modal="true" aria-labelledby="titre-modal-retour-maladie-success">
		<a href="${qbase}" class="educanet-modal__scrim" aria-label="Fermer la fenêtre"></a>
		<div class="educanet-modal__panel bg-white" style="max-width:min(30rem,95vw);">
			<a href="${qbase}" class="educanet-modal__close" aria-label="Fermer">&times;</a>
			<div class="card border-0 mb-0">
				<div class="card-body p-4 text-center">
					<img src="${ctx}/resources/img/valider.webp" alt="Validé" onerror="this.onerror=null;this.src='${ctx}/resources/img/icons/help.svg';" style="width:72px;height:72px;object-fit:contain;" />
					<h2 id="titre-modal-retour-maladie-success" class="h4 mb-2">Succès</h2>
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
	<div id="modal-retour-maladie-error" class="educanet-modal educanet-modal--visible" role="dialog" aria-modal="true" aria-labelledby="titre-modal-retour-maladie-error">
		<a href="${qbase}" class="educanet-modal__scrim" aria-label="Fermer la fenêtre"></a>
		<div class="educanet-modal__panel bg-white" style="max-width:min(30rem,95vw);">
			<a href="${qbase}" class="educanet-modal__close" aria-label="Fermer">&times;</a>
			<div class="card border-0 mb-0">
				<div class="card-body p-4 text-center">
					<img src="${ctx}/resources/img/pasvalide.webp" alt="Pas validé" onerror="this.onerror=null;this.src='${ctx}/resources/img/icons/help.svg';" style="width:72px;height:72px;object-fit:contain;" />
					<h2 id="titre-modal-retour-maladie-error" class="h4 mb-2">Attention</h2>
					<p class="text-muted mb-4">${errorMessage}</p>
					<div class="d-flex justify-content-center gap-2 flex-wrap">
						<a class="btn btn-primary px-4" href="${qbase}">OK</a>
					</div>
				</div>
			</div>
		</div>
	</div>
</c:if>

<c:forEach items="${maladies}" var="m">
	<div id="modal-detail-maladie-${m.id}" class="educanet-modal" role="dialog" aria-modal="true" aria-labelledby="titre-modal-detail-maladie-${m.id}">
		<a href="${qbase}" class="educanet-modal__scrim" aria-label="Fermer la fenêtre"></a>
		<div class="educanet-modal__panel bg-white" style="max-width:min(44rem,95vw);">
			<a href="${qbase}" class="educanet-modal__close" aria-label="Fermer">&times;</a>
			<div class="card border-0 mb-0">
				<div class="card-header border-0 pb-0 pt-3 px-3">
					<h2 id="titre-modal-detail-maladie-${m.id}" class="h5 mb-0 pe-4">Détails de la maladie</h2>
					<p class="small text-muted mb-0 mt-1">Informations de l'enregistrement sélectionné.</p>
				</div>
				<div class="card-body pt-3">
					<div class="row g-3">
						<div class="col-md-6"><label class="form-label text-muted mb-1">Type</label><div class="fw-semibold"><c:out value="${m.type}" /></div></div>
						<div class="col-md-6"><label class="form-label text-muted mb-1">Libellé</label><div class="fw-semibold"><c:out value="${m.libelle}" /></div></div>
						<div class="col-12"><label class="form-label text-muted mb-1">Détails</label><div><c:out value="${m.details}" /></div></div>
						<div class="col-md-4"><label class="form-label text-muted mb-1">Élève</label><div><c:out value="${m.eleveNomComplet}" /></div></div>
						<div class="col-md-4"><label class="form-label text-muted mb-1">Classe</label><div><c:out value="${m.classeNom}" /></div></div>
						<div class="col-md-4"><label class="form-label text-muted mb-1">Niveau</label><div><c:out value="${m.niveauNom}" /></div></div>
					</div>
					<div class="d-flex justify-content-end gap-2 flex-wrap pt-4">
						<a class="btn btn-outline-secondary" href="${qbase}">Fermer</a>
						<a class="btn btn-primary" href="${ctx}/infirmier/maladies?edit=${m.id}&amp;niveauId=${param.niveauId}&amp;classeId=${param.classeId}&amp;q=${param.q}#modal-modifier-maladie">Modifier</a>
					</div>
				</div>
			</div>
		</div>
	</div>
</c:forEach>

<c:forEach items="${maladies}" var="m">
	<div id="modal-supprimer-maladie-${m.id}" class="educanet-modal" role="dialog" aria-modal="true" aria-labelledby="titre-modal-supprimer-maladie-${m.id}">
		<a href="${qbase}" class="educanet-modal__scrim" aria-label="Fermer la fenêtre"></a>
		<div class="educanet-modal__panel bg-white" style="max-width:min(34rem,95vw);">
			<a href="${qbase}" class="educanet-modal__close" aria-label="Fermer">&times;</a>
			<div class="card border-0 mb-0">
				<div class="card-body p-4">
					<h2 id="titre-modal-supprimer-maladie-${m.id}" class="h5 mb-2">Confirmer la suppression</h2>
					<p class="text-muted mb-4">Voulez-vous vraiment supprimer cette entrée ?</p>
					<div class="d-flex justify-content-end gap-2 flex-wrap">
						<a class="btn btn-outline-secondary" href="${qbase}">Annuler</a>
						<form method="post" action="${ctx}/infirmier/maladies/delete" class="d-inline">
							<input type="hidden" name="eleveId" value="${m.eleveId}"/>
							<input type="hidden" name="id" value="${m.id}"/>
							<button class="btn btn-danger" type="submit">Supprimer</button>
						</form>
					</div>
				</div>
			</div>
		</div>
	</div>
</c:forEach>

<div id="modal-modifier-maladie" class="educanet-modal" role="dialog" aria-modal="true" aria-labelledby="titre-modal-modifier-maladie">
	<a href="${qbase}" class="educanet-modal__scrim" aria-label="Fermer la fenêtre"></a>
	<div class="educanet-modal__panel bg-white">
		<a href="${qbase}" class="educanet-modal__close" aria-label="Fermer">&times;</a>
		<div class="card border-0 mb-0">
			<div class="card-header border-0 pb-0 pt-3 px-3">
				<h2 id="titre-modal-modifier-maladie" class="h5 mb-0 pe-4">Modifier</h2>
				<p class="small text-muted mb-0 mt-1">Mettez à jour l'allergie ou la maladie chronique.</p>
			</div>
			<div class="card-body pt-3">
				<c:choose>
					<c:when test="${not empty maladieEditId}">
						<form method="post" action="${ctx}/infirmier/maladies/update" class="row g-3">
							<input type="hidden" name="id" value="${maladieEditId}"/>
							<input type="hidden" name="eleveId" value="${maladieEditEleveId}"/>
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
							<div class="col-12">
								<label class="form-label">Élève</label>
								<div class="form-control bg-light">
									<c:set var="hasEleveLabel" value="false" />
									<c:forEach items="${elevesEditModal}" var="e">
										<c:if test="${maladieEditEleveId == e.id}">
											<c:set var="hasEleveLabel" value="true" />
											<c:out value="${e.nom} ${e.prenom} — ${e.classeNom}" />
										</c:if>
									</c:forEach>
									<c:if test="${hasEleveLabel == false}">Élève non trouvé</c:if>
								</div>
							</div>
							<div class="col-md-3">
								<label class="form-label">Type</label>
								<select class="form-select" name="type" required>
									<option value="ALLERGIE" <c:if test="${maladieForm.type == 'ALLERGIE'}">selected="selected"</c:if>>Allergie</option>
									<option value="MALADIE_CHRONIQUE" <c:if test="${maladieForm.type == 'MALADIE_CHRONIQUE'}">selected="selected"</c:if>>Maladie chronique</option>
								</select>
							</div>
							<div class="col-md-4">
								<label class="form-label">Libellé</label>
								<input class="form-control" name="libelle" value="${maladieForm.libelle}" required />
							</div>
							<div class="col-md-5">
								<label class="form-label">Détails</label>
								<textarea class="form-control" name="details" rows="2">${maladieForm.details}</textarea>
							</div>
							<div class="col-12 d-flex gap-2 justify-content-end flex-wrap pt-2">
								<a class="btn btn-outline-secondary" href="${qbase}">Annuler</a>
								<button class="btn btn-primary" type="submit">Enregistrer</button>
							</div>
						</form>
					</c:when>
					<c:otherwise>
						<p class="text-muted small mb-0">Choisissez une entrée à modifier depuis le tableau.</p>
					</c:otherwise>
				</c:choose>
			</div>
		</div>
	</div>
</div>

<div id="modal-nouvelle-maladie" class="educanet-modal" role="dialog" aria-modal="true" aria-labelledby="titre-modal-maladie">
	<a href="${qbase}" class="educanet-modal__scrim" aria-label="Fermer la fenêtre"></a>
	<div class="educanet-modal__panel bg-white">
		<a href="${qbase}" class="educanet-modal__close" aria-label="Fermer">&times;</a>
		<div class="card border-0 mb-0">
			<div class="card-header border-0 pb-0 pt-3 px-3">
				<h2 id="titre-modal-maladie" class="h5 mb-0 pe-4">Nouvelle allergie / maladie chronique</h2>
				<p class="small text-muted mb-0 mt-1">Renseignez les élèves et les détails.</p>
			</div>
			<div class="card-body pt-3">
				<form method="post" action="${ctx}/infirmier/maladies/create" class="row g-3">
					<input type="hidden" name="addNiveauId" value="${modalNiveauId}" />
					<input type="hidden" name="addClasseId" value="${modalClasseId}" />
					<div class="col-md-4">
						<label class="form-label" for="ajout-mal-niveau-id">Niveau</label>
						<select id="ajout-mal-niveau-id" class="form-select" name="addNiveauId" form="maladie-modal-filtres" required onchange="this.form.requestSubmit()">
							<option value="">—</option>
							<c:forEach items="${niveaux}" var="n">
								<option value="${n.id}" <c:if test="${modalNiveauId == n.id}">selected="selected"</c:if>>${n.nom}</option>
							</c:forEach>
						</select>
					</div>
					<div class="col-md-4">
						<label class="form-label" for="ajout-mal-classe-id">Classe</label>
						<select id="ajout-mal-classe-id" class="form-select" name="addClasseId" form="maladie-modal-filtres" <c:if test="${empty modalNiveauId}">disabled="disabled"</c:if> onchange="this.form.requestSubmit()">
							<option value="" <c:if test="${empty modalClasseId}">selected="selected"</c:if>>Choisir une classe</option>
							<c:forEach items="${classesModal}" var="c">
								<option value="${c.id}" <c:if test="${modalClasseId == c.id}">selected="selected"</c:if>>${c.nom}</option>
							</c:forEach>
						</select>
					</div>
					<div class="col-12">
						<label class="form-label" for="ajout-mal-eleve-id">Élève</label>
						<select id="ajout-mal-eleve-id" class="form-select" name="eleveId" required <c:if test="${empty modalClasseId or empty elevesModal}">disabled="disabled"</c:if>>
							<option value="">Choisir un élève</option>
							<c:forEach items="${elevesModal}" var="e">
								<option value="${e.id}">
									<c:out value="${e.nom} ${e.prenom} — ${e.classeNom}"/>
								</option>
							</c:forEach>
						</select>
						<c:if test="${empty modalClasseId}">
							<p class="text-muted small mb-0 mt-1">Choisissez d'abord un niveau puis une classe.</p>
						</c:if>
						<c:if test="${not empty modalClasseId and empty elevesModal}">
							<p class="text-muted small mb-0 mt-1">Aucun élève pour cette classe.</p>
						</c:if>
					</div>
					<div class="col-md-3">
						<label class="form-label">Type</label>
						<select class="form-select" name="type" required>
							<option value="ALLERGIE">Allergie</option>
							<option value="MALADIE_CHRONIQUE">Maladie chronique</option>
						</select>
					</div>
					<div class="col-md-4">
						<label class="form-label">Libellé</label>
						<input class="form-control" name="libelle" required />
					</div>
					<div class="col-md-5">
						<label class="form-label">Détails</label>
						<textarea class="form-control" name="details" rows="2"></textarea>
					</div>
					<div class="col-12 d-flex gap-2 justify-content-end flex-wrap pt-2">
						<a class="btn btn-outline-secondary" href="${qbase}">Annuler</a>
						<button class="btn btn-primary" type="submit" <c:if test="${empty modalClasseId or empty elevesModal}">disabled="disabled"</c:if>>Ajouter</button>
					</div>
				</form>
				<form id="maladie-modal-filtres" method="get" action="${ctx}/infirmier/maladies#modal-nouvelle-maladie" class="d-none">
					<input type="hidden" name="niveauId" value="${param.niveauId}" />
					<input type="hidden" name="classeId" value="${param.classeId}" />
					<input type="hidden" name="q" value="${param.q}" />
				</form>
			</div>
		</div>
	</div>
</div>

<%@ include file="../layout/app-infirmier-close.jsp" %>
<%@ include file="../layout/app-common-scripts.jsp" %>
</body>
</html>
