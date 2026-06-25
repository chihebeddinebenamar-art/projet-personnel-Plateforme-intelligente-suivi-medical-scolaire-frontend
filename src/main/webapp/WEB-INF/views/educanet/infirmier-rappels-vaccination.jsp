<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="../layout/app-infirmier-open.jsp" %>
<c:set var="ctx" value="${pageContext.request.contextPath}" />
<c:set var="qbase" value="${ctx}/infirmier/rappels-vaccination" />

<div class="w-100 py-3">
	<div class="d-flex justify-content-between mb-3 flex-wrap gap-2">
		<h1 class="h3 mb-0">${pageTitle}</h1>
		<a class="btn btn-educanet-add" href="${qbase}#modal-nouveau-rappel">Nouveau rappel</a>
	</div>

	<div class="table-responsive shadow-sm rounded bg-white">
		<table class="table table-striped mb-0">
			<thead><tr><th>Date</th><th>Type</th><th>Niveau</th><th>Classes</th><th>Remarque</th><th></th></tr></thead>
			<tbody>
				<c:forEach items="${rappels}" var="r">
					<tr>
						<td>${r.datePrevue}</td>
						<td>${r.typeVaccinNom}</td>
						<td>
							<c:choose>
								<c:when test="${empty r.classes}">—</c:when>
								<c:otherwise>
									<c:set var="niveauxTxtTable" value="" scope="page"/>
									<c:forEach items="${r.classes}" var="cl" varStatus="stOuter">
										<c:if test="${not empty cl.niveauNom}">
											<c:set var="nivDupTable" value="false"/>
											<c:forEach items="${r.classes}" var="innerCl" varStatus="stInner">
												<c:if test="${stInner.index lt stOuter.index and innerCl.niveauNom eq cl.niveauNom}">
													<c:set var="nivDupTable" value="true"/>
												</c:if>
											</c:forEach>
											<c:if test="${not nivDupTable}">
												<c:choose>
													<c:when test="${empty niveauxTxtTable}"><c:set var="niveauxTxtTable" value="${cl.niveauNom}" scope="page"/></c:when>
													<c:otherwise><c:set var="niveauxTxtTable" value="${niveauxTxtTable}, ${cl.niveauNom}" scope="page"/></c:otherwise>
												</c:choose>
											</c:if>
										</c:if>
									</c:forEach>
									<c:choose>
										<c:when test="${empty niveauxTxtTable}">—</c:when>
										<c:otherwise><c:out value="${niveauxTxtTable}"/></c:otherwise>
									</c:choose>
								</c:otherwise>
							</c:choose>
						</td>
						<td>
							<c:forEach items="${r.classes}" var="cl" varStatus="st">${cl.nom}<c:if test="${not st.last}">, </c:if></c:forEach>
						</td>
						<td>${r.remarque}</td>
						<td class="text-nowrap">
							<a class="btn btn-sm btn-outline-info" href="${qbase}#modal-detail-rappel-${r.id}">Détails</a>
							<a class="btn btn-sm btn-outline-primary" href="${ctx}/infirmier/rappels-vaccination?edit=${r.id}#modal-edit-rappel">Modifier</a>
							<a class="btn btn-sm btn-outline-danger" href="${qbase}#modal-supprimer-rappel-${r.id}">Supprimer</a>
						</td>
					</tr>
				</c:forEach>
			</tbody>
		</table>
	</div>
</div>

<c:if test="${not empty successMessage}">
	<div id="modal-retour-rappel-success" class="educanet-modal educanet-modal--visible" role="dialog" aria-modal="true" aria-labelledby="titre-modal-retour-rappel-success">
		<a href="${qbase}" class="educanet-modal__scrim" aria-label="Fermer la fenêtre"></a>
		<div class="educanet-modal__panel bg-white" style="max-width:min(30rem,95vw);">
			<a href="${qbase}" class="educanet-modal__close" aria-label="Fermer">&times;</a>
			<div class="card border-0 mb-0">
				<div class="card-body p-4 text-center">
					<img src="${ctx}/resources/img/valider.webp" alt="Validé" style="width:72px;height:72px;object-fit:contain;" />
					<h2 id="titre-modal-retour-rappel-success" class="h4 mb-2">Succès</h2>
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
	<div id="modal-retour-rappel-error" class="educanet-modal educanet-modal--visible" role="dialog" aria-modal="true" aria-labelledby="titre-modal-retour-rappel-error">
		<a href="${qbase}" class="educanet-modal__scrim" aria-label="Fermer la fenêtre"></a>
		<div class="educanet-modal__panel bg-white" style="max-width:min(30rem,95vw);">
			<a href="${qbase}" class="educanet-modal__close" aria-label="Fermer">&times;</a>
			<div class="card border-0 mb-0">
				<div class="card-body p-4 text-center">
					<img src="${ctx}/resources/img/pasvalide.webp" alt="Pas validé" style="width:72px;height:72px;object-fit:contain;" />
					<h2 id="titre-modal-retour-rappel-error" class="h4 mb-2">Attention</h2>
					<p class="text-muted mb-4">${errorMessage}</p>
					<div class="d-flex justify-content-center gap-2 flex-wrap">
						<a class="btn btn-primary px-4" href="${qbase}">OK</a>
					</div>
				</div>
			</div>
		</div>
	</div>
