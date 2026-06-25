<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="layout/parent-open.jsp" %>
<c:set var="ctx" value="${pageContext.request.contextPath}" />
					<h1 class="h4 mb-3">${pageTitle}</h1>

					<c:if test="${not empty successMessage}">
						<div class="alert alert-success alert-dismissible fade show" role="alert">
							${successMessage}
							<button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Fermer"></button>
						</div>
					</c:if>
					<c:if test="${not empty errorMessage}">
						<div class="alert alert-danger alert-dismissible fade show" role="alert">
							${errorMessage}
							<button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Fermer"></button>
						</div>
					</c:if>

					<c:if test="${empty eleves}">
						<div class="alert alert-warning">Aucun élève trouvé pour ce numéro parent.</div>
					</c:if>

					<div class="row g-3">
						<c:forEach items="${eleves}" var="e">
							<div class="col-12 col-md-6 col-lg-4">
								<div class="card h-100 shadow-sm">
									<div class="card-body">
										<div class="mb-3 text-center">
											<div class="rounded-circle bg-body-secondary mx-auto overflow-hidden position-relative border"
												style="width: 140px; height: 140px;">
												<span class="position-absolute top-50 start-50 translate-middle text-secondary" id="avatar-ph-${e.id}" style="font-size: 4.5rem; line-height: 1; z-index: 0;" aria-hidden="true">
													<i class="bi bi-person-fill"></i>
												</span>
												<img
													src="${ctx}/parent/eleve/${e.id}/photo-profil/image?ts=<%= System.currentTimeMillis() %>"
													alt=""
													class="position-absolute top-0 start-0 w-100 h-100 rounded-circle"
													style="object-fit: cover; z-index: 1; display: none;"
													onload="this.style.display='block'; var p=document.getElementById('avatar-ph-${e.id}'); if(p) p.style.display='none';"
													onerror="this.style.display='none';"
												/>
											</div>
											<form method="post" action="${ctx}/parent/eleve/${e.id}/photo-profil" enctype="multipart/form-data" class="mt-2">
												<label class="form-label small text-muted mb-1">Photo de l'enfant</label>
												<input type="file" name="file" class="form-control form-control-sm" accept="image/jpeg,image/png,image/gif,image/webp,.jpg,.jpeg,.png,.gif,.webp" required />
												<button type="submit" class="btn btn-sm btn-outline-secondary mt-2 w-100">Changer la photo</button>
											</form>
										</div>
										<p class="mb-1"><strong>Nom :</strong> ${e.nom}</p>
										<p class="mb-1"><strong>Prénom :</strong> ${e.prenom}</p>
										<p class="mb-1"><strong>Classe :</strong> ${e.classeNom}</p>
										<p class="mb-1"><strong>Niveau :</strong> ${e.niveauNom}</p>
										<p class="mb-3"><strong>Matricule :</strong> ${e.matricule}</p>
										<a class="btn btn-sm btn-outline-primary" href="${ctx}/parent/eleve/${e.id}/vaccinations">
											Ouvrir le carnet médical
										</a>
									</div>
								</div>
							</div>
						</c:forEach>
					</div>
<%@ include file="layout/parent-close.jsp" %>
