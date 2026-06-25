<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="layout/app-admin-open.jsp" %>
<c:set var="ctx" value="${pageContext.request.contextPath}" />
<c:set var="qbase" value="${ctx}/gestion-niveaux?nom=${param.nom}&amp;annee=${param.annee}" />

<div class="container py-4">
	<div class="d-flex justify-content-between align-items-center mb-3 flex-wrap gap-2">
		<h1 class="h3 mb-0">${pageTitle}</h1>
		<a class="btn btn-educanet-add" href="${qbase}#modal-nouveau-niveau">Nouveau niveau</a>
	</div>
	<input type="hidden" id="niveau-dup-data" value="<c:out value="${niveauDupRowsCsv}" />"/>

	<form method="get" action="${ctx}/gestion-niveaux" class="row g-2 mb-3">
		<div class="col-md-4">
			<label class="form-label">Nom</label>
			<input class="form-control" name="nom" value="${param.nom}"/>
		</div>
		<div class="col-md-4">
			<label class="form-label">Année scolaire</label>
			<input class="form-control" name="annee" value="${param.annee}"/>
		</div>
		<div class="col-md-4 align-self-end">
			<button class="btn btn-secondary w-100" type="submit">Rechercher</button>
		</div>
	</form>

	<table class="table table-striped bg-white shadow-sm">
		<thead><tr><th>Nom</th><th>Année scolaire</th><th>Actions</th></tr></thead>
		<tbody>
			<c:forEach items="${niveaux}" var="n">
				<tr>
					<td>${n.nom}</td>
					<td>${n.anneeScolaire}</td>
					<td class="text-nowrap">
						<a class="btn btn-sm btn-outline-info" href="${qbase}#modal-detail-niveau-${n.id}">Détails</a>
						<a class="btn btn-sm btn-outline-primary" href="${ctx}/gestion-niveaux?edit=${n.id}&amp;nom=${param.nom}&amp;annee=${param.annee}#modal-modifier-niveau">Modifier</a>
						<a class="btn btn-sm btn-outline-danger" href="${qbase}#modal-supprimer-niveau-${n.id}">Supprimer</a>
					</td>
				</tr>
			</c:forEach>
		</tbody>
	</table>
</div>

<c:if test="${not empty successMessage}">
	<div id="modal-retour-niveaux-success" class="educanet-modal educanet-modal--visible" role="dialog" aria-modal="true" aria-labelledby="titre-modal-retour-niveaux-success">
		<a href="${qbase}" class="educanet-modal__scrim" aria-label="Fermer la fenêtre"></a>
		<div class="educanet-modal__panel bg-white" style="max-width:min(30rem,95vw);">
			<a href="${qbase}" class="educanet-modal__close" aria-label="Fermer">&times;</a>
			<div class="card border-0 mb-0">
				<div class="card-body p-4 text-center">
					<img src="${ctx}/resources/img/valider.webp" alt="Validé" style="width:72px;height:72px;object-fit:contain;" />
					<h2 id="titre-modal-retour-niveaux-success" class="h4 mb-2">Succès</h2>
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
	<div id="modal-retour-niveaux-error" class="educanet-modal educanet-modal--visible" role="dialog" aria-modal="true" aria-labelledby="titre-modal-retour-niveaux-error">
		<a href="${qbase}" class="educanet-modal__scrim" aria-label="Fermer la fenêtre"></a>
		<div class="educanet-modal__panel bg-white" style="max-width:min(30rem,95vw);">
			<a href="${qbase}" class="educanet-modal__close" aria-label="Fermer">&times;</a>
			<div class="card border-0 mb-0">
				<div class="card-body p-4 text-center">
					<img src="${ctx}/resources/img/pasvalide.webp" alt="Pas validé" style="width:72px;height:72px;object-fit:contain;" />
					<h2 id="titre-modal-retour-niveaux-error" class="h4 mb-2">Attention</h2>
					<p class="text-muted mb-4">${errorMessage}</p>
					<div class="d-flex justify-content-center gap-2 flex-wrap">
						<a class="btn btn-primary px-4" href="${qbase}">OK</a>
					</div>
				</div>
			</div>
		</div>
	</div>
</c:if>