</c:if>

<c:forEach items="${rappels}" var="r">
	<div id="modal-detail-rappel-${r.id}" class="educanet-modal" role="dialog" aria-modal="true" aria-labelledby="titre-modal-detail-rappel-${r.id}">
		<a href="${qbase}" class="educanet-modal__scrim" aria-label="Fermer la fenêtre"></a>
		<div class="educanet-modal__panel bg-white" style="max-width:min(44rem,95vw);">
			<a href="${qbase}" class="educanet-modal__close" aria-label="Fermer">&times;</a>
			<div class="card border-0 mb-0">
				<div class="card-header border-0 pb-0 pt-3 px-3">
					<h2 id="titre-modal-detail-rappel-${r.id}" class="h5 mb-0 pe-4">Détails du rappel</h2>
					<p class="small text-muted mb-0 mt-1">Informations du rappel sélectionné.</p>
				</div>
				<div class="card-body pt-3">
					<div class="row g-3">
						<div class="col-md-4">
							<label class="form-label text-muted mb-1">Date prévue</label>
							<div class="fw-semibold"><c:out value="${r.datePrevue}" /></div>
						</div>
						<div class="col-md-8">
							<label class="form-label text-muted mb-1">Type de vaccin</label>
							<div class="fw-semibold"><c:out value="${r.typeVaccinNom}" /></div>
						</div>
						<div class="col-12">
							<div class="row g-2 align-items-start">
								<div class="col-6">
									<label class="form-label text-muted mb-1 small" style="margin-bottom:0.125rem;">Niveau</label>
									<div class="fw-semibold" style="width:100%;box-sizing:border-box;min-height:2.75rem;max-height:min(5.5rem,28vh);margin:0;padding:0.3rem 0.5rem;border:1px solid #dee2e6;border-radius:0.35rem;background-color:#f8f9fa;font-size:0.8125rem;line-height:1.35;overflow-y:auto;overflow-x:hidden;">
										<c:choose>
											<c:when test="${empty r.classes}">—</c:when>
											<c:otherwise>
												<c:set var="niveauxTxtModal" value="" scope="page"/>
												<c:forEach items="${r.classes}" var="cl" varStatus="stOuter">
													<c:if test="${not empty cl.niveauNom}">
														<c:set var="nivDupModal" value="false"/>
														<c:forEach items="${r.classes}" var="innerCl" varStatus="stInner">
															<c:if test="${stInner.index lt stOuter.index and innerCl.niveauNom eq cl.niveauNom}">
																<c:set var="nivDupModal" value="true"/>
															</c:if>
														</c:forEach>
														<c:if test="${not nivDupModal}">
															<c:choose>
																<c:when test="${empty niveauxTxtModal}"><c:set var="niveauxTxtModal" value="${cl.niveauNom}" scope="page"/></c:when>
																<c:otherwise><c:set var="niveauxTxtModal" value="${niveauxTxtModal}, ${cl.niveauNom}" scope="page"/></c:otherwise>
															</c:choose>
														</c:if>
													</c:if>
												</c:forEach>
												<c:choose>
													<c:when test="${empty niveauxTxtModal}">—</c:when>
													<c:otherwise><c:out value="${niveauxTxtModal}"/></c:otherwise>
												</c:choose>
											</c:otherwise>
										</c:choose>
									</div>
								</div>
								<div class="col-6">
									<label class="form-label text-muted mb-1 small" style="margin-bottom:0.125rem;">Classes concernées</label>
									<div style="width:100%;box-sizing:border-box;min-height:2.75rem;max-height:min(5.5rem,28vh);margin:0;padding:0.3rem 0.5rem;border:1px solid #dee2e6;border-radius:0.35rem;background-color:#f8f9fa;font-size:0.8125rem;line-height:1.35;white-space:normal;overflow-y:auto;overflow-x:hidden;">
										<c:choose>
											<c:when test="${empty r.classes}">—</c:when>
											<c:otherwise>
												<c:forEach items="${r.classes}" var="cl" varStatus="st">
													<c:out value="${cl.nom}" /><c:if test="${not empty cl.niveauNom}"> (<c:out value="${cl.niveauNom}" />)</c:if><c:if test="${not st.last}"><br /></c:if>
												</c:forEach>
											</c:otherwise>
										</c:choose>
									</div>
								</div>
							</div>
						</div>
						<div class="col-12">
							<label class="form-label text-muted mb-1">Remarque</label>
							<div>
								<c:choose>
									<c:when test="${empty r.remarque}">—</c:when>
									<c:otherwise><c:out value="${r.remarque}" /></c:otherwise>
								</c:choose>
							</div>
						</div>
					</div>
					<div class="d-flex justify-content-end gap-2 flex-wrap pt-4">
						<a class="btn btn-outline-secondary" href="${qbase}">Fermer</a>
						<a class="btn btn-primary" href="${ctx}/infirmier/rappels-vaccination?edit=${r.id}#modal-edit-rappel">Modifier</a>
					</div>
				</div>
			</div>
		</div>
	</div>
