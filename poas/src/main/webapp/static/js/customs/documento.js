$(function() {
	$("select[name='tipologiaCaricamento.key']").on('changed.bs.select', function(event, clickedIndex, isSelected, previousValue) {
		event.preventDefault();

		if ($(this).find("option:selected").data("codice-config") != undefined && $(this).find("option:selected").data("codice-config") == "TIPO_CARICAMENTO_PRE_CARICATO") {
			$("select[name='documentoDaPrecaricare.key']").prop('disabled', false).val("").selectpicker('refresh');
		} else {
			$("select[name='documentoDaPrecaricare.key']").prop('disabled', true).val("").selectpicker('refresh');
		}
		
		$("input[name='tipologiaCaricamento.config.codice']").val($(this).find("option:selected").data("codice-config"));
	});
	
	$(document).on("click", "#indietro", function(event) {
		event.preventDefault();
		
		var $url = event.currentTarget.href;
		$(this).closest("form").attr("action", $url);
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