<c:forEach items="${niveaux}" var="n">
	<div id="modal-detail-niveau-${n.id}" class="educanet-modal" role="dialog" aria-modal="true" aria-labelledby="titre-modal-detail-niveau-${n.id}">
		<a href="${qbase}" class="educanet-modal__scrim" aria-label="Fermer la fenêtre"></a>
		<div class="educanet-modal__panel bg-white" style="max-width:min(40rem,95vw);">
			<a href="${qbase}" class="educanet-modal__close" aria-label="Fermer">&times;</a>
			<div class="card border-0 mb-0">
				<div class="card-header border-0 pb-0 pt-3 px-3">
					<h2 id="titre-modal-detail-niveau-${n.id}" class="h5 mb-0 pe-4">Détails du niveau</h2>
					<p class="small text-muted mb-0 mt-1">Informations du niveau sélectionné.</p>
				</div>
				<div class="card-body pt-3">
					<div class="row g-3">
						<div class="col-md-6">
							<label class="form-label text-muted mb-1">Nom</label>
							<div class="fw-semibold"><c:out value="${n.nom}" /></div>
						</div>
						<div class="col-md-6">
							<label class="form-label text-muted mb-1">Année scolaire</label>
							<div class="fw-semibold"><c:out value="${n.anneeScolaire}" /></div>
						</div>
					</div>
					<div class="d-flex justify-content-end gap-2 flex-wrap pt-4">
						<a class="btn btn-outline-secondary" href="${qbase}">Fermer</a>
						<a class="btn btn-primary" href="${ctx}/gestion-niveaux?edit=${n.id}&amp;nom=${param.nom}&amp;annee=${param.annee}#modal-modifier-niveau">Modifier</a>
					</div>
				</div>
			</div>
		</div>
	</div>
</c:forEach>

<c:forEach items="${niveaux}" var="n">
	<div id="modal-supprimer-niveau-${n.id}" class="educanet-modal" role="dialog" aria-modal="true" aria-labelledby="titre-modal-supprimer-niveau-${n.id}">
		<a href="${qbase}" class="educanet-modal__scrim" aria-label="Fermer la fenêtre"></a>
		<div class="educanet-modal__panel bg-white" style="max-width:min(34rem,95vw);">
			<a href="${qbase}" class="educanet-modal__close" aria-label="Fermer">&times;</a>
			<div class="card border-0 mb-0">
				<div class="card-body p-4">
					<h2 id="titre-modal-supprimer-niveau-${n.id}" class="h5 mb-2">Confirmer la suppression</h2>
					<p class="text-muted mb-4">Voulez-vous vraiment supprimer ce niveau ?</p>
					<div class="d-flex justify-content-end gap-2 flex-wrap">
						<a class="btn btn-outline-secondary" href="${qbase}">Annuler</a>
						<form method="post" action="${ctx}/gestion-niveaux/delete" class="d-inline">
							<input type="hidden" name="id" value="${n.id}"/>
							<button class="btn btn-danger" type="submit">Supprimer</button>
						</form>
					</div>
				</div>
			</div>
		</div>
	</div>
</c:forEach>

<div id="modal-modifier-niveau" class="educanet-modal" role="dialog" aria-modal="true" aria-labelledby="titre-modal-modifier-niveau">
	<a href="${qbase}" class="educanet-modal__scrim" aria-label="Fermer la fenêtre"></a>
	<div class="educanet-modal__panel bg-white">
		<a href="${qbase}" class="educanet-modal__close" aria-label="Fermer">&times;</a>
		<div class="card border-0 mb-0">
			<div class="card-header border-0 pb-0 pt-3 px-3">
				<h2 id="titre-modal-modifier-niveau" class="h5 mb-0 pe-4">Modifier le niveau</h2>
				<p class="small text-muted mb-0 mt-1">Mettez à jour le nom ou l’année scolaire.</p>
			</div>
			<div class="card-body pt-3">
				<c:choose>
					<c:when test="${not empty niveauForm.id}">
						<form method="post" action="${ctx}/gestion-niveaux/update" class="row g-3">
							<input type="hidden" name="id" value="${niveauForm.id}"/>
							<div class="col-12">
								<label class="form-label" for="edit-nom-niveau">Nom du niveau</label>
								<input id="edit-nom-niveau" class="form-control" name="nom" value="${niveauForm.nom}" required autocomplete="off"/>
							</div>
							<div class="col-12">
								<label class="form-label" for="edit-annee-niveau">Année scolaire</label>
								<input id="edit-annee-niveau" class="form-control" name="anneeScolaire" value="${niveauForm.anneeScolaire}" required autocomplete="off" placeholder="Ex. 2025-2026"/>
							</div>
							<div class="col-12 d-flex gap-2 justify-content-end flex-wrap pt-2">
								<a class="btn btn-outline-secondary" href="${qbase}">Annuler</a>
								<button class="btn btn-primary" type="submit" id="btn-update-niveau">Enregistrer</button>
							</div>
						</form>
					</c:when>
					<c:otherwise>
						<p class="text-muted small mb-0">Choisissez un niveau à modifier dans le tableau.</p>
					</c:otherwise>
				</c:choose>
			</div>
		</div>
	</div>