</c:forEach>

<c:forEach items="${rappels}" var="r">
	<div id="modal-supprimer-rappel-${r.id}" class="educanet-modal" role="dialog" aria-modal="true" aria-labelledby="titre-modal-supprimer-rappel-${r.id}">
		<a href="${qbase}" class="educanet-modal__scrim" aria-label="Fermer la fenêtre"></a>
		<div class="educanet-modal__panel bg-white" style="max-width:min(34rem,95vw);">
			<a href="${qbase}" class="educanet-modal__close" aria-label="Fermer">&times;</a>
			<div class="card border-0 mb-0">
				<div class="card-body p-4">
					<h2 id="titre-modal-supprimer-rappel-${r.id}" class="h5 mb-2">Confirmer la suppression</h2>
					<p class="text-muted mb-4">Voulez-vous vraiment supprimer ce rappel ?</p>
					<div class="d-flex justify-content-end gap-2 flex-wrap">
						<a class="btn btn-outline-secondary" href="${qbase}">Annuler</a>
						<form method="post" action="${ctx}/infirmier/rappels-vaccination/delete" class="d-inline">
							<input type="hidden" name="id" value="${r.id}"/>
							<button class="btn btn-danger" type="submit">Supprimer</button>
						</form>
					</div>
				</div>
			</div>
		</div>
	</div>
</c:forEach>

