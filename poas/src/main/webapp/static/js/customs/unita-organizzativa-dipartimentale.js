$(function() {
	$('#competenza').summernote({
		lang: 'it-IT',
		toolbar: [
		    ['style', ['style']],
		    ['fontsize', ['fontsize']],
		    ['font', ['bold', 'italic', 'underline', 'clear']],
		    ['fontname', ['fontname']],
		    ['color', ['color']],
		    ['para', ['ul', 'ol', 'paragraph']],
		    ['height', ['height']],
		    ['insert', ['hr']],
		    ['table', ['table']]
		  ],
		  fontSizes: ['8','9','10','11','12','14','16','18','20','22','24','36','48','64'],
		  focus: false
	});
		
	$("input[name='dataAttuazione']")
		.datepicker('setStartDate', $.fn.datepicker.DPGlobal.parseDate($("[data-inizio-validita]").data("inizio-validita"), "dd/mm/yyyy"))
		.datepicker('setEndDate', $.fn.datepicker.DPGlobal.parseDate($("[data-fine-validita]").data("fine-validita"), "dd/mm/yyyy"));
	$("input[name='dataTermine']")
		.datepicker('setStartDate', $.fn.datepicker.DPGlobal.parseDate($("[data-inizio-validita]").data("inizio-validita"), "dd/mm/yyyy"))
		.datepicker('setEndDate', $.fn.datepicker.DPGlobal.parseDate($("[data-fine-validita]").data("fine-validita"), "dd/mm/yyyy"));
	
	$("select[name='dipartimentoGestionale.codice'], select[name='presidioSource.codice']").on('changed.bs.select', function(event, clickedIndex, isSelected, previousValue) {
		if ($("input[type='hidden'][name='azione.config.codice']").val() != "AZIONE_CAMBIO_AFFERENZA") {
			$(this).closest("form").submit();
		}
	});
		
	$("select[name='unitaOrganizzativaSource.codice']").on('loaded.bs.select', function(event, clickedIndex, isSelected, previousValue) {
		$(this).parent().find('.filter-option-inner-inner').text($(this).find("option:selected").text());
	});
		
	$("select[name='unitaOrganizzativaSource.codice']").on('changed.bs.select', function(event, clickedIndex, isSelected, previousValue) {
		$("select[name='tipologiaStruttura.key']").val("").selectpicker('refresh');
		$("input[type='hidden'][name='unitaOrganizzativaSource.flagDistrettoAfferenza']").val($(this).find("option:selected").data("flag-distretto-afferenza"));
		$(this).parent().find('.filter-option-inner-inner').text($(this).find("option:selected").text());
		
		$(this).closest("form").find("input[name='descrizione']").val($(this).find("option:selected").attr("title"));
		$(this).closest("form").submit();
	});

	$("select[name='tipologiaStruttura.key']").on('changed.bs.select', function(event, clickedIndex, isSelected, previousValue) {
		event.preventDefault();
		
		$("input[type='hidden'][name='tipologiaStruttura.config.codice']").val($(this).find("option:selected").data("config-codice"));
		if ($(this).find("option:selected").data("config-codice") == undefined) {
			$("select[name='unitaOrganizzativaRel.unitaOrganizzativaLivello1.key']").prop('disabled', true).val("").selectpicker('refresh');
			$("input[type='hidden'][name='unitaOrganizzativaRel.unitaOrganizzativaLivello1.key']").prop('disabled', false).val("");
			
			$("input[type='checkbox'][name='flagStaff']").attr("disabled", true).attr("checked", false);
			$("input[type='hidden'][name='flagStaff']").attr("disabled", false).val("");
		} else if ($(this).find("option:selected").data("config-codice") != undefined && $(this).find("option:selected").data("config-codice") == "TIPO_STRUTTURA_SSD") {
			$("select[name='unitaOrganizzativaRel.unitaOrganizzativaLivello1.key']").prop('disabled', true).val("").selectpicker('refresh');
			$("input[type='hidden'][name='unitaOrganizzativaRel.unitaOrganizzativaLivello1.key']").prop('disabled', false).val("");
			
			$("input[type='checkbox'][name='flagStaff']").attr("disabled", true).attr("checked", true);
			$("input[type='hidden'][name='flagStaff']").attr("disabled", false).val("Y");
		} else if ($(this).find("option:selected").data("config-codice") != undefined && $(this).find("option:selected").data("config-codice") == "TIPO_STRUTTURA_SS") {
			$("select[name='unitaOrganizzativaRel.unitaOrganizzativaLivello1.key']").prop('disabled', false).val("").selectpicker('refresh');
			$("input[type='hidden'][name='unitaOrganizzativaRel.unitaOrganizzativaLivello1.key']").prop('disabled', true).val("");
			
			$("input[type='checkbox'][name='flagStaff']").attr("disabled", true).attr("checked", false);
			$("input[type='hidden'][name='flagStaff']").attr("disabled", false).val("");
		} else {
			$("select[name='unitaOrganizzativaRel.unitaOrganizzativaLivello1.key']").prop('disabled', true).val("").selectpicker('refresh');
			$("input[type='hidden'][name='unitaOrganizzativaRel.unitaOrganizzativaLivello1.key']").prop('disabled', false).val("");
			
			$("input[type='checkbox'][name='flagStaff']").attr("disabled", false).attr("checked", false);
			$("input[type='hidden'][name='flagStaff']").attr("disabled", true).val("");
		}

		$(this).closest("form").submit();
	});
	
	$("select[name='azione.key']").on('changed.bs.select', function(event, clickedIndex, isSelected, previousValue) {
		var codiceTipologiaStruttura = $("select[name='tipologiaStruttura.key'] option:selected").data("config-codice");
		if ($(this).find("option:selected").data("config-codice") == "AZIONE_CAMBIO_DENOMINAZIONE") {
			$("select[name='dipartimentoGestionale.codice']").attr("disabled", true).val($("select[name='dipartimentoGestionale.codice']").data("dipartimento-gestionale-cod")).selectpicker('refresh');
			$("input[type='hidden'][name='dipartimentoGestionale.codice']").attr("disabled", false).val($("select[name='dipartimentoGestionale.codice']").data("dipartimento-gestionale-cod"));
			
			$("input[type='text'][name='descrizione']").attr("disabled", false).val($("input[type='text'][name='descrizione']").data("descrizione"));
			$("input[type='hidden'][name='descrizione']").attr("disabled", true).val($("input[type='text'][name='descrizione']").data("descrizione"));
			
			$("select[name='unitaOrganizzativaRel.unitaOrganizzativaLivello1.key']").attr("disabled", true).val($("select[name='unitaOrganizzativaRel.unitaOrganizzativaLivello1.key']").data("unita-organizzativa-afferente-key")).selectpicker('refresh');
			$("input[type='hidden'][name='unitaOrganizzativaRel.unitaOrganizzativaLivello1.key']").attr("disabled", false).val($("select[name='unitaOrganizzativaRel.unitaOrganizzativaLivello1.key']").data("unita-organizzativa-afferente-key"));
			
			$("input[type='text'][name='dataAttuazione']").attr("disabled", false).val("");
			$("input[type='hidden'][name='dataAttuazione']").attr("disabled", true).val("");
					
			$("input[type='checkbox'][name='flagApprovazioneDataAttuazione']").attr("disabled", false).prop("checked", false);
			$("input[type='hidden'][name='flagApprovazioneDataAttuazione']").attr("disabled", true);
			
			$("input[type='text'][name='dataTermine']").attr("disabled", true).val("");
			$("input[type='hidden'][name='dataTermine']").attr("disabled", false).val("");
			
			$("input[type='checkbox'][name='flagApprovazioneDataTermine']").attr("disabled", true).prop("checked", false);
			$("input[type='hidden'][name='flagApprovazioneDataTermine']").attr("disabled", false);
			
			$("input[type='hidden'][name='azione.key']").attr("disabled", true);
			$("input[type='hidden'][name='azione.config.codice']").val($(this).find("option:selected").data("config-codice"));
		} else if ($(this).find("option:selected").data("config-codice") == "AZIONE_SOPPRIMERE") {
			$("select[name='dipartimentoGestionale.codice']").attr("disabled", true).val($("select[name='dipartimentoGestionale.codice']").data("dipartimento-gestionale-cod")).selectpicker('refresh');
			$("input[type='hidden'][name='dipartimentoGestionale.codice']").attr("disabled", false).val($("select[name='dipartimentoGestionale.codice']").data("dipartimento-gestionale-cod"));
			
			$("input[type='text'][name='descrizione']").attr("disabled", true).val($("input[type='text'][name='descrizione']").data("descrizione"));
			$("input[type='hidden'][name='descrizione']").attr("disabled", false).val($("input[type='text'][name='descrizione']").data("descrizione"));
			
			$("select[name='unitaOrganizzativaRel.unitaOrganizzativaLivello1.key']").attr("disabled", true).val($("select[name='unitaOrganizzativaRel.unitaOrganizzativaLivello1.key']").data("unita-organizzativa-afferente-key")).selectpicker('refresh');
			$("input[type='hidden'][name='unitaOrganizzativaRel.unitaOrganizzativaLivello1.key']").attr("disabled", false).val($("select[name='unitaOrganizzativaRel.unitaOrganizzativaLivello1.key']").data("unita-organizzativa-afferente-key"));

			$("input[type='text'][name='dataAttuazione']").attr("disabled", true).val($("input[type='text'][name='dataAttuazione']").data("data-attuazione"));
			$("input[type='hidden'][name='dataAttuazione']").attr("disabled", false).val($("input[type='text'][name='dataAttuazione']").data("data-attuazione"));
			
			$("input[type='checkbox'][name='flagApprovazioneDataAttuazione']").attr("disabled", true).prop("checked", $("input[type='checkbox'][name='flagApprovazioneDataAttuazione']").data("flag-attivazione-dta") == "Y" ? true : false);
			$("input[type='hidden'][name='flagApprovazioneDataAttuazione']").attr("disabled", false).val($("input[type='checkbox'][name='flagApprovazioneDataAttuazione']").data("flag-attivazione-dta"));
			
			$("input[type='text'][name='dataTermine']").attr("disabled", false).val("");
			$("input[type='hidden'][name='dataTermine']").attr("disabled", true).val("");
			
			$("input[type='checkbox'][name='flagApprovazioneDataTermine']").attr("disabled", false);
			$("input[type='hidden'][name='flagApprovazioneDataTermine']").attr("disabled", true);
			
			$("input[type='hidden'][name='azione.key']").attr("disabled", true);
			$("input[type='hidden'][name='azione.config.codice']").val($(this).find("option:selected").data("config-codice"));
		} else if ($(this).find("option:selected").data("config-codice") == "AZIONE_CAMBIO_AFFERENZA" && (codiceTipologiaStruttura == "TIPO_STRUTTURA_SC" || codiceTipologiaStruttura == "TIPO_STRUTTURA_SSD")) {
			$("select[name='dipartimentoGestionale.codice']").attr("disabled", false).selectpicker('refresh');
			$("input[type='hidden'][name='dipartimentoGestionale.codice']").attr("disabled", true);
			
			$("input[type='text'][name='descrizione']").attr("disabled", false).val($("input[type='text'][name='descrizione']").data("descrizione"));
			$("input[type='hidden'][name='descrizione']").attr("disabled", true).val($("input[type='text'][name='descrizione']").data("descrizione"));
			
			$("input[type='text'][name='dataAttuazione']").attr("disabled", false).val("");
			$("input[type='hidden'][name='dataAttuazione']").attr("disabled", true).val("");
						
			$("input[type='checkbox'][name='flagApprovazioneDataAttuazione']").attr("disabled", false).prop("checked", false);
			$("input[type='hidden'][name='flagApprovazioneDataAttuazione']").attr("disabled", true);
			
			$("input[type='text'][name='dataTermine']").attr("disabled", true).val("");
			$("input[type='hidden'][name='dataTermine']").attr("disabled", false).val("");
			
			$("input[type='checkbox'][name='flagApprovazioneDataTermine']").attr("disabled", true);
			$("input[type='hidden'][name='flagApprovazioneDataTermine']").attr("disabled", false);
			
			$("input[type='hidden'][name='azione.key']").attr("disabled", true);
			$("input[type='hidden'][name='azione.config.codice']").val($(this).find("option:selected").data("config-codice"));
		} else if ($(this).find("option:selected").data("config-codice") == "AZIONE_CAMBIO_AFFERENZA" && codiceTipologiaStruttura == "TIPO_STRUTTURA_SS") {
			$("input[type='text'][name='descrizione']").attr("disabled", false).val($("input[type='text'][name='descrizione']").data("descrizione"));
			$("input[type='hidden'][name='descrizione']").attr("disabled", true).val($("input[type='text'][name='descrizione']").data("descrizione"));
			
			$("select[name='unitaOrganizzativaRel.unitaOrganizzativaLivello1.key']").attr("disabled", false).val($("select[name='unitaOrganizzativaRel.unitaOrganizzativaLivello1.key']").data("unita-organizzativa-afferente-key")).selectpicker('refresh');
			$("input[type='hidden'][name='unitaOrganizzativaRel.unitaOrganizzativaLivello1.key']").attr("disabled", true).val($("select[name='unitaOrganizzativaRel.unitaOrganizzativaLivello1.key']").data("unita-organizzativa-afferente-key"));
			
			$("input[type='text'][name='dataAttuazione']").attr("disabled", false).val("");
			$("input[type='hidden'][name='dataAttuazione']").attr("disabled", true).val("");
						
			$("input[type='checkbox'][name='flagApprovazioneDataAttuazione']").attr("disabled", false).prop("checked", false);
			$("input[type='hidden'][name='flagApprovazioneDataAttuazione']").attr("disabled", true);
			
			$("input[type='text'][name='dataTermine']").attr("disabled", true).val("");
			$("input[type='hidden'][name='dataTermine']").attr("disabled", false).val("");
			
			$("input[type='checkbox'][name='flagApprovazioneDataTermine']").attr("disabled", true);
			$("input[type='hidden'][name='flagApprovazioneDataTermine']").attr("disabled", false);
			
			$("input[type='hidden'][name='azione.key']").attr("disabled", true);
			$("input[type='hidden'][name='azione.config.codice']").val($(this).find("option:selected").data("config-codice"));
		}
	});
	
	$("input[name='flagApprovazioneDataAttuazione']").on('change', function(event) {
		if ($(this).is(":checked")) {
			$("input[type='text'][name='dataAttuazione']").attr("disabled", true).val("");
			$("input[type='hidden'][name='dataAttuazione']").attr("disabled", false).val("");
			$("input[name='flagApprovazioneDataAttuazione']").val("Y");
		} else {
			$("input[type='text'][name='dataAttuazione']").attr("disabled", false).val("");
			$("input[type='hidden'][name='dataAttuazione']").attr("disabled", true).val("");
			$("input[name='flagApprovazioneDataAttuazione']").val("");
		}
	});
	
	$("input[name='flagApprovazioneDataTermine']").on('change', function(event) {
		if ($(this).is(":checked")) {
			$("input[type='text'][name='dataTermine']").attr("disabled", true).val("");
			$("input[type='hidden'][name='dataTermine']").attr("disabled", false).val("");
			$("input[name='flagApprovazioneDataTermine']").val("Y");
		} else {
			$("input[type='text'][name='dataTermine']").attr("disabled", false).val("");
			$("input[type='hidden'][name='dataTermine']").attr("disabled", true).val("");
			$("input[name='flagApprovazioneDataTermine']").val("");
		}
	});
	
	$("input[type='checkbox'][name='flagStaff']").on('change', function(event) {
		if ($(this).is(":checked")) {
			$("input[type='hidden'][name='flagStaff']").prop('disabled', true);
		} else {
			$("input[type='hidden'][name='flagStaff']").prop('disabled', false).val("");
		}
	});
	
	$("input[type='checkbox'][name='flagFunzione']").on('change', function(event) {
		if ($(this).is(":checked")) {
			$("select[name='funzioniSourceSelect']").prop('disabled', false).val("").selectpicker('refresh');
		} else {
			$("select[name='funzioniSourceSelect']").prop('disabled', true).val("").selectpicker('refresh');
			$("input[type='hidden'][name^='unitaOrganizzativaFunzioni'][name$='.funzioneSource.codice']").remove();
		}
	});
	
	$("select[name='funzioniSourceSelect']").on('changed.bs.select', function(event, clickedIndex, isSelected, previousValue) {
		var $div = $(this).closest("div.form-group");
		if (isSelected) {
			$($div).append("<input type='hidden' name='unitaOrganizzativaFunzioni[" + ($("input[type='hidden'][name^='unitaOrganizzativaFunzioni'][name$='.funzioneSource.codice']").length) + "].funzioneSource.codice' value='" + ($("select[name='funzioniSourceSelect'] option:eq(" + clickedIndex + ")").val()) + "' />");
		} else {
			$($div).find("input[type='hidden'][name^='unitaOrganizzativaFunzioni'][name$='.funzioneSource.codice'][value='" + ($("select[name='funzioniSourceSelect'] option:eq(" + clickedIndex + ")").val()) + "']").remove();
		}
	});
	
	$(document).on("click", '#indietro', function(event) {
		event.preventDefault();
		
		$(this).closest("form").attr("action", event.currentTarget.href);
		$(this).closest("form").submit();
	});
	
	$(document).on("click", '#salva', function(event) {
		var $form = $(this).closest("form");
		var $url = event.currentTarget.href;

		var message = '<p>Sei sicuro di voler procedere ?</p>';
		var callbackYes = function() {
			var callback = function() {
				$('#modal_confirm').remove();
				
				$form.attr("action", $url);
				$form.submit();
			};
			
			$(this).showModalProgress(event, callback);
		};
		
		$(this).showModalConfirm(event, message, undefined, callbackYes);
	});
});