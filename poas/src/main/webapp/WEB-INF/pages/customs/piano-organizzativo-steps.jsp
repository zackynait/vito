<div class="row">
	<div class="col-xs-12 col-sm-12 col-md-12 col-lg-12">
		<ul class="nav nav-pills nav-justified nav-steps">
			<li class='${step lt 1 ? "disabled" : (step eq 1 and stepError ? "danger" : (step eq 1 and not stepError ? "active" : "complete"))}'>
				<a href="javascript:void(0);"><span class="fa-solid fa-list-ul" aria-hidden="true"></span>&nbsp;&nbsp;1.&nbsp;&nbsp;Seleziona l&apos;Operazione</a>
			</li>
			<li class='${step lt 2 ? "disabled" : (step eq 2 and stepError ? "danger" : (step eq 2 and not stepError ? "active" : "complete"))}'>
				<a href="javascript:void(0);"><span class="fa-solid fa-list-ul" aria-hidden="true"></span>&nbsp;&nbsp;2.&nbsp;&nbsp;Seleziona il Periodo</a>
			</li>
			<li class='${step lt 3 ? "disabled" : (step eq 3 and stepError ? "danger" : (attribute.scelta eq 2 ? "jumped" : (step eq 3 and not stepError ? "active" : "complete")))}'>
				<a href="javascript:void(0);"><span class="fa-solid fa-calendar-days" aria-hidden="true"></span>&nbsp;&nbsp;3.&nbsp;&nbsp;Inserisci Date di Validit&agrave;</a>
			</li>
			<li class='${step lt 4 ? "disabled" : (step eq 4 and stepError ? "danger" : (step eq 4 and not stepError ? "active" : "complete"))}'>
				<a href="javascript:void(0);"><span class="fa-solid fa-calendar-days" aria-hidden="true"></span>&nbsp;&nbsp;4.&nbsp;&nbsp;Inserisci Date di Protocollazione</a>
			</li>
			
		</ul>
	</div>
	<div class="col-xs-12 col-sm-12 col-md-12 col-lg-12">
		<ul class="nav nav-pills nav-justified nav-steps">
			<li class='${step lt 5 ? "disabled" : (step eq 5 and stepError ? "danger" : (step eq 5 and not stepError ? "active" : "complete"))}'>
				<a href="javascript:void(0);"><span class="fa-regular fa-square-check" aria-hidden="true"></span>&nbsp;&nbsp;5.&nbsp;&nbsp;Seleziona Documenti ed Enti</a>
			</li>
			<li class='${step lt 6 ? "disabled" : (step eq 6 and stepError ? "danger" : (step eq 6 and not stepError ? "active" : "complete"))}'>
				<a href="javascript:void(0);"><span class="fa-regular fa-rectangle-list" aria-hidden="true"></span>&nbsp;&nbsp;6.&nbsp;&nbsp;Riepilogo</a>
			</li>
			<li class='${step lt 7 ? "disabled" : (step eq 7 and stepError ? "danger" : (step eq 7 and not stepError ? "complete" : ""))}'>
				<a href="javascript:void(0);"><span class="fa-solid fa-check" aria-hidden="true"></span>&nbsp;&nbsp;7.&nbsp;&nbsp;Esito</a>
			</li>
			<li class="disabled">
				<a href="javascript:void(0);"></a>
			</li>
		</ul>
	</div>
</div>

<hr class="hr" />