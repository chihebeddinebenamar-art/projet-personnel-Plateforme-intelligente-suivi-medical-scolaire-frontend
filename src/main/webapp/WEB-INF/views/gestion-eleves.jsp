<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="layout/app-admin-open.jsp" %>
<c:set var="ctx" value="${pageContext.request.contextPath}" />
<c:set var="qbase" value="${ctx}/gestion-eleves?niveauId=${param.niveauId}&amp;classeId=${param.classeId}&amp;q=${param.q}" />

<div class="container py-4">
	<div class="d-flex justify-content-between align-items-center mb-3 flex-wrap gap-2">
		<h1 class="h3 mb-0">${pageTitle}</h1>
		<a class="btn btn-educanet-add" href="${qbase}#modal-nouvel-eleve">Nouvel élève</a>
	</div>

	<form method="get" action="${ctx}/gestion-eleves" class="row g-2 mb-3">
		<div class="col-md-3">
			<label class="form-label">Niveau</label>
			<select class="form-select" name="niveauId">
				<option value="">Tous</option>
				<c:forEach items="${niveaux}" var="n">
					<option value="${n.id}" <c:if test="${param.niveauId == n.id}">selected="selected"</c:if>>${n.nom}</option>
				</c:forEach>
			</select>
		</div>
		<div class="col-md-3">
			<label class="form-label">Classe</label>
			<select class="form-select" name="classeId">
				<option value="">Toutes</option>
				<c:forEach items="${classes}" var="c">
					<option value="${c.id}" <c:if test="${param.classeId == c.id}">selected="selected"</c:if>>${c.nom}</option>
				</c:forEach>
			</select>
		</div>
		<div class="col-md-3">
			<label class="form-label">Recherche</label>
			<input class="form-control" name="q" value="${param.q}" placeholder="nom, prénom, matricule, n° parent, email parent, sexe"/>
		</div>
		<div class="col-md-3 align-self-end">
			<button class="btn btn-secondary w-100" type="submit">Rechercher</button>
		</div>
	</form>

	<table class="table table-striped bg-white shadow-sm">
		<thead><tr><th>Matricule</th><th>Nom</th><th>Prénom</th><th>Sexe</th><th>N° parent</th><th>Email parent</th><th>Classe</th><th>Niveau</th><th>Actions</th></tr></thead>
		<tbody>
			<c:forEach items="${eleves}" var="e">
				<tr>
					<td>${e.matricule}</td>
					<td>${e.nom}</td>
					<td>${e.prenom}</td>
					<td>${e.sexe}</td>
					<td>${e.numeroParent}</td>
					<td>${e.emailParent}</td>
					<td>${e.classeNom}</td>
					<td>${e.niveauNom}</td>
					<td class="text-nowrap">
						<a class="btn btn-sm btn-outline-info" href="${qbase}#modal-detail-eleve-${e.id}">Détails</a>
						<a class="btn btn-sm btn-outline-primary" href="${ctx}/gestion-eleves?edit=${e.id}&amp;niveauId=${param.niveauId}&amp;classeId=${param.classeId}&amp;q=${param.q}#modal-modifier-eleve">Modifier</a>
						<a class="btn btn-sm btn-outline-secondary me-1" href="${ctx}/gestion-eleves/carnet?eleveId=${e.id}&amp;niveauId=${param.niveauId}&amp;classeId=${param.classeId}&amp;q=${param.q}">Carnet</a>
						<a class="btn btn-sm btn-outline-danger" href="${qbase}#modal-supprimer-eleve-${e.id}">Supprimer</a>
					</td>
				</tr>
			</c:forEach>
		</tbody>
	</table>
</div>

