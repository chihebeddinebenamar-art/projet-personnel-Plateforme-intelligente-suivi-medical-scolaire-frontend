<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="layout/parent-open.jsp" %>
<c:set var="ctx" value="${pageContext.request.contextPath}" />
					<h1 class="h4 mb-3">${pageTitle}</h1>

					<c:if test="${not empty successMessage}">
						<div class="alert alert-success alert-dismissible fade show" role="alert">
							<c:out value="${successMessage}" />
							<button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Fermer"></button>
						</div>
					</c:if>
					<c:if test="${not empty errorMessage}">
						<div class="alert alert-danger alert-dismissible fade show" role="alert">
							<c:out value="${errorMessage}" />
							<button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Fermer"></button>
						</div>
					</c:if>

					<div class="card border-0 shadow-sm mb-3">
						<div class="card-body">
							<h2 class="h6 text-muted text-uppercase">Connexion</h2>
							<p class="mb-1"><strong>Numéro parent (identifiant)</strong> — non modifiable</p>
							<p class="mb-0"><c:out value="${empty numeroParent ? '—' : numeroParent}" /></p>
							<p class="small text-muted mt-3 mb-0">
								Vous vous connectez avec <strong>ce numéro</strong> comme identifiant et <strong>votre mot de passe parent</strong> (le même pour tous vos enfants enregistrés sous ce numéro). Seul l’administration peut modifier le numéro sur la fiche élève.
							</p>
						</div>
					</div>

					<div class="card border-0 shadow-sm mb-3">
						<div class="card-body">
							<h2 class="h6 text-muted text-uppercase mb-3">Mot de passe de l’espace parent</h2>
							<p class="small text-muted mb-3">
								Le premier mot de passe est défini par l’école à la création du compte. Vous pouvez le modifier ici (minimum 6 caractères). Une modification met à jour le mot de passe pour <strong>tous</strong> les élèves liés à ce numéro : la connexion reste « numéro + ce mot de passe ».
							</p>
							<form method="post" action="${ctx}/parent/profile/password" class="row g-3" style="max-width: 32rem;">
								<div class="col-12">
									<label class="form-label">Mot de passe actuel</label>
									<input type="password" name="currentPassword" class="form-control" required autocomplete="current-password" />
								</div>
								<div class="col-12">
									<label class="form-label">Nouveau mot de passe</label>
									<input type="password" name="newPassword" class="form-control" required minlength="6" maxlength="120" autocomplete="new-password" />
								</div>
								<div class="col-12">
									<label class="form-label">Confirmer le nouveau mot de passe</label>
									<input type="password" name="confirmPassword" class="form-control" required minlength="6" maxlength="120" autocomplete="new-password" />
								</div>
								<div class="col-12">
									<button type="submit" class="btn btn-primary">Enregistrer le nouveau mot de passe</button>
								</div>
							</form>
						</div>
					</div>

					<div class="card border-0 shadow-sm">
						<div class="card-body">
							<h2 class="h6 text-muted text-uppercase mb-2">Informations par enfant</h2>
							<p class="small text-muted mb-4">
								Les informations de l'enfant sont affichées en lecture seule.
								Seule l'administration peut modifier le nom, le prénom, la date de naissance, le matricule, la classe, le niveau et le numéro de téléphone parent.
							</p>
							<c:if test="${empty eleves}">
								<p class="text-muted mb-0">Aucun élève associé à ce numéro.</p>
							</c:if>
							<c:forEach items="${eleves}" var="e">
								<div class="border rounded p-3 mb-4 bg-white">
									<h3 class="h6 mb-3">
										<c:out value="${e.prenom} ${e.nom}" />
										<span class="text-muted fw-normal small"> — matricule <c:out value="${e.matricule}" /></span>
									</h3>
									<div class="small text-muted mb-3">
										<strong>Classe :</strong> <c:out value="${e.classeNom}" /> —
										<strong>Niveau :</strong> <c:out value="${e.niveauNom}" />
									</div>
									<div class="row g-3">
										<div class="col-md-4">
											<label class="form-label">Nom</label>
											<input type="text" class="form-control" disabled="disabled" value="<c:out value='${e.nom}' />" />
										</div>
										<div class="col-md-4">
											<label class="form-label">Prénom</label>
											<input type="text" class="form-control" disabled="disabled" value="<c:out value='${e.prenom}' />" />
										</div>
										<div class="col-md-4">
											<label class="form-label">Date de naissance</label>
											<input type="date" class="form-control" disabled="disabled" value="<c:out value='${e.dateNaissance}' />" />
										</div>
									</div>
									<c:if test="${not empty e.emailParent}">
										<p class="small text-muted mt-3 mb-0">E-mail parent (lecture seule) : <a href="mailto:${e.emailParent}"><c:out value="${e.emailParent}" /></a></p>
									</c:if>
								</div>
							</c:forEach>
						</div>
					</div>
<%@ include file="layout/parent-close.jsp" %>