<div id="modal-edit-rappel" class="educanet-modal" role="dialog" aria-modal="true" aria-labelledby="titre-modal-edit-rappel">
	<a href="${qbase}" class="educanet-modal__scrim" aria-label="Fermer la fenêtre"></a>
	<div class="educanet-modal__panel bg-white">
		<a href="${qbase}" class="educanet-modal__close" aria-label="Fermer">&times;</a>
		<div class="card border-0 mb-0">
			<div class="card-header border-0 pb-0 pt-3 px-3">
				<h2 id="titre-modal-edit-rappel" class="h5 mb-0 pe-4">Modifier un rappel</h2>
				<p class="small text-muted mb-0 mt-1">Niveau, classes concernées (plusieurs possibles), puis enregistrement.</p>
			</div>
			<div class="card-body pt-3">
				<c:choose>
					<c:when test="${not empty rappelEditId}">
						<form method="post" action="${ctx}/infirmier/rappels-vaccination/update" class="row g-3">
							<input type="hidden" name="id" value="${rappelEditId}"/>
							<input type="hidden" name="editNiveauId" value="${rappelEditNiveauId}"/>
							<div class="col-md-4">
								<label class="form-label" for="edit-rapp-niveau-id">Niveau</label>
								<select id="edit-rapp-niveau-id" class="form-select" name="editNiveauId" form="rappel-edit-filtres" required onchange="this.form.requestSubmit()">
									<option value="">—</option>
									<c:forEach items="${niveaux}" var="n">
										<option value="${n.id}" <c:if test="${rappelEditNiveauId == n.id}">selected="selected"</c:if>>${n.nom}</option>
									</c:forEach>
								</select>
							</div>
							<div class="col-md-3">
								<label class="form-label">Date prévue</label>
								<input type="date" class="form-control" name="datePrevue" value="${rappelForm.datePrevue}" required />
							</div>
							<div class="col-md-5">
								<label class="form-label">Type de vaccin</label>
								<select class="form-select" name="typeVaccinId" required>
									<option value="">—</option>
									<c:forEach items="${typesVaccins}" var="tv">
										<option value="${tv.id}" <c:if test="${rappelForm.typeVaccinId == tv.id}">selected="selected"</c:if>>${tv.nom}</option>
									</c:forEach>
								</select>
							</div>
							<div class="col-12">
								<label class="form-label d-block mb-2">Classes concernées</label>
								<div class="d-flex justify-content-between align-items-center px-3 py-2 border rounded-top bg-light <c:if test='${empty rappelEditNiveauId or empty classesRappelEditModal}'>text-muted</c:if>" <c:if test="${empty rappelEditNiveauId or empty classesRappelEditModal}">aria-disabled="true"</c:if>>
									<span class="fw-semibold">
										<c:choose>
											<c:when test="${empty rappelEditNiveauId}">Choisir un niveau</c:when>
											<c:when test="${not empty classesRappelEditModal}">Classes du niveau (${classesRappelEditModal.size()})</c:when>
											<c:otherwise>Aucune classe pour ce niveau</c:otherwise>
										</c:choose>
									</span>
									<span class="small">▼</span>
								</div>
								<div class="border border-top-0 rounded-bottom p-2" style="max-height: 220px; overflow:auto;" <c:if test="${empty rappelEditNiveauId}">aria-disabled="true"</c:if>>
									<c:if test="${not empty rappelEditNiveauId and not empty classesRappelEditModal}">
										<div class="form-check mb-2">
											<input class="form-check-input" type="checkbox" id="edit-rapp-toutes-classes" name="selectAllClasses" value="true"/>
											<label class="form-check-label" for="edit-rapp-toutes-classes">Toutes les classes du niveau</label>
										</div>
										<hr class="my-2"/>
									</c:if>
									<c:forEach items="${classesRappelEditModal}" var="c">
										<div class="form-check">
											<input class="form-check-input" type="checkbox" name="classeIds" value="${c.id}" id="edit-rapp-classe-${c.id}"
												<c:forEach items="${rappelForm.classeIds}" var="sel"><c:if test="${sel eq c.id}">checked="checked"</c:if></c:forEach>
												<c:if test="${empty rappelEditNiveauId or empty classesRappelEditModal}">disabled="disabled"</c:if>/>
											<label class="form-check-label" for="edit-rapp-classe-${c.id}">
												<c:out value="${c.nom} (${c.niveauNom})"/>
											</label>
										</div>
									</c:forEach>
								</div>
								<c:if test="${empty rappelEditNiveauId}">
									<p class="text-muted small mb-0 mt-1">Sélectionnez un niveau, puis cochez une ou plusieurs classes.</p>
								</c:if>
								<c:if test="${not empty rappelEditNiveauId and empty classesRappelEditModal}">
									<p class="text-muted small mb-0 mt-1">Aucune classe pour ce niveau.</p>
								</c:if>
							</div>
							<div class="col-12">
								<label class="form-label">Remarque</label>
								<textarea class="form-control" name="remarque" rows="2">${rappelForm.remarque}</textarea>
							</div>
							<div class="col-12 d-flex gap-2 justify-content-end flex-wrap pt-2">
								<a class="btn btn-outline-secondary" href="${qbase}">Annuler</a>
								<button class="btn btn-primary" type="submit" <c:if test="${empty rappelEditNiveauId or empty classesRappelEditModal}">disabled="disabled"</c:if>>Enregistrer</button>
							</div>
						</form>
						<form id="rappel-edit-filtres" method="get" action="${ctx}/infirmier/rappels-vaccination#modal-edit-rappel" class="d-none">
							<input type="hidden" name="edit" value="${rappelEditId}" />
						</form>
					</c:when>
					<c:otherwise>
						<p class="text-muted small mb-0">Choisissez un rappel à modifier dans le tableau.</p>
					</c:otherwise>
				</c:choose>
			</div>
		</div>
	</div>
</div>