<c:if test="${not empty successMessage}">
	<div id="modal-retour-eleves-success" class="educanet-modal educanet-modal--visible" role="dialog" aria-modal="true" aria-labelledby="titre-modal-retour-eleves-success">
		<a href="${qbase}" class="educanet-modal__scrim" aria-label="Fermer la fenêtre"></a>
		<div class="educanet-modal__panel bg-white" style="max-width:min(30rem,95vw);">
			<a href="${qbase}" class="educanet-modal__close" aria-label="Fermer">&times;</a>
			<div class="card border-0 mb-0">
				<div class="card-body p-4 text-center">
					<img src="${ctx}/resources/img/valider.webp" alt="Validé" style="width:72px;height:72px;object-fit:contain;" />
					<h2 id="titre-modal-retour-eleves-success" class="h4 mb-2">Succès</h2>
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
	<div id="modal-retour-eleves-error" class="educanet-modal educanet-modal--visible" role="dialog" aria-modal="true" aria-labelledby="titre-modal-retour-eleves-error">
		<a href="${qbase}" class="educanet-modal__scrim" aria-label="Fermer la fenêtre"></a>
		<div class="educanet-modal__panel bg-white" style="max-width:min(30rem,95vw);">
			<a href="${qbase}" class="educanet-modal__close" aria-label="Fermer">&times;</a>
			<div class="card border-0 mb-0">
				<div class="card-body p-4 text-center">
					<img src="${ctx}/resources/img/pasvalide.webp" alt="Pas validé" style="width:72px;height:72px;object-fit:contain;" />
					<h2 id="titre-modal-retour-eleves-error" class="h4 mb-2">Attention</h2>
					<p class="text-muted mb-4">${errorMessage}</p>
					<div class="d-flex justify-content-center gap-2 flex-wrap">
						<a class="btn btn-primary px-4" href="${qbase}">OK</a>
					</div>
				</div>
			</div>
		</div>
	</div>
</c:if>

<c:forEach items="${eleves}" var="e">
	<div id="modal-detail-eleve-${e.id}" class="educanet-modal" role="dialog" aria-modal="true" aria-labelledby="titre-modal-detail-eleve-${e.id}">
		<a href="${qbase}" class="educanet-modal__scrim" aria-label="Fermer la fenêtre"></a>
		<div class="educanet-modal__panel bg-white" style="max-width:min(42rem,95vw);">
			<a href="${qbase}" class="educanet-modal__close" aria-label="Fermer">&times;</a>
			<div class="card border-0 mb-0">
				<div class="card-header border-0 pb-0 pt-3 px-3">
					<h2 id="titre-modal-detail-eleve-${e.id}" class="h5 mb-0 pe-4">Détails de l'élève</h2>
					<p class="small text-muted mb-0 mt-1">Informations générales uniquement.</p>
				</div>
				<div class="card-body pt-3">
					<div class="row g-3">
						<div class="col-md-6">
							<label class="form-label text-muted mb-1">Matricule</label>
							<div class="fw-semibold"><c:out value="${e.matricule}" /></div>
						</div>
						<div class="col-md-6">
							<label class="form-label text-muted mb-1">Nom complet</label>
							<div class="fw-semibold"><c:out value="${e.nom} ${e.prenom}" /></div>
						</div>
						<div class="col-md-6">
							<label class="form-label text-muted mb-1">Sexe</label>
							<div><c:out value="${e.sexe}" /></div>
						</div>
						<div class="col-md-6">
							<label class="form-label text-muted mb-1">Date de naissance</label>
							<div><c:out value="${e.dateNaissance}" /></div>
						</div>
						<div class="col-md-6">
							<label class="form-label text-muted mb-1">Classe</label>
							<div><c:out value="${e.classeNom}" /></div>
						</div>
						<div class="col-md-6">
							<label class="form-label text-muted mb-1">Niveau</label>
							<div><c:out value="${e.niveauNom}" /></div>
						</div>
						<div class="col-md-6">
							<label class="form-label text-muted mb-1">Numéro parent</label>
							<div><c:out value="${e.numeroParent}" /></div>
						</div>
						<div class="col-md-6">
							<label class="form-label text-muted mb-1">Email parent</label>
							<div><c:out value="${e.emailParent}" /></div>
						</div>
					</div>
					<div class="d-flex justify-content-end pt-3">
						<a class="btn btn-primary" href="${qbase}">Fermer</a>
					</div>
				</div>
			</div>
		</div>
	</div>