</div>

<div id="modal-nouveau-niveau" class="educanet-modal" role="dialog" aria-modal="true" aria-labelledby="titre-modal-nouveau-niveau">
	<a href="${qbase}" class="educanet-modal__scrim" aria-label="Fermer la fenêtre"></a>
	<div class="educanet-modal__panel bg-white">
		<a href="${qbase}" class="educanet-modal__close" aria-label="Fermer">&times;</a>
		<div class="card border-0 mb-0">
			<div class="card-header border-0 pb-0 pt-3 px-3">
				<h2 id="titre-modal-nouveau-niveau" class="h5 mb-0 pe-4">Nouveau niveau</h2>
				<p class="small text-muted mb-0 mt-1">Renseignez les champs puis validez pour créer le niveau.</p>
			</div>
			<div class="card-body pt-3">
				<form method="post" action="${ctx}/gestion-niveaux/create" class="row g-3">
					<div class="col-12">
						<label class="form-label" for="modal-nom-niveau">Nom du niveau</label>
						<input id="modal-nom-niveau" class="form-control" name="nom" required autocomplete="off" placeholder="Ex. 1ère année"/>
					</div>
					<div class="col-12">
						<label class="form-label" for="modal-annee-niveau">Année scolaire</label>
						<input id="modal-annee-niveau" class="form-control" name="anneeScolaire" required autocomplete="off" placeholder="Ex. 2025-2026"/>
					</div>
					<div class="col-12 d-flex gap-2 justify-content-end flex-wrap pt-2">
						<a class="btn btn-outline-secondary" href="${qbase}">Annuler</a>
						<button class="btn btn-primary" type="submit" id="btn-create-niveau">Enregistrer</button>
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
	var dataEl = document.getElementById("niveau-dup-data");
	var raw = dataEl ? dataEl.value : "";
	var RS = "\u001e", US = "\u001f";
	function parseRows(s) {
		if (!s) return [];
		return s.split(RS).filter(function(x) { return x; }).map(function(r) {
			var p = r.split(US);
			return { id: Number(p[0]), nom: p[1] || "", annee: p[2] || "" };
		}).filter(function(row) { return !Number.isNaN(row.id); });
	}
	var rows = parseRows(raw);
	function norm(s) { return (s || "").trim().toLowerCase(); }
	function dupCreate(nom, annee) {
		var n = norm(nom), a = norm(annee);
		return rows.some(function(r) { return r.nom === n && r.annee === a; });
	}
	function dupUpdate(id, nom, annee) {
		var n = norm(nom), a = norm(annee), idNum = Number(id);
		return rows.some(function(r) { return r.id !== idNum && r.nom === n && r.annee === a; });
	}
	function syncCreate() {
		var nom = document.getElementById("modal-nom-niveau");
		var annee = document.getElementById("modal-annee-niveau");
		var btn = document.getElementById("btn-create-niveau");
		if (!btn || !nom || !annee) return;
		btn.disabled = false;
		btn.title = "";
	}
	function syncUpdate() {
		var nom = document.getElementById("edit-nom-niveau");
		var annee = document.getElementById("edit-annee-niveau");
		var form = document.querySelector('form[action$="/gestion-niveaux/update"]');
		var btn = document.getElementById("btn-update-niveau");
		if (!btn || !nom || !annee || !form) return;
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
	bindInputs(["modal-nom-niveau", "modal-annee-niveau"], syncCreate);
	bindInputs(["edit-nom-niveau", "edit-annee-niveau"], syncUpdate);
	syncCreate();
	syncUpdate();
	// Validation doublon gérée côté serveur (message modal), comme le module maladies.
})();
</script>
</body>
</html>
