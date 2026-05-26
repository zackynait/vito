$(function() {
	$("select[name='tipologiaCopertura.key']").on('changed.bs.select', function(event, clickedIndex, isSelected, previousValue) {
		var flagTitolareAttivo = $(this).find("option:selected").data("flag-titolare-attivo");
		
		if (flagTitolareAttivo == "Y") {
			$("input[name='nominativoTitolare']").prop("disabled", false).val("");
			$("input[name='codiceFiscaleTitolare']").prop("disabled", false).val("");
		} else {
			$("input[name='nominativoTitolare']").prop("disabled", true).val("");
			$("input[name='codiceFiscaleTitolare']").prop("disabled", true).val("");
		}
		
		$("input[type='hidden'][name='tipologiaCopertura.flagTitolareAttivo']").val(flagTitolareAttivo);
	});
		
	$(document).on("click", '#salva', function(event) {
		event.preventDefault();
		
		var $id = $(this).attr("id");
		var $form = $(this).closest("form");
		var $url = event.currentTarget.href;

		var message = '<p>Sei sicuro di voler procedere ?</p>';
		var callbackYes = function() {
			var callback = function() {
				$('#modal_confirm').remove();
				
				$form.attr("action", $url);
				$form.find("input[name='operation']").val("MODIFY");
				$form.submit();
			};
			
			$(this).showModalProgress(event, callback);
		};
		
		$(this).showModalConfirm(event, message, undefined, callbackYes);
	});
});