<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="../layout/app-infirmier-open.jsp" %>
<c:set var="ctx" value="${pageContext.request.contextPath}" />

<div class="w-100 py-3">
	<div class="d-flex justify-content-between align-items-start flex-wrap gap-2 mb-3">
		<div>
			<h1 class="h3 mb-1">${pageTitle}</h1>
			<p class="text-muted small mb-0">Répartition des consultations par température et par date (7 derniers jours), et déclarations de maladies / allergies par âge des élèves — courbes.</p>
		</div>
	</div>

	<div class="card border-0 shadow-sm mb-3">
		<div class="card-body">
			<div class="small text-muted mb-1">Consultations totales : <strong>${countConsultations}</strong></div>
			<div class="small text-muted mb-1">Sans température renseignée : <strong>${countSansTemperature}</strong></div>
			<div class="small text-muted mb-0">Maladies / allergies (lignes liste) : <strong>${countMaladiesListe}</strong> — avec âge calculé (date de naissance) : <strong>${countMaladiesAvecAge}</strong></div>
		</div>
	</div>

	<script type="application/json" id="chart-data-maladies-age">${chartMaladiesAgeJson}</script>
	<script type="application/json" id="chart-data-temp">${chartTempJson}</script>
	<script type="application/json" id="chart-data-fievre">${chartFievreJson}</script>
	<script type="application/json" id="chart-data-dates">${chartDatesJson}</script>

	<div class="card border-0 shadow-sm mb-3">
		<div class="card-header border-0 pb-0">
			<h2 class="h6 mb-0">Courbe — maladies / allergies par âge</h2>
			<div class="small text-muted">Axe horizontal = âge de l’élève (années révolues, à la date du jour) · vertical = nombre de déclarations · max observé : <strong>${histogramMaladiesAgeAxis.max}</strong></div>
		</div>
		<div class="card-body">
			<div style="height: 280px; position: relative;">
				<canvas id="chartMaladiesAge" aria-label="Courbe maladies par âge"></canvas>
			</div>
		</div>
	</div>

	<div class="card border-0 shadow-sm mb-3">
		<div class="card-header border-0 pb-0">
			<h2 class="h6 mb-0">Courbe — tranches de température</h2>
			<div class="small text-muted">Axe vertical = nombre de personnes · maximum observé : <strong>${histogramAxis.max}</strong></div>
		</div>
		<div class="card-body">
			<div style="height: 300px; position: relative;">
				<canvas id="chartTemperatures" aria-label="Courbe températures"></canvas>
			</div>
		</div>
	</div>

	<div class="card border-0 shadow-sm mb-3">
		<div class="card-header border-0 pb-0">
			<h2 class="h6 mb-0">Courbe — catégories cliniques</h2>
			<div class="small text-muted">Axe vertical = nombre de personnes · maximum observé : <strong>${histogramFievreAxis.max}</strong></div>
		</div>
		<div class="card-body">
			<div style="height: 280px; position: relative;">
				<canvas id="chartFievre" aria-label="Courbe catégories cliniques"></canvas>
			</div>
		</div>
	</div>

	<div class="card border-0 shadow-sm">
		<div class="card-header border-0 pb-0">
			<h2 class="h6 mb-0">Courbe — consultations par jour (7 jours)</h2>
			<div class="small text-muted">Axe horizontal = date (jj/mm) · maximum observé : <strong>${histogramDatesAxis.max}</strong></div>
		</div>
		<div class="card-body">
			<div style="height: 280px; position: relative;">
				<canvas id="chartDates" aria-label="Courbe consultations par date"></canvas>
			</div>
		</div>
	</div>
</div>

<%@ include file="../layout/app-infirmier-close.jsp" %>
<script src="https://cdn.jsdelivr.net/npm/chart.js@4.4.1/dist/chart.umd.min.js"></script>
<%@ include file="../layout/app-common-scripts.jsp" %>
<script>
(function () {
	function parseSeries(id) {
		var el = document.getElementById(id);
		if (!el || !el.textContent) return [];
		try {
			return JSON.parse(el.textContent);
		} catch (e) {
			return [];
		}
	}
	function lineConfig(labels, values, borderRgb, fillRgb, yMax, tooltipUnit) {
		tooltipUnit = tooltipUnit || 'personne(s)';
		return {
			type: 'line',
			data: {
				labels: labels,
				datasets: [{
					label: 'Nombre',
					data: values,
					borderColor: borderRgb,
					backgroundColor: fillRgb,
					borderWidth: 2,
					pointRadius: 4,
					pointHoverRadius: 6,
					tension: 0.35,
					fill: true
				}]
			},
			options: {
				responsive: true,
				maintainAspectRatio: false,
				interaction: { mode: 'index', intersect: false },
				plugins: {
					legend: { display: false },
					tooltip: {
						callbacks: {
							label: function (ctx) {
								var v = ctx.parsed.y;
								return (v == null ? '' : v) + ' ' + tooltipUnit;
							}
						}
					}
				},
				scales: {
					y: {
						beginAtZero: true,
						suggestedMax: yMax > 0 ? Math.ceil(yMax * 1.15) : 1,
						ticks: { maxTicksLimit: 10, precision: 0 }
					},
					x: {
						ticks: { maxRotation: 45, minRotation: 0, autoSkip: true }
					}
				}
			}
		};
	}
	function run() {
		if (typeof Chart === 'undefined') return;
		var y0 = ${histogramMaladiesAgeAxis.max};
		var y1 = ${histogramAxis.max};
		var y2 = ${histogramFievreAxis.max};
		var y3 = ${histogramDatesAxis.max};
		var s0 = parseSeries('chart-data-maladies-age');
		var s1 = parseSeries('chart-data-temp');
		var s2 = parseSeries('chart-data-fievre');
		var s3 = parseSeries('chart-data-dates');
		var l0 = s0.map(function (p) { return p.label; });
		var v0 = s0.map(function (p) { return p.count; });
		var l1 = s1.map(function (p) { return p.label; });
		var v1 = s1.map(function (p) { return p.count; });
		var l2 = s2.map(function (p) { return p.label; });
		var v2 = s2.map(function (p) { return p.count; });
		var l3 = s3.map(function (p) { return p.label; });
		var v3 = s3.map(function (p) { return p.count; });
		new Chart(document.getElementById('chartMaladiesAge'), lineConfig(l0, v0, 'rgb(168, 85, 216)', 'rgba(168, 85, 216, 0.2)', y0, 'déclaration(s)'));
		new Chart(document.getElementById('chartTemperatures'), lineConfig(l1, v1, 'rgb(72, 187, 179)', 'rgba(72, 187, 179, 0.18)', y1, 'personne(s)'));
		new Chart(document.getElementById('chartFievre'), lineConfig(l2, v2, 'rgb(255, 159, 67)', 'rgba(255, 159, 67, 0.2)', y2, 'personne(s)'));
		new Chart(document.getElementById('chartDates'), lineConfig(l3, v3, 'rgb(3, 195, 236)', 'rgba(3, 195, 236, 0.18)', y3, 'personne(s)'));
	}
	if (document.readyState === 'loading') {
		document.addEventListener('DOMContentLoaded', run);
	} else {
		run();
	}
})();
</script>
</body>
</html>