</c:forEach>

<c:forEach items="${eleves}" var="e">
	<div id="modal-supprimer-eleve-${e.id}" class="educanet-modal" role="dialog" aria-modal="true" aria-labelledby="titre-modal-supprimer-eleve-${e.id}">
		<a href="${qbase}" class="educanet-modal__scrim" aria-label="Fermer la fenêtre"></a>
		<div class="educanet-modal__panel bg-white" style="max-width:min(34rem,95vw);">
			<a href="${qbase}" class="educanet-modal__close" aria-label="Fermer">&times;</a>
			<div class="card border-0 mb-0">
				<div class="card-body p-4">
					<h2 id="titre-modal-supprimer-eleve-${e.id}" class="h5 mb-2">Confirmer la suppression</h2>
					<p class="text-muted mb-4">Voulez-vous vraiment supprimer cet élève ?</p>
					<div class="d-flex justify-content-end gap-2 flex-wrap">
						<a class="btn btn-outline-secondary" href="${qbase}">Annuler</a>
						<form method="post" action="${ctx}/gestion-eleves/delete" class="d-inline">
							<input type="hidden" name="id" value="${e.id}"/>
							<button class="btn btn-danger" type="submit">Supprimer</button>
						</form>
					</div>
				</div>
			</div>
		</div>
	</div>
</c:forEach>

