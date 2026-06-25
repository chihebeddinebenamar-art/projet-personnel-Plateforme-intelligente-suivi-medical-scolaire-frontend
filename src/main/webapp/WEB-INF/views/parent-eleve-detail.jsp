<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="layout/parent-open.jsp" %>
<c:set var="ctx" value="${pageContext.request.contextPath}" />
					<div class="d-flex justify-content-between align-items-center flex-wrap gap-2 mb-3">
						<h1 class="h4 mb-0">${pageTitle}</h1>
						<a class="btn btn-outline-secondary btn-sm" href="${ctx}/parent">Retour à l’accueil</a>
					</div>

					<c:if test="${not empty errorMessage}">
						<div class="alert alert-danger">${errorMessage}</div>
					</c:if>
					<c:if test="${not empty successMessage}">
						<div class="alert alert-success">${successMessage}</div>
					</c:if>

					<c:if test="${not empty fiche}">
						<div class="card shadow-sm mb-3">
							<div class="card-body">
								<div class="fw-semibold">${fiche.eleve.nom} ${fiche.eleve.prenom}</div>
								<div class="small text-muted">
									Matricule: ${fiche.eleve.matricule}
									- Classe: ${fiche.eleve.classeNom}
									- Niveau: ${fiche.eleve.niveauNom}
								</div>
							</div>
						</div>

						<ul class="nav nav-tabs mb-3">
							<li class="nav-item">
								<a class="nav-link<c:if test='${activeTab == "vaccinations"}'> active</c:if>" href="${ctx}${baseParentUrl}/vaccinations">Vaccinations effectuées</a>
							</li>
							<li class="nav-item">
								<a class="nav-link<c:if test='${activeTab == "consultations"}'> active</c:if>" href="${ctx}${baseParentUrl}/consultations">Consultations</a>
							</li>
							<li class="nav-item">
								<a class="nav-link<c:if test='${activeTab == "accidents"}'> active</c:if>" href="${ctx}${baseParentUrl}/accidents">Émergences scolaires / accidents</a>
							</li>
							<li class="nav-item">
								<a class="nav-link<c:if test='${activeTab == "maladies"}'> active</c:if>" href="${ctx}${baseParentUrl}/maladies">Maladies / Allergies</a>
							</li>
							<li class="nav-item">
								<a class="nav-link<c:if test='${activeTab == "carnet"}'> active</c:if>" href="${ctx}${baseParentUrl}/carnet-numerique">Carnet numérique</a>
							</li>
						</ul>

						<div class="card shadow-sm">
							<div class="card-body">
								<c:if test="${activeTab == 'vaccinations'}">
									<h2 class="h6 mb-3">Vaccinations effectuées</h2>
									<c:choose>
										<c:when test="${not empty fiche.vaccinations}">
											<div class="table-responsive">
												<table class="table table-sm table-striped mb-0">
													<thead>
														<tr>
															<th>Nom vaccin</th>
															<th>Date vaccination</th>
															<th>Numéro lot</th>
															<th>Status</th>
														</tr>
													</thead>
													<tbody>
														<c:forEach items="${fiche.vaccinations}" var="v">
															<tr>
																<td>${v.typeVaccinNom}</td>
																<td>${v.dateVaccination}</td>
																<td>${v.numeroLot}</td>
																<td>
																	<c:choose>
																		<c:when test="${v.status == 'VACCINE'}">Vacciné</c:when>
																		<c:when test="${v.status == 'EN_ATTENTE'}">En attente</c:when>
																		<c:when test="${v.status == 'MANQUANT'}">En attente</c:when>
																		<c:otherwise><c:out value="${v.status}"/></c:otherwise>
																	</c:choose>
																</td>
															</tr>
														</c:forEach>
													</tbody>
												</table>
											</div>
										</c:when>
										<c:otherwise>
											<p class="text-muted mb-0">Aucune vaccination enregistrée.</p>
										</c:otherwise>
									</c:choose>
								</c:if>

								<c:if test="${activeTab == 'consultations'}">
									<h2 class="h6 mb-3">Consultations</h2>
									<c:choose>
										<c:when test="${not empty fiche.consultations}">
											<div class="table-responsive">
												<table class="table table-sm table-striped mb-0">
													<thead>
														<tr>
															<th>Date</th>
															<th>Temperature</th>
															<th>Vomissement</th>
															<th>Diarrhée</th>
															<th>Rappels / Observation</th>
															<th>Traitement prescrit</th>
															<th>Prochaine consultation</th>
														</tr>
													</thead>
													<tbody>
														<c:forEach items="${fiche.consultations}" var="co">
															<tr>
																<td>${co.dateConsultation}</td>
																<td><c:if test="${not empty co.temperature}">${co.temperature} °C</c:if></td>
																<td><c:if test="${co.vomissement}">Oui</c:if><c:if test="${!co.vomissement}">Non</c:if></td>
																<td><c:if test="${co.diarrhee}">Oui</c:if><c:if test="${!co.diarrhee}">Non</c:if></td>
																<td>${co.rapport}</td>
																<td>${co.traitement}</td>
																<td>${co.prochaineConsultation}</td>
															</tr>
														</c:forEach>
													</tbody>
												</table>
											</div>
										</c:when>
										<c:otherwise>
											<p class="text-muted mb-0">Aucune consultation enregistrée.</p>
										</c:otherwise>
									</c:choose>
								</c:if>

								<c:if test="${activeTab == 'accidents'}">
									<h2 class="h6 mb-3">Émergences scolaires / accidents</h2>
									<c:choose>
										<c:when test="${not empty fiche.accidents}">
											<div class="table-responsive">
												<table class="table table-sm table-striped mb-0">
													<thead>
														<tr>
															<th>Nom</th>
															<th>Date</th>
															<th>Description</th>
															<th>État</th>
															<th>Diagnostic</th>
															<th>Traitement / Action</th>
														</tr>
													</thead>
													<tbody>
														<c:forEach items="${fiche.accidents}" var="a">
															<tr>
																<td>${fiche.eleve.nom} ${fiche.eleve.prenom}</td>
																<td>${a.dateAccident}</td>
																<td>${a.description}</td>
																<td>${a.etat}</td>
																<td>${a.diagnostic}</td>
																<td>${a.traitement}</td>
															</tr>
														</c:forEach>
													</tbody>
												</table>
											</div>
										</c:when>
										<c:otherwise>
											<p class="text-muted mb-0">Aucun accident enregistré.</p>
										</c:otherwise>
									</c:choose>
								</c:if>

								<c:if test="${activeTab == 'maladies'}">
									<h2 class="h6 mb-3">Maladies / Allergies</h2>
									<c:choose>
										<c:when test="${not empty fiche.maladies}">
											<ul class="list-group">
												<c:forEach items="${fiche.maladies}" var="m">
													<li class="list-group-item">
														<div><strong>${m.type}</strong> - ${m.libelle}</div>
														<div class="small text-muted">${m.details}</div>
													</li>
												</c:forEach>
											</ul>
										</c:when>
										<c:otherwise>
											<p class="text-muted mb-0">Aucune maladie/allergie enregistrée.</p>
										</c:otherwise>
									</c:choose>
								</c:if>

								<c:if test="${activeTab == 'carnet'}">
									<h2 class="h6 mb-3">Carnet numérique</h2>
									<p class="small text-muted">Vous pouvez envoyer une ou plusieurs photos du carnet et un texte d’accompagnement (remarques, précisions…).</p>
									<c:choose>
										<c:when test="${not empty fiche.carnetNumeriquePhotoIds}">
											<div class="d-flex flex-wrap gap-3 mb-3">
												<c:forEach items="${fiche.carnetNumeriquePhotoIds}" var="pid">
													<div class="text-center border rounded p-2 bg-light" style="max-width: 420px;">
														<img src="${ctx}${carnetImageUrl}?photoId=${pid}" alt="Carnet numérique" class="img-fluid rounded border" style="max-height:420px; object-fit:contain;" />
														<form method="post" action="${ctx}/parent/eleve/${eleveId}/carnet-numerique/photo/delete" class="mt-2">
															<input type="hidden" name="photoId" value="${pid}" />
															<button type="submit" class="btn btn-sm btn-outline-danger">Supprimer cette photo</button>
														</form>
													</div>
												</c:forEach>
											</div>
										</c:when>
										<c:when test="${fiche.carnetNumeriquePresent}">
											<img src="${ctx}${carnetImageUrl}" alt="Carnet numérique" class="img-fluid rounded border mb-3" style="max-height:420px; object-fit:contain;" />
										</c:when>
										<c:otherwise>
											<p class="text-muted mb-3">Aucune photo pour l’instant — ajoutez-en une ci-dessous.</p>
										</c:otherwise>
									</c:choose>
									<c:if test="${not empty fiche.carnetNumeriqueDescription}">
										<div class="border rounded p-2 bg-white small mb-3">
											<div class="fw-semibold mb-1">Description actuelle</div>
											<div class="text-muted" style="white-space:pre-wrap;"><c:out value="${fiche.carnetNumeriqueDescription}"/></div>
										</div>
									</c:if>
									<form method="post" action="${ctx}/parent/eleve/${eleveId}/carnet-numerique" enctype="multipart/form-data" class="card card-body border bg-white shadow-sm">
										<div class="mb-3">
											<label class="form-label">Photo(s) du carnet</label>
											<input type="file" name="file" class="form-control" accept="image/*" multiple="multiple" />
											<div class="form-text">Formats acceptés : JPEG, PNG, GIF, WebP (max. 6 Mo par fichier). Vous pouvez en choisir plusieurs. Laissez vide pour ne modifier que le texte si des photos existent déjà.</div>
										</div>
										<div class="mb-3">
											<label class="form-label">Description</label>
											<textarea name="description" class="form-control" rows="5" placeholder="Informations utiles sur le carnet…"><c:out value="${fiche.carnetNumeriqueDescription}"/></textarea>
										</div>
										<button type="submit" class="btn btn-primary">Enregistrer</button>
									</form>
								</c:if>
							</div>
						</div>
					</c:if>
<%@ include file="layout/parent-close.jsp" %>