<div id="modal-nouveau-rappel" class="educanet-modal" role="dialog" aria-modal="true" aria-labelledby="titre-modal-rappel">
	<a href="${qbase}" class="educanet-modal__scrim" aria-label="Fermer la fenêtre"></a>
	<div class="educanet-modal__panel bg-white">
		<a href="${qbase}" class="educanet-modal__close" aria-label="Fermer">&times;</a>
		<div class="card border-0 mb-0">
			<div class="card-header border-0 pb-0 pt-3 px-3">
				<h2 id="titre-modal-rappel" class="h5 mb-0 pe-4">Nouveau rappel</h2>
				<p class="small text-muted mb-0 mt-1">Choisissez le niveau, puis cochez une ou plusieurs classes.</p>
			</div>
			<div class="card-body pt-3">
				<form method="post" action="${ctx}/infirmier/rappels-vaccination/create" class="row g-3">
					<input type="hidden" name="addNiveauId" value="${rappelAddNiveauId}"/>
					<div class="col-md-4">
						<label class="form-label" for="ajout-rapp-niveau-id">Niveau</label>
						<select id="ajout-rapp-niveau-id" class="form-select" name="addNiveauId" form="rappel-modal-filtres" required onchange="this.form.requestSubmit()">
							<option value="">—</option>
							<c:forEach items="${niveaux}" var="n">
								<option value="${n.id}" <c:if test="${rappelAddNiveauId == n.id}">selected="selected"</c:if>>${n.nom}</option>
							</c:forEach>
						</select>
					</div>
					<div class="col-md-3">
						<label class="form-label">Date prévue</label>
						<input type="date" class="form-control" name="datePrevue" required />
					</div>
					<div class="col-md-5">
						<label class="form-label">Type de vaccin</label>
						<select class="form-select" name="typeVaccinId" required>
							<option value="">—</option>
							<c:forEach items="${typesVaccins}" var="tv">
								<option value="${tv.id}">${tv.nom}</option>
							</c:forEach>
						</select>
					</div>
					<div class="col-12">
						<label class="form-label d-block mb-2">Classes concernées</label>
						<div class="d-flex justify-content-between align-items-center px-3 py-2 border rounded-top bg-light <c:if test='${empty rappelAddNiveauId or empty classesRappelModal}'>text-muted</c:if>" <c:if test="${empty rappelAddNiveauId or empty classesRappelModal}">aria-disabled="true"</c:if>>
							<span class="fw-semibold">
								<c:choose>
									<c:when test="${empty rappelAddNiveauId}">Choisir un niveau</c:when>
									<c:when test="${not empty classesRappelModal}">Classes du niveau (${classesRappelModal.size()})</c:when>
									<c:otherwise>Aucune classe pour ce niveau</c:otherwise>
								</c:choose>
							</span>
							<span class="small">▼</span>
						</div>
						<div class="border border-top-0 rounded-bottom p-2" style="max-height: 220px; overflow:auto;" <c:if test="${empty rappelAddNiveauId}">aria-disabled="true"</c:if>>
							<c:if test="${not empty rappelAddNiveauId and not empty classesRappelModal}">
								<div class="form-check mb-2">
									<input class="form-check-input" type="checkbox" id="ajout-rapp-toutes-classes" name="selectAllClasses" value="true"/>
									<label class="form-check-label" for="ajout-rapp-toutes-classes">Toutes les classes du niveau</label>
								</div>
								<hr class="my-2"/>
							</c:if>
							<c:forEach items="${classesRappelModal}" var="c">
								<div class="form-check">
									<input class="form-check-input" type="checkbox" name="classeIds" value="${c.id}" id="ajout-rapp-classe-${c.id}"
										<c:if test="${empty rappelAddNiveauId or empty classesRappelModal}">disabled="disabled"</c:if>/>
									<label class="form-check-label" for="ajout-rapp-classe-${c.id}">
										<c:out value="${c.nom} (${c.niveauNom})"/>
									</label>
								</div>
							</c:forEach>
						</div>
						<c:if test="${empty rappelAddNiveauId}">
							<p class="text-muted small mb-0 mt-1">Sélectionnez un niveau, puis cochez une ou plusieurs classes.</p>
						</c:if>
						<c:if test="${not empty rappelAddNiveauId and empty classesRappelModal}">
							<p class="text-muted small mb-0 mt-1">Aucune classe pour ce niveau.</p>
						</c:if>
					</div>
					<div class="col-12">
						<label class="form-label">Remarque</label>
						<textarea class="form-control" name="remarque" rows="2"></textarea>
					</div>
					<div class="col-12 d-flex gap-2 justify-content-end flex-wrap pt-2">
						<a class="btn btn-outline-secondary" href="${qbase}">Annuler</a>
						<button class="btn btn-primary" type="submit" <c:if test="${empty rappelAddNiveauId or empty classesRappelModal}">disabled="disabled"</c:if>>Créer</button>
					</div>
				</form>
				<form id="rappel-modal-filtres" method="get" action="${ctx}/infirmier/rappels-vaccination#modal-nouveau-rappel" class="d-none">
				</form>
			</div>
		</div>
	</div>
</div>

<%@ include file="../layout/app-infirmier-close.jsp" %>
<%@ include file="../layout/app-common-scripts.jsp" %>
</body>
</html>
