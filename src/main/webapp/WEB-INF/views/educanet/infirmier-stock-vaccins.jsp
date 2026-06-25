<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="../layout/app-infirmier-open.jsp" %>
<c:set var="ctx" value="${pageContext.request.contextPath}" />
<c:set var="qbase" value="${ctx}/infirmier/stock-vaccins" />

<div class="w-100 py-3">
	<div class="d-flex justify-content-between mb-3 flex-wrap gap-2">
		<h1 class="h3 mb-0">${pageTitle}</h1>
		<a class="btn btn-educanet-add" href="${qbase}#modal-nouveau-type-vaccin">Nouveau type</a>
	</div>
	<input type="hidden" id="type-vaccin-dup-data" value="<c:out value="${typeVaccinExistingNamesCsv}" />" />

	<div class="table-responsive shadow-sm rounded bg-white">
		<table class="table table-striped mb-0 align-middle">
			<thead class="table-light"><tr><th>Nom</th><th>Doses en stock</th><th class="text-end">Actions</th></tr></thead>
			<tbody>
				<c:forEach items="${typesVaccins}" var="t">
					<tr>
						<td>${t.nom}</td>
						<td>${t.quantiteTotale}</td>
						<td class="text-nowrap text-end">
							<a class="btn btn-sm btn-outline-info" href="${qbase}#modal-detail-type-vaccin-${t.id}">Détails</a>
							<a class="btn btn-sm btn-outline-primary" href="${ctx}/infirmier/stock-vaccins?edit=${t.id}#modal-modifier-type-vaccin">Modifier</a>
							<a class="btn btn-sm btn-outline-danger" href="${qbase}#modal-supprimer-type-vaccin-${t.id}">Supprimer</a>
						</td>
					</tr>
				</c:forEach>
			</tbody>
		</table>
	</div>
</div>

<c:if test="${not empty successMessage}">
	<div id="modal-retour-stock-success" class="educanet-modal educanet-modal--visible" role="dialog" aria-modal="true" aria-labelledby="titre-modal-retour-stock-success">
		<a href="${qbase}" class="educanet-modal__scrim" aria-label="Fermer la fenêtre"></a>
		<div class="educanet-modal__panel bg-white" style="max-width:min(30rem,95vw);">
			<a href="${qbase}" class="educanet-modal__close" aria-label="Fermer">&times;</a>
			<div class="card border-0 mb-0">
				<div class="card-body p-4 text-center">
					<img src="${ctx}/resources/img/valider.webp" alt="Validé" style="width:72px;height:72px;object-fit:contain;" />
					<h2 id="titre-modal-retour-stock-success" class="h4 mb-2">Succès</h2>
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
	<div id="modal-retour-stock-error" class="educanet-modal educanet-modal--visible" role="dialog" aria-modal="true" aria-labelledby="titre-modal-retour-stock-error">
		<a href="${qbase}" class="educanet-modal__scrim" aria-label="Fermer la fenêtre"></a>
		<div class="educanet-modal__panel bg-white" style="max-width:min(30rem,95vw);">
			<a href="${qbase}" class="educanet-modal__close" aria-label="Fermer">&times;</a>
			<div class="card border-0 mb-0">
				<div class="card-body p-4 text-center">
					<img src="${ctx}/resources/img/pasvalide.webp" alt="Pas validé" style="width:72px;height:72px;object-fit:contain;" />
					<h2 id="titre-modal-retour-stock-error" class="h4 mb-2">Attention</h2>
					<p class="text-muted mb-4">${errorMessage}</p>
					<div class="d-flex justify-content-center gap-2 flex-wrap">
						<a class="btn btn-primary px-4" href="${qbase}">OK</a>
					</div>
				</div>
			</div>
		</div>
	</div>
</c:if>