<div id="modal-modifier-eleve" class="educanet-modal" role="dialog" aria-modal="true" aria-labelledby="titre-modal-modifier-eleve">
	<a href="${qbase}" class="educanet-modal__scrim" aria-label="Fermer la fenêtre"></a>
	<div class="educanet-modal__panel bg-white educanet-modal__panel--wide" style="width:50vw;max-width:50vw;max-height:68vh;box-sizing:border-box;display:flex;flex-direction:column;">
		<a href="${qbase}" class="educanet-modal__close" aria-label="Fermer">&times;</a>
		<div class="card border-0 mb-0" style="display:flex;flex-direction:column;min-height:0;flex:1;">
			<div class="card-header border-0 pb-0 pt-3 px-3" style="flex-shrink:0;">
				<h2 id="titre-modal-modifier-eleve" class="h5 mb-0 pe-4">Modifier l’élève</h2>
				<p class="small text-muted mb-0 mt-1">Choisissez le niveau puis la classe, puis les informations.</p>
			</div>
			<div class="card-body pt-3" style="flex:1;min-height:0;overflow-y:auto;overflow-x:hidden;">
				<c:choose>
					<c:when test="${not empty eleveForm.id}">
						<form method="post" action="${ctx}/gestion-eleves/update" class="row g-3" style="margin-left:0;margin-right:0;">
							<input type="hidden" name="id" value="${eleveForm.id}"/>
							<input type="hidden" name="classeId" value="${modalEditClasseId}"/>
							<div class="col-md-6" style="box-sizing:border-box;">
								<label class="form-label" for="edit-eleve-niveau-id">Niveau</label>
								<select id="edit-eleve-niveau-id" class="form-select" name="editNiveauId" form="eleve-edit-filtres" required onchange="this.form.requestSubmit()" style="width:100%;">
									<option value="">—</option>
									<c:forEach items="${niveaux}" var="n">
										<option value="${n.id}" <c:if test="${modalEditNiveauId == n.id}">selected="selected"</c:if>>${n.nom}</option>
									</c:forEach>
								</select>
							</div>
							<div class="col-md-6" style="box-sizing:border-box;">
								<label class="form-label" for="edit-eleve-classe-id">Classe</label>
								<select id="edit-eleve-classe-id" class="form-select" name="editClasseId" form="eleve-edit-filtres" <c:if test="${empty modalEditNiveauId}">disabled="disabled"</c:if> onchange="this.form.requestSubmit()" style="width:100%;">
									<option value="" <c:if test="${empty modalEditClasseId}">selected="selected"</c:if>>Choisir une classe</option>
									<c:forEach items="${classesModalEdit}" var="cl">
										<option value="${cl.id}" <c:if test="${modalEditClasseId == cl.id}">selected="selected"</c:if>>${cl.nom}</option>
									</c:forEach>
								</select>
							</div>
							<c:if test="${empty modalEditNiveauId}">
								<div class="col-12" style="width:100%;"><p class="text-muted small mb-0">Sélectionnez d’abord un niveau puis une classe.</p></div>
							</c:if>
							<div class="col-md-6" style="box-sizing:border-box;">
								<label class="form-label" for="edit-matricule-eleve">Matricule</label>
								<input id="edit-matricule-eleve" class="form-control bg-light" name="matricule" value="${eleveForm.matricule}" data-original="${eleveForm.matricule}" autocomplete="off" readonly="readonly" style="width:100%;"/>
								<div class="form-text">Le matricule ne peut pas être modifié.</div>
							</div>
							<div class="col-md-6" style="box-sizing:border-box;">
								<label class="form-label" for="edit-naissance-eleve">Date de naissance</label>
								<input id="edit-naissance-eleve" type="date" class="form-control" name="dateNaissance" value="${eleveForm.dateNaissance}" max="${maxEleveDateNaissance}" style="width:100%;" />
							</div>
							<div class="col-md-6" style="box-sizing:border-box;">
								<label class="form-label" for="edit-nom-eleve">Nom</label>
								<input id="edit-nom-eleve" class="form-control" name="nom" value="${eleveForm.nom}" required autocomplete="off" style="width:100%;"/>
							</div>
							<div class="col-md-6" style="box-sizing:border-box;">
								<label class="form-label" for="edit-prenom-eleve">Prénom</label>
								<input id="edit-prenom-eleve" class="form-control" name="prenom" value="${eleveForm.prenom}" required autocomplete="off" style="width:100%;"/>
							</div>
							<div class="col-md-6" style="box-sizing:border-box;">
								<label class="form-label" for="edit-numero-parent-eleve">N° téléphone parent</label>
								<input id="edit-numero-parent-eleve" class="form-control" name="numeroParent" value="${eleveForm.numeroParent}" data-original="${eleveForm.numeroParent}" maxlength="8" autocomplete="tel" inputmode="numeric" pattern="(5[0-9]|2[0-9]|9[0-9])[0-9]{6}" placeholder="ex. 20123456" style="width:100%;"/>
								<div class="invalid-feedback">Numéro invalide (8 chiffres, débute par 50-59, 20-29 ou 90-99).</div>
							</div>
							<div class="col-md-6" style="box-sizing:border-box;">
								<label class="form-label" for="edit-password-parent-eleve">Mot de passe parent (connexion espace parent)</label>
								<input id="edit-password-parent-eleve" type="password" class="form-control" name="passwordParent" value="" maxlength="120" autocomplete="new-password" placeholder="Laisser vide pour ne pas changer" style="width:100%;"/>
								<div class="form-text">Un même mot de passe est stocké sur chaque fiche élève partageant ce numéro (connexion parent : numéro + mot de passe). Si le numéro existe déjà, le mot de passe actuel est conservé (champ désactivé) ; le parent peut le changer depuis son profil pour tout le monde.</div>
							</div>
							<div class="col-md-6" style="box-sizing:border-box;">
								<label class="form-label" for="edit-email-parent-eleve">Email parent</label>
								<input id="edit-email-parent-eleve" type="email" class="form-control" name="emailParent" value="${eleveForm.emailParent}" maxlength="160" autocomplete="email" placeholder="ex. parent@mail.com" style="width:100%;"/>
							</div>
							<div class="col-md-6" style="box-sizing:border-box;">
								<label class="form-label" for="edit-sexe-eleve">Sexe</label>
								<select id="edit-sexe-eleve" class="form-select" name="sexe" style="width:100%;">
									<option value="">Choisir</option>
									<option value="M" <c:if test="${eleveForm.sexe == 'M'}">selected="selected"</c:if>>Masculin</option>
									<option value="F" <c:if test="${eleveForm.sexe == 'F'}">selected="selected"</c:if>>Féminin</option>
								</select>
							</div>
							<div class="col-12 d-flex gap-2 justify-content-end flex-wrap pt-2" style="width:100%;">
								<a class="btn btn-outline-secondary" href="${qbase}">Annuler</a>
								<button class="btn btn-primary" type="submit" <c:if test="${empty modalEditClasseId}">disabled="disabled"</c:if>>Enregistrer</button>
							</div>
						</form>
						<form id="eleve-edit-filtres" method="get" action="${ctx}/gestion-eleves#modal-modifier-eleve" class="d-none">
							<input type="hidden" name="edit" value="${eleveForm.id}" />
							<input type="hidden" name="niveauId" value="${param.niveauId}" />
							<input type="hidden" name="classeId" value="${param.classeId}" />
							<input type="hidden" name="q" value="${param.q}" />
							<input type="hidden" name="editMatricule" value="${eleveForm.matricule}" />
							<input type="hidden" name="editDateNaissance" value="${eleveForm.dateNaissance}" />
							<input type="hidden" name="editNom" value="${eleveForm.nom}" />
							<input type="hidden" name="editPrenom" value="${eleveForm.prenom}" />
							<input type="hidden" name="editNumeroParent" value="${eleveForm.numeroParent}" />
							<input type="hidden" name="editEmailParent" value="${eleveForm.emailParent}" />
							<input type="hidden" name="editSexe" value="${eleveForm.sexe}" />
						</form>
					</c:when>
					<c:otherwise>
						<p class="text-muted small mb-0">Choisissez un élève à modifier dans le tableau.</p>
					</c:otherwise>
				</c:choose>
			</div>
		</div>
	</div>
