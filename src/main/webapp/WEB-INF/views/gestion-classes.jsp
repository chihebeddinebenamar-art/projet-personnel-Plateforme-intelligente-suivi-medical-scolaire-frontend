<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="layout/app-admin-open.jsp" %>
<c:set var="ctx" value="${pageContext.request.contextPath}" />
<c:set var="qbase" value="${ctx}/gestion-classes?niveauId=${param.niveauId}&amp;nom=${param.nom}" />

<div class="container py-4">
	<div class="d-flex justify-content-between align-items-center mb-3 flex-wrap gap-2">
		<h1 class="h3 mb-0">${pageTitle}</h1>
		<a class="btn btn-educanet-add" href="${qbase}#modal-nouvelle-classe">Nouvelle classe</a>
	</div>
	<input type="hidden" id="classe-dup-data" value="<c:out value="${classeDupRowsCsv}" />"/>

	<form method="get" action="${ctx}/gestion-classes" class="row g-2 mb-3">
		<div class="col-md-5">
			<label class="form-label">Niveau</label>
			<select class="form-select" name="niveauId">
				<option value="">Tous</option>
				<c:forEach items="${niveaux}" var="n">
					<option value="${n.id}" <c:if test="${param.niveauId == n.id}">selected="selected"</c:if>>${n.nom}</option>
				</c:forEach>
			</select>
		</div>
		<div class="col-md-5">
			<label class="form-label">Nom classe</label>
			<input class="form-control" name="nom" value="${param.nom}"/>
		</div>
		<div class="col-md-2 align-self-end">
			<button class="btn btn-secondary w-100" type="submit">Rechercher</button>
		</div>
	</form>

	<table class="table table-striped bg-white shadow-sm">
		<thead><tr><th>Nom</th><th>Niveau</th><th>Actions</th></tr></thead>
		<tbody>
			<c:forEach items="${classes}" var="c">
				<tr>
					<td>${c.nom}</td>
					<td>${c.niveauNom}</td>
					<td class="text-nowrap">
						<a class="btn btn-sm btn-outline-info" href="${qbase}#modal-detail-classe-${c.id}">Détails</a>
						<a class="btn btn-sm btn-outline-primary" href="${ctx}/gestion-classes?edit=${c.id}&amp;niveauId=${param.niveauId}&amp;nom=${param.nom}#modal-modifier-classe">Modifier</a>
						<a class="btn btn-sm btn-outline-danger" href="${qbase}#modal-supprimer-classe-${c.id}">Supprimer</a>
					</td>
				</tr>
			</c:forEach>
		</tbody>
	</table>
</div>

<c:if test="${not empty successMessage}">
	<div id="modal-retour-classes-success" class="educanet-modal educanet-modal--visible" role="dialog" aria-modal="true" aria-labelledby="titre-modal-retour-classes-success">
		<a href="${qbase}" class="educanet-modal__scrim" aria-label="Fermer la fenêtre"></a>
		<div class="educanet-modal__panel bg-white" style="max-width:min(30rem,95vw);">
			<a href="${qbase}" class="educanet-modal__close" aria-label="Fermer">&times;</a>
			<div class="card border-0 mb-0">
				<div class="card-body p-4 text-center">
					<img src="${ctx}/resources/img/valider.webp" alt="Validé" style="width:72px;height:72px;object-fit:contain;" />
					<h2 id="titre-modal-retour-classes-success" class="h4 mb-2">Succès</h2>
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
	<div id="modal-retour-classes-error" class="educanet-modal educanet-modal--visible" role="dialog" aria-modal="true" aria-labelledby="titre-modal-retour-classes-error">
		<a href="${qbase}" class="educanet-modal__scrim" aria-label="Fermer la fenêtre"></a>
		<div class="educanet-modal__panel bg-white" style="max-width:min(30rem,95vw);">
			<a href="${qbase}" class="educanet-modal__close" aria-label="Fermer">&times;</a>
			<div class="card border-0 mb-0">
				<div class="card-body p-4 text-center">
					<img src="${ctx}/resources/img/pasvalide.webp" alt="Pas validé" style="width:72px;height:72px;object-fit:contain;" />
					<h2 id="titre-modal-retour-classes-error" class="h4 mb-2">Attention</h2>
					<p class="text-muted mb-4">${errorMessage}</p>
					<div class="d-flex justify-content-center gap-2 flex-wrap">
						<a class="btn btn-primary px-4" href="${qbase}">OK</a>
					</div>
				</div>
			</div>
		</div>
	</div>
</c:if>