<c:forEach items="${typesVaccins}" var="t">
	<div id="modal-detail-type-vaccin-${t.id}" class="educanet-modal" role="dialog" aria-modal="true" aria-labelledby="titre-modal-detail-type-vaccin-${t.id}">
		<a href="${qbase}" class="educanet-modal__scrim" aria-label="Fermer la fenêtre"></a>
		<div class="educanet-modal__panel bg-white" style="max-width:min(40rem,95vw);">
			<a href="${qbase}" class="educanet-modal__close" aria-label="Fermer">&times;</a>
			<div class="card border-0 mb-0">
				<div class="card-header border-0 pb-0 pt-3 px-3">
					<h2 id="titre-modal-detail-type-vaccin-${t.id}" class="h5 mb-0 pe-4">Détails du type de vaccin</h2>
					<p class="small text-muted mb-0 mt-1">Informations du type de vaccin sélectionné.</p>
				</div>
				<div class="card-body pt-3">
					<div class="row g-3">
						<div class="col-md-6"><label class="form-label text-muted mb-1">Nom</label><div class="fw-semibold"><c:out value="${t.nom}" /></div></div>
						<div class="col-md-6"><label class="form-label text-muted mb-1">Doses en stock</label><div class="fw-semibold"><c:out value="${t.quantiteTotale}" /></div></div>
					</div>
					<div class="d-flex justify-content-end gap-2 flex-wrap pt-4">
						<a class="btn btn-outline-secondary" href="${qbase}">Fermer</a>
						<a class="btn btn-primary" href="${ctx}/infirmier/stock-vaccins?edit=${t.id}#modal-modifier-type-vaccin">Modifier</a>
					</div>
				</div>
			</div>
		</div>
	</div>
</c:forEach>

<c:forEach items="${typesVaccins}" var="t">
	<div id="modal-supprimer-type-vaccin-${t.id}" class="educanet-modal" role="dialog" aria-modal="true" aria-labelledby="titre-modal-supprimer-type-vaccin-${t.id}">
		<a href="${qbase}" class="educanet-modal__scrim" aria-label="Fermer la fenêtre"></a>
		<div class="educanet-modal__panel bg-white" style="max-width:min(34rem,95vw);">
			<a href="${qbase}" class="educanet-modal__close" aria-label="Fermer">&times;</a>
			<div class="card border-0 mb-0">
				<div class="card-body p-4">
					<h2 id="titre-modal-supprimer-type-vaccin-${t.id}" class="h5 mb-2">Confirmer la suppression</h2>
					<p class="text-muted mb-4">Voulez-vous vraiment supprimer ce type de vaccin ?</p>
					<div class="d-flex justify-content-end gap-2 flex-wrap">
						<a class="btn btn-outline-secondary" href="${qbase}">Annuler</a>
						<form method="post" action="${ctx}/infirmier/stock-vaccins/delete" class="d-inline">
							<input type="hidden" name="id" value="${t.id}"/>
							<button class="btn btn-danger" type="submit">Supprimer</button>
						</form>
					</div>
				</div>
			</div>
		</div>
	</div>
</c:forEach>

<div id="modal-modifier-type-vaccin" class="educanet-modal" role="dialog" aria-modal="true" aria-labelledby="titre-modal-modifier-type-vaccin">
	<a href="${qbase}" class="educanet-modal__scrim" aria-label="Fermer la fenêtre"></a>
	<div class="educanet-modal__panel bg-white">
		<a href="${qbase}" class="educanet-modal__close" aria-label="Fermer">&times;</a>
		<div class="card border-0 mb-0">
			<div class="card-header border-0 pb-0 pt-3 px-3">
				<h2 id="titre-modal-modifier-type-vaccin" class="h5 mb-0 pe-4">Modifier un type de vaccin</h2>
				<p class="small text-muted mb-0 mt-1">Seule la quantité en stock est modifiable.</p>
			</div>
			<div class="card-body pt-3">
				<c:choose>
					<c:when test="${not empty typeVaccinEditId}">
						<form method="post" action="${ctx}/infirmier/stock-vaccins/update" class="row g-3">
							<input type="hidden" name="id" value="${typeVaccinEditId}"/>
							<input type="hidden" name="nom" value="${typeVaccinForm.nom}"/>
							<div class="col-md-7">
								<label class="form-label">Nom</label>
								<div class="form-control bg-light">
									<c:out value="${typeVaccinForm.nom}" />
								</div>
							</div>
							<div class="col-md-5">
								<label class="form-label">Quantité (doses)</label>
								<input type="number" min="0" class="form-control" name="quantiteInitiale" value="${typeVaccinForm.quantiteInitiale}" required />
							</div>
							<div class="col-12 d-flex gap-2 justify-content-end flex-wrap pt-2">
								<a class="btn btn-outline-secondary" href="${qbase}">Annuler</a>
								<button class="btn btn-primary" type="submit">Enregistrer</button>
							</div>
						</form>
					</c:when>
					<c:otherwise>
						<p class="text-muted small mb-0">Choisissez d'abord un type à modifier dans le tableau.</p>
					</c:otherwise>
				</c:choose>
			</div>
		</div>
	</div>