</div>

<div id="modal-nouvel-eleve" class="educanet-modal" role="dialog" aria-modal="true" aria-labelledby="titre-modal-nouvel-eleve">
	<a href="${qbase}" class="educanet-modal__scrim" aria-label="Fermer la fenêtre"></a>
	<div class="educanet-modal__panel bg-white educanet-modal__panel--wide" style="width:50vw;max-width:50vw;max-height:68vh;box-sizing:border-box;display:flex;flex-direction:column;">
		<a href="${qbase}" class="educanet-modal__close" aria-label="Fermer">&times;</a>
		<div class="card border-0 mb-0" style="display:flex;flex-direction:column;min-height:0;flex:1;">
			<div class="card-header border-0 pb-0 pt-3 px-3" style="flex-shrink:0;">
				<h2 id="titre-modal-nouvel-eleve" class="h5 mb-0 pe-4">Nouvel élève</h2>
				<p class="small text-muted mb-0 mt-1">Choisissez le niveau puis la classe, puis l’identité.</p>
			</div>
			<div class="card-body pt-3" style="flex:1;min-height:0;overflow-y:auto;overflow-x:hidden;">
				<form method="post" action="${ctx}/gestion-eleves/create" class="row g-3" style="margin-left:0;margin-right:0;">
					<input type="hidden" name="classeId" value="${modalAddClasseId}"/>
					<div class="col-md-6" style="box-sizing:border-box;">
						<label class="form-label" for="modal-eleve-niveau-id">Niveau</label>
						<select id="modal-eleve-niveau-id" class="form-select" name="addNiveauId" form="eleve-add-filtres" required onchange="this.form.requestSubmit()" style="width:100%;">
							<option value="">—</option>
							<c:forEach items="${niveaux}" var="n">
								<option value="${n.id}" <c:if test="${modalAddNiveauId == n.id}">selected="selected"</c:if>>${n.nom}</option>
							</c:forEach>
						</select>
					</div>
					<div class="col-md-6" style="box-sizing:border-box;">
						<label class="form-label" for="modal-eleve-classe-id">Classe</label>
						<select id="modal-eleve-classe-id" class="form-select" name="addClasseId" form="eleve-add-filtres" <c:if test="${empty modalAddNiveauId}">disabled="disabled"</c:if> onchange="this.form.requestSubmit()" style="width:100%;">
							<option value="" <c:if test="${empty modalAddClasseId}">selected="selected"</c:if>>Choisir une classe</option>
							<c:forEach items="${classesModalAdd}" var="cl">
								<option value="${cl.id}" <c:if test="${modalAddClasseId == cl.id}">selected="selected"</c:if>>${cl.nom}</option>
							</c:forEach>
						</select>
					</div>
					<c:if test="${empty modalAddNiveauId}">
						<div class="col-12" style="width:100%;"><p class="text-muted small mb-0">Sélectionnez d’abord un niveau puis une classe.</p></div>
					</c:if>
					<div class="col-md-6" style="box-sizing:border-box;">
						<label class="form-label" for="modal-matricule-eleve">Matricule</label>
						<input id="modal-matricule-eleve" class="form-control" name="matricule" value="${modalAddMatricule}" autocomplete="off" style="width:100%;"/>
						<div class="invalid-feedback">Ce matricule existe déjà, il faut changer.</div>
					</div>
					<div class="col-md-6" style="box-sizing:border-box;">
						<label class="form-label" for="modal-naissance-eleve">Date de naissance</label>
						<input id="modal-naissance-eleve" type="date" class="form-control" name="dateNaissance" value="${modalAddDateNaissance}" max="${maxEleveDateNaissance}" style="width:100%;" />
					</div>
					<div class="col-md-6" style="box-sizing:border-box;">
						<label class="form-label" for="modal-nom-eleve">Nom</label>
						<input id="modal-nom-eleve" class="form-control" name="nom" value="${modalAddNom}" required autocomplete="off" style="width:100%;"/>
					</div>
					<div class="col-md-6" style="box-sizing:border-box;">
						<label class="form-label" for="modal-prenom-eleve">Prénom</label>
						<input id="modal-prenom-eleve" class="form-control" name="prenom" value="${modalAddPrenom}" required autocomplete="off" style="width:100%;"/>
					</div>
					<div class="col-md-6" style="box-sizing:border-box;">
						<label class="form-label" for="modal-numero-parent-eleve">N° téléphone parent</label>
						<input id="modal-numero-parent-eleve" class="form-control" name="numeroParent" value="${modalAddNumeroParent}" data-original="" maxlength="8" autocomplete="tel" inputmode="numeric" pattern="(5[0-9]|2[0-9]|9[0-9])[0-9]{6}" placeholder="ex. 20123456" style="width:100%;"/>
						<div class="invalid-feedback">Numéro invalide (8 chiffres, débute par 50-59, 20-29 ou 90-99).</div>
					</div>
					<div class="col-md-6" style="box-sizing:border-box;">
						<label class="form-label" for="modal-password-parent-eleve">Mot de passe parent</label>
						<input id="modal-password-parent-eleve" type="password" class="form-control" name="passwordParent" value="" maxlength="120" autocomplete="new-password" placeholder="Pour l’espace parent (téléphone + mot de passe)" style="width:100%;"/>
						<div class="form-text">Obligatoire seulement pour un numéro jamais enregistré. Si le numéro existe déjà, le même mot de passe que les autres enfants de ce parent est réutilisé (saisie désactivée).</div>
					</div>
					<div class="col-md-6" style="box-sizing:border-box;">
						<label class="form-label" for="modal-email-parent-eleve">Email parent</label>
						<input id="modal-email-parent-eleve" type="email" class="form-control" name="emailParent" value="${modalAddEmailParent}" maxlength="160" autocomplete="email" placeholder="ex. parent@mail.com" style="width:100%;"/>
					</div>
					<div class="col-md-6" style="box-sizing:border-box;">
						<label class="form-label" for="modal-sexe-eleve">Sexe</label>
						<select id="modal-sexe-eleve" class="form-select" name="sexe" style="width:100%;">
							<option value="" <c:if test="${empty modalAddSexe}">selected="selected"</c:if>>Choisir</option>
							<option value="M" <c:if test="${modalAddSexe == 'M'}">selected="selected"</c:if>>Masculin</option>
							<option value="F" <c:if test="${modalAddSexe == 'F'}">selected="selected"</c:if>>Féminin</option>
						</select>
					</div>
					<div class="col-12 d-flex gap-2 justify-content-end flex-wrap pt-2" style="width:100%;">
						<a class="btn btn-outline-secondary" href="${qbase}">Annuler</a>
						<button class="btn btn-primary" type="submit" <c:if test="${empty modalAddClasseId}">disabled="disabled"</c:if>>Enregistrer</button>
					</div>
				</form>
				<form id="eleve-add-filtres" method="get" action="${ctx}/gestion-eleves#modal-nouvel-eleve" class="d-none">
					<input type="hidden" name="niveauId" value="${param.niveauId}" />
					<input type="hidden" name="classeId" value="${param.classeId}" />
					<input type="hidden" name="q" value="${param.q}" />
					<input type="hidden" name="addMatricule" value="${modalAddMatricule}" />
					<input type="hidden" name="addDateNaissance" value="${modalAddDateNaissance}" />
					<input type="hidden" name="addNom" value="${modalAddNom}" />
					<input type="hidden" name="addPrenom" value="${modalAddPrenom}" />
					<input type="hidden" name="addNumeroParent" value="${modalAddNumeroParent}" />
					<input type="hidden" name="addEmailParent" value="${modalAddEmailParent}" />
					<input type="hidden" name="addSexe" value="${modalAddSexe}" />
				</form>
			</div>
		</div>
	</div>