<c:forEach items="${classes}" var="c">
	<div id="modal-detail-classe-${c.id}" class="educanet-modal" role="dialog" aria-modal="true" aria-labelledby="titre-modal-detail-classe-${c.id}">
		<a href="${qbase}" class="educanet-modal__scrim" aria-label="Fermer la fenêtre"></a>
		<div class="educanet-modal__panel bg-white" style="max-width:min(40rem,95vw);">
			<a href="${qbase}" class="educanet-modal__close" aria-label="Fermer">&times;</a>
			<div class="card border-0 mb-0">
				<div class="card-header border-0 pb-0 pt-3 px-3">
					<h2 id="titre-modal-detail-classe-${c.id}" class="h5 mb-0 pe-4">Détails de la classe</h2>
					<p class="small text-muted mb-0 mt-1">Informations de la classe sélectionnée.</p>
				</div>
				<div class="card-body pt-3">
					<div class="row g-3">
						<div class="col-md-6">
							<label class="form-label text-muted mb-1">Nom de la classe</label>
							<div class="fw-semibold"><c:out value="${c.nom}" /></div>
						</div>
						<div class="col-md-6">
							<label class="form-label text-muted mb-1">Niveau</label>
							<div class="fw-semibold"><c:out value="${c.niveauNom}" /></div>
						</div>
					</div>
					<div class="d-flex justify-content-end gap-2 flex-wrap pt-4">
						<a class="btn btn-outline-secondary" href="${qbase}">Fermer</a>
						<a class="btn btn-primary" href="${ctx}/gestion-classes?edit=${c.id}&amp;niveauId=${param.niveauId}&amp;nom=${param.nom}#modal-modifier-classe">Modifier</a>
					</div>
				</div>
			</div>
		</div>
	</div>
</c:forEach>

<c:forEach items="${classes}" var="c">
	<div id="modal-supprimer-classe-${c.id}" class="educanet-modal" role="dialog" aria-modal="true" aria-labelledby="titre-modal-supprimer-classe-${c.id}">
		<a href="${qbase}" class="educanet-modal__scrim" aria-label="Fermer la fenêtre"></a>
		<div class="educanet-modal__panel bg-white" style="max-width:min(34rem,95vw);">
			<a href="${qbase}" class="educanet-modal__close" aria-label="Fermer">&times;</a>
			<div class="card border-0 mb-0">
				<div class="card-body p-4">
					<h2 id="titre-modal-supprimer-classe-${c.id}" class="h5 mb-2">Confirmer la suppression</h2>
					<p class="text-muted mb-4">Voulez-vous vraiment supprimer cette classe ?</p>
					<div class="d-flex justify-content-end gap-2 flex-wrap">
						<a class="btn btn-outline-secondary" href="${qbase}">Annuler</a>
						<form method="post" action="${ctx}/gestion-classes/delete" class="d-inline">
							<input type="hidden" name="id" value="${c.id}"/>
							<button class="btn btn-danger" type="submit">Supprimer</button>
						</form>
					</div>
				</div>
			</div>
		</div>
	</div>
</c:forEach>

<div id="modal-modifier-classe" class="educanet-modal" role="dialog" aria-modal="true" aria-labelledby="titre-modal-modifier-classe">
	<a href="${qbase}" class="educanet-modal__scrim" aria-label="Fermer la fenêtre"></a>
	<div class="educanet-modal__panel bg-white">
		<a href="${qbase}" class="educanet-modal__close" aria-label="Fermer">&times;</a>
		<div class="card border-0 mb-0">
			<div class="card-header border-0 pb-0 pt-3 px-3">
				<h2 id="titre-modal-modifier-classe" class="h5 mb-0 pe-4">Modifier la classe</h2>
				<p class="small text-muted mb-0 mt-1">Mettez à jour le nom ou le niveau.</p>
			</div>
			<div class="card-body pt-3">
				<c:choose>
					<c:when test="${not empty classeForm.id}">
						<form method="post" action="${ctx}/gestion-classes/update" class="row g-3">
							<input type="hidden" name="id" value="${classeForm.id}"/>
							<div class="col-12">
								<label class="form-label" for="edit-nom-classe">Nom de la classe</label>
								<input id="edit-nom-classe" class="form-control" name="nom" value="${classeForm.nom}" required autocomplete="off"/>
							</div>
							<div class="col-12">
								<label class="form-label" for="edit-niveau-classe">Niveau</label>
								<select id="edit-niveau-classe" class="form-select" name="niveauId" required>
									<option value="">Choisir un niveau</option>
									<c:forEach items="${niveaux}" var="n">
										<option value="${n.id}" <c:if test="${classeForm.niveauId == n.id}">selected="selected"</c:if>>${n.nom}</option>
									</c:forEach>
								</select>
							</div>
							<div class="col-12 d-flex gap-2 justify-content-end flex-wrap pt-2">
								<a class="btn btn-outline-secondary" href="${qbase}">Annuler</a>
								<button class="btn btn-primary" type="submit" id="btn-update-classe">Enregistrer</button>
							</div>
						</form>
					</c:when>
					<c:otherwise>
						<p class="text-muted small mb-0">Choisissez une classe à modifier dans le tableau.</p>
					</c:otherwise>
				</c:choose>
			</div>
		</div>
	</div>
