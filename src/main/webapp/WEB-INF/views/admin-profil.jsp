<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="layout/app-admin-open.jsp" %>

<div class="w-100 py-3 d-flex justify-content-center align-items-center" style="min-height: calc(100vh - 220px);">
	<div class="card border-0 shadow-sm" style="max-width: 44rem; width: 100%; cursor: default;">
		<div class="card-body">
			<div class="d-flex align-items-center gap-2 mb-3">
				<span class="badge bg-label-primary rounded p-2"><i class="bx bx-user bx-sm"></i></span>
				<h1 class="h5 mb-0">${pageTitle}</h1>
			</div>
			<p class="small text-muted mb-3">Consultation uniquement. Les modifications de ce profil se font via la configuration sécurité.</p>
			<div class="row g-3">
				<div class="col-md-6">
					<label class="form-label">Identifiant</label>
					<input type="text" class="form-control" value="${profileUsername}" readonly />
				</div>
				<div class="col-md-6">
					<label class="form-label">Rôle</label>
					<input type="text" class="form-control" value="${profileRoleLabel}" readonly />
				</div>
			</div>
		</div>
	</div>
</div>

<%@ include file="layout/app-admin-close.jsp" %>
<%@ include file="layout/app-common-scripts.jsp" %>
</body>
</html>