</div>

<%@ include file="layout/app-admin-close.jsp" %>
<%@ include file="layout/app-common-scripts.jsp" %>
<script>
	(function() {
		const csvMatricules = "${eleveExistingMatriculesCsv}";
		const csvParentPhones = "${eleveExistingParentPhonesCsv}";
		const existingMatricules = new Set(
			csvMatricules
				.split(",")
				.map(v => v.trim().toLowerCase())
				.filter(v => v.length > 0)
		);
		const existingParentPhones = new Set(
			csvParentPhones
				.split(",")
				.map(v => (v || "").replace(/\s+/g, "").trim())
				.filter(v => v.length > 0)
		);

		function validateMatriculeInput(input) {
			if (!input) return true;
			const value = (input.value || "").trim().toLowerCase();
			const originalValue = (input.getAttribute("data-original") || "").trim().toLowerCase();
			const isDuplicate = value.length > 0 && value !== originalValue && existingMatricules.has(value);
			if (isDuplicate) {
				input.classList.add("is-invalid");
			} else {
				input.classList.remove("is-invalid");
			}
			return !isDuplicate;
		}

		function bindMatriculeValidation(inputId) {
			const input = document.getElementById(inputId);
			if (!input) return;
			const form = input.closest("form");
			input.addEventListener("input", function() {
				validateMatriculeInput(input);
			});
			if (!form) return;
			form.addEventListener("submit", function(e) {
				if (!validateMatriculeInput(input)) {
					e.preventDefault();
					input.focus();
				}
			});
		}

		bindMatriculeValidation("modal-matricule-eleve");
		bindMatriculeValidation("edit-matricule-eleve");

		function normalizePhone(value) {
			return (value || "").replace(/\s+/g, "").trim();
		}

		function isValidParentPhoneFormat(value) {
			if (!value || value.length === 0) return true;
			return /^(5[0-9]|2[0-9]|9[0-9])[0-9]{6}$/.test(value);
		}

		function validateParentPhoneAndPassword(phoneInputId, passwordInputId) {
			const phoneInput = document.getElementById(phoneInputId);
			const passwordInput = document.getElementById(passwordInputId);
			if (!phoneInput || !passwordInput) return;

			const sync = function() {
				const value = normalizePhone(phoneInput.value);
				const original = normalizePhone(phoneInput.getAttribute("data-original") || "");
				const invalidFormat = !isValidParentPhoneFormat(value);
				/* Plusieurs élèves peuvent partager le même numéro : le numéro reste valide visuellement. */
				const phoneAlreadyUsed = value.length > 0 && value !== original && existingParentPhones.has(value);
				if (invalidFormat) {
					phoneInput.classList.add("is-invalid");
					phoneInput.setCustomValidity("Numéro invalide (8 chiffres, débute par 50-59, 20-29 ou 90-99).");
					passwordInput.value = "";
					passwordInput.disabled = true;
					passwordInput.setAttribute("placeholder", "Numéro invalide");
					passwordInput.removeAttribute("required");
				} else if (phoneAlreadyUsed) {
					phoneInput.classList.remove("is-invalid");
					phoneInput.setCustomValidity("");
					passwordInput.value = "";
					passwordInput.disabled = true;
					passwordInput.setAttribute("placeholder", "Numéro déjà utilisé : mot de passe non modifiable ici");
					passwordInput.removeAttribute("required");
				} else {
					phoneInput.classList.remove("is-invalid");
					phoneInput.setCustomValidity("");
					passwordInput.disabled = false;
					passwordInput.setAttribute("placeholder", passwordInput.id === "modal-password-parent-eleve"
						? "Pour l’espace parent (téléphone + mot de passe)"
						: "Laisser vide pour ne pas changer");
					if (value.length > 0 && value !== original) {
						passwordInput.setAttribute("required", "required");
					} else {
						passwordInput.removeAttribute("required");
					}
				}
			};

			phoneInput.addEventListener("input", sync);
			phoneInput.addEventListener("change", sync);
			passwordInput.addEventListener("focus", function() {
				if (passwordInput.disabled) {
					phoneInput.focus();
				}
			});
			sync();
		}

		validateParentPhoneAndPassword("modal-numero-parent-eleve", "modal-password-parent-eleve");
		validateParentPhoneAndPassword("edit-numero-parent-eleve", "edit-password-parent-eleve");

		function bindMirror(sourceId, targetFormId, targetName) {
			const source = document.getElementById(sourceId);
			const form = document.getElementById(targetFormId);
			if (!source || !form) return;
			const target = form.querySelector('input[name="' + targetName + '"]');
			if (!target) return;
			const sync = function() { target.value = source.value || ""; };
			source.addEventListener("input", sync);
			source.addEventListener("change", sync);
			sync();
		}

		bindMirror("modal-matricule-eleve", "eleve-add-filtres", "addMatricule");
		bindMirror("modal-naissance-eleve", "eleve-add-filtres", "addDateNaissance");
		bindMirror("modal-nom-eleve", "eleve-add-filtres", "addNom");
		bindMirror("modal-prenom-eleve", "eleve-add-filtres", "addPrenom");
		bindMirror("modal-numero-parent-eleve", "eleve-add-filtres", "addNumeroParent");
		bindMirror("modal-email-parent-eleve", "eleve-add-filtres", "addEmailParent");
		bindMirror("modal-sexe-eleve", "eleve-add-filtres", "addSexe");

		bindMirror("edit-matricule-eleve", "eleve-edit-filtres", "editMatricule");
		bindMirror("edit-naissance-eleve", "eleve-edit-filtres", "editDateNaissance");
		bindMirror("edit-nom-eleve", "eleve-edit-filtres", "editNom");
		bindMirror("edit-prenom-eleve", "eleve-edit-filtres", "editPrenom");
		bindMirror("edit-numero-parent-eleve", "eleve-edit-filtres", "editNumeroParent");
		bindMirror("edit-email-parent-eleve", "eleve-edit-filtres", "editEmailParent");
		bindMirror("edit-sexe-eleve", "eleve-edit-filtres", "editSexe");
	})();
</script>
</body>
</html>