</div>

<div id="modal-nouvelle-classe" class="educanet-modal" role="dialog" aria-modal="true" aria-labelledby="titre-modal-nouvelle-classe">
	<a href="${qbase}" class="educanet-modal__scrim" aria-label="Fermer la fenêtre"></a>
	<div class="educanet-modal__panel bg-white">
		<a href="${qbase}" class="educanet-modal__close" aria-label="Fermer">&times;</a>
		<div class="card border-0 mb-0">
			<div class="card-header border-0 pb-0 pt-3 px-3">
				<h2 id="titre-modal-nouvelle-classe" class="h5 mb-0 pe-4">Nouvelle classe</h2>
				<p class="small text-muted mb-0 mt-1">Indiquez le nom et le niveau de la classe.</p>
			</div>
			<div class="card-body pt-3">
				<form method="post" action="${ctx}/gestion-classes/create" class="row g-3">
					<div class="col-12">
						<label class="form-label" for="modal-nom-classe">Nom de la classe</label>
						<input id="modal-nom-classe" class="form-control" name="nom" required autocomplete="off" placeholder="Ex. 1ère A"/>
					</div>
					<div class="col-12">
						<label class="form-label" for="modal-niveau-classe">Niveau</label>
						<select id="modal-niveau-classe" class="form-select" name="niveauId" required>
							<option value="">Choisir un niveau</option>
							<c:forEach items="${niveaux}" var="n">
								<option value="${n.id}" <c:if test="${param.niveauId == n.id}">selected="selected"</c:if>>${n.nom}</option>
							</c:forEach>
						</select>
					</div>
					<div class="col-12 d-flex gap-2 justify-content-end flex-wrap pt-2">
						<a class="btn btn-outline-secondary" href="${qbase}">Annuler</a>
						<button class="btn btn-primary" type="submit" id="btn-create-classe">Enregistrer</button>
					</div>
				</form>
			</div>
		</div>
	</div>
</div>

<%@ include file="layout/app-admin-close.jsp" %>
<%@ include file="layout/app-common-scripts.jsp" %>
<script>
(function() {
	var dataEl = document.getElementById("classe-dup-data");
	var raw = dataEl ? dataEl.value : "";
	var RS = "\u001e", US = "\u001f";
	function parseRows(s) {
		if (!s) return [];
		return s.split(RS).filter(function(x) { return x; }).map(function(r) {
			var p = r.split(US);
			return { id: Number(p[0]), nom: p[1] || "", niveauId: Number(p[2]) };
		}).filter(function(row) { return !Number.isNaN(row.id) && !Number.isNaN(row.niveauId); });
	}
	var rows = parseRows(raw);
	function norm(s) { return (s || "").trim().toLowerCase(); }
	function dupCreate(nom, niveauId) {
		var n = norm(nom), nid = Number(niveauId);
		if (Number.isNaN(nid)) return false;
		return rows.some(function(r) { return r.nom === n && r.niveauId === nid; });
	}
	function dupUpdate(id, nom, niveauId) {
		var n = norm(nom), nid = Number(niveauId), idNum = Number(id);
		if (Number.isNaN(nid)) return false;
		return rows.some(function(r) { return r.id !== idNum && r.nom === n && r.niveauId === nid; });
	}
	function syncCreate() {
		var nom = document.getElementById("modal-nom-classe");
		var sel = document.getElementById("modal-niveau-classe");
		var btn = document.getElementById("btn-create-classe");
		if (!btn || !nom || !sel) return;
		btn.disabled = false;
		btn.title = "";
	}
	function syncUpdate() {
		var nom = document.getElementById("edit-nom-classe");
		var sel = document.getElementById("edit-niveau-classe");
		var form = document.querySelector('form[action$="/gestion-classes/update"]');
		var btn = document.getElementById("btn-update-classe");
		if (!btn || !nom || !sel || !form) return;
		btn.disabled = false;
		btn.title = "";
	}
	function bindInputs(ids, fn) {
		ids.forEach(function(id) {
			var el = document.getElementById(id);
			if (el) {
				el.addEventListener("input", fn);
				el.addEventListener("change", fn);
			}
		});
	}
	bindInputs(["modal-nom-classe", "modal-niveau-classe"], syncCreate);
	bindInputs(["edit-nom-classe", "edit-niveau-classe"], syncUpdate);
	syncCreate();
	syncUpdate();
	// Validation doublon gérée côté serveur (message modal), comme dans maladies et niveaux.
})();
</script>
</body>
</html>
