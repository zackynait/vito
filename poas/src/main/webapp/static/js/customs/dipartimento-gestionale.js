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
	
	$("select[name='dipartimentoGestionaleSource.codice']").on('loaded.bs.select', function(event, clickedIndex, isSelected, previousValue) {
		$(this).parent().find('.filter-option-inner-inner').text($(this).find("option:selected").text());
	});
	
	$("select[name='dipartimentoGestionaleSource.codice']").on('changed.bs.select', function(event, clickedIndex, isSelected, previousValue) {
		$(this).parent().find('.filter-option-inner-inner').text($(this).find("option:selected").text());
		$(this).closest("form").find("input[name='descrizione']").val($(this).find("option:selected").attr("title"));
		$(this).closest("form").submit();
	});
	
	$("select[name='azione.key']").on('changed.bs.select', function(event, clickedIndex, isSelected, previousValue) {
		if ($(this).find("option:selected").data("codice-config") == "AZIONE_CAMBIO_DENOMINAZIONE") {
			$("input[type='text'][name='descrizione']").attr("disabled", false);
			$("input[type='hidden'][name='descrizione']").attr("disabled", true);
			
			$("input[type='text'][name='dataAttuazione']").attr("disabled", false).val("");
			$("input[type='hidden'][name='dataAttuazione']").attr("disabled", true).val("");
			
			$("input[type='checkbox'][name='flagApprovazioneDataAttuazione']").attr("disabled", false).prop("checked", false);
			$("input[type='hidden'][name='flagApprovazioneDataAttuazione']").attr("disabled", true);
			
			$("input[type='text'][name='dataTermine']").attr("disabled", true).val("");
			$("input[type='hidden'][name='dataTermine']").attr("disabled", false).val("");
			
			$("input[type='checkbox'][name='flagApprovazioneDataTermine']").attr("disabled", true).prop("checked", false);
			$("input[type='hidden'][name='flagApprovazioneDataTermine']").attr("disabled", false);

			$("input[type='hidden'][name='azione.key']").attr("disabled", true);
			$("input[type='hidden'][name='azione.config.codice']").val($(this).find("option:selected").data("codice-config"));
		} else if ($(this).find("option:selected").data("codice-config") == "AZIONE_SOPPRIMERE") {
			$("input[type='text'][name='descrizione']").attr("disabled", true).val($("input[type='text'][name='descrizione']").data("descrizione"));
			$("input[type='hidden'][name='descrizione']").attr("disabled", false).val($("input[type='text'][name='descrizione']").data("descrizione"));

			$("input[type='text'][name='dataAttuazione']").attr("disabled", true).val($("input[type='text'][name='dataAttuazione']").data("data-attuazione"));
			$("input[type='hidden'][name='dataAttuazione']").attr("disabled", false).val($("input[type='text'][name='dataAttuazione']").data("data-attuazione"));
			
			$("input[type='checkbox'][name='flagApprovazioneDataAttuazione']").attr("disabled", true).prop("checked", $("input[type='checkbox'][name='flagApprovazioneDataAttuazione']").data("flag-attivazione-dta") == "Y" ? true : false);
			$("input[type='hidden'][name='flagApprovazioneDataAttuazione']").attr("disabled", false).val($("input[type='checkbox'][name='flagApprovazioneDataAttuazione']").data("flag-attivazione-dta"));
		
			$("input[type='text'][name='dataTermine']").attr("disabled", false).val("");
			$("input[type='hidden'][name='dataTermine']").attr("disabled", true).val("");
			
			$("input[type='checkbox'][name='flagApprovazioneDataTermine']").attr("disabled", false);
			$("input[type='hidden'][name='flagApprovazioneDataTermine']").attr("disabled", true);
			
			$("input[type='hidden'][name='azione.key']").attr("disabled", true);
			$("input[type='hidden'][name='azione.config.codice']").val($(this).find("option:selected").data("codice-config"));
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
	
	$(document).on("click", '#indietro', function(event) {
		event.preventDefault();
		
		$(this).closest("form").attr("action", event.currentTarget.href);
		$(this).closest("form").submit();
	});
	
	$(document).on("click", '#salva', function(event) {
		event.preventDefault();
		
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