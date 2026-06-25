<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="layout/parent-open.jsp" %>
					<h1 class="h4 mb-3">${pageTitle}</h1>

					<div class="card border-0 shadow-sm">
						<div class="card-body">
							<c:if test="${empty notifications}">
								<p class="text-muted mb-0">Aucune notification pour le moment.</p>
							</c:if>
							<c:forEach items="${notifications}" var="n">
								<div class="border rounded p-3 mb-3 bg-white">
									<div class="d-flex justify-content-between align-items-start gap-2">
										<strong>${n.titre}</strong>
										<small class="text-muted text-nowrap">${n.createdAt}</small>
									</div>
									<div class="small text-muted mb-1">${n.typeEvenement}</div>
									<c:if test="${not empty n.eleveNomComplet or not empty n.classeNom}">
										<div class="small mb-2">
											<c:if test="${not empty n.eleveNomComplet}"><strong>Élève :</strong> ${n.eleveNomComplet}</c:if>
											<c:if test="${not empty n.eleveNomComplet and not empty n.classeNom}"> — </c:if>
											<c:if test="${not empty n.classeNom}"><strong>Classe :</strong> ${n.classeNom}</c:if>
										</div>
									</c:if>
									<div>${n.message}</div>
								</div>
							</c:forEach>
						</div>
					</div>
<%@ include file="layout/parent-close.jsp" %>