</div>

<div id="modal-nouveau-type-vaccin" class="educanet-modal" role="dialog" aria-modal="true" aria-labelledby="titre-modal-type-vaccin">
	<a href="${qbase}" class="educanet-modal__scrim" aria-label="Fermer la fenêtre"></a>
	<div class="educanet-modal__panel bg-white">
		<a href="${qbase}" class="educanet-modal__close" aria-label="Fermer">&times;</a>
		<div class="card border-0 mb-0">
			<div class="card-header border-0 pb-0 pt-3 px-3">
				<h2 id="titre-modal-type-vaccin" class="h5 mb-0 pe-4">Nouveau type de vaccin</h2>
				<p class="small text-muted mb-0 mt-1">Indiquez le nom et la quantité initiale en doses.</p>
			</div>
			<div class="card-body pt-3">
				<form method="post" action="${ctx}/infirmier/stock-vaccins/create" class="row g-3">
					<div class="col-12">
						<label class="form-label" for="modal-nom-type-vaccin">Nom du vaccin</label>
						<input id="modal-nom-type-vaccin" class="form-control" name="nom" required autocomplete="off" placeholder="Ex. DTC"/>
						<div class="invalid-feedback">Ce nom de vaccin existe déjà.</div>
					</div>
					<div class="col-12">
						<label class="form-label" for="modal-qte-type-vaccin">Quantité initiale (doses)</label>
						<input id="modal-qte-type-vaccin" type="number" min="0" class="form-control" name="quantiteInitiale" value="0" required />
					</div>
					<div class="col-12 d-flex gap-2 justify-content-end flex-wrap pt-2">
						<a class="btn btn-outline-secondary" href="${qbase}">Annuler</a>
						<button class="btn btn-primary" id="btn-create-type-vaccin" type="submit">Enregistrer</button>
					</div>
				</form>
			</div>
		</div>
	</div>
</div>

<%@ include file="../layout/app-infirmier-close.jsp" %>
<%@ include file="../layout/app-common-scripts.jsp" %>
<script>
(function () {
	var raw = (document.getElementById("type-vaccin-dup-data") || {}).value || "";
	var existing = new Set(raw.split(",").map(function (s) {
		return (s || "").trim().toLowerCase();
	}).filter(function (s) { return s.length > 0; }));

	var input = document.getElementById("modal-nom-type-vaccin");
	var btn = document.getElementById("btn-create-type-vaccin");
	var form = document.querySelector('form[action$="/infirmier/stock-vaccins/create"]');

	function sync() {
		if (!input || !btn) return;
		var normalized = (input.value || "").trim().toLowerCase();
		var duplicate = normalized.length > 0 && existing.has(normalized);
		input.classList.toggle("is-invalid", duplicate);
		btn.disabled = duplicate || normalized.length === 0;
		btn.title = duplicate ? "Ce nom de vaccin existe déjà." : "";
	}

	if (input) {
		input.addEventListener("input", sync);
		input.addEventListener("change", sync);
	}
	if (form) {
		form.addEventListener("submit", function (e) {
			var normalized = input ? (input.value || "").trim().toLowerCase() : "";
			if (!normalized || existing.has(normalized)) {
				e.preventDefault();
				sync();
			}
		});
	}
	sync();
})();
</script>
</body>
</html>
