$(function() {
	$("select[name='keyStatoIniziale'], select[name='keyTipologiaEnte']").on("change", function() {
		$(this).closest("form").attr("enctype", "application/x-www-form-urlencoded");
		$("select[name='keyStatoFinale']").val("");
		$(this).closest("form").submit();
	});
	
	$("select[name='keyStatoFinale']").on("change", function() {
		if ($(this).find("option:selected").data("codice-config") == "STATO_APPROVATO" || $(this).find("option:selected").data("codice-config") == "STATO_APPROVATO_CON_PRESCRIZIONE") {
			$("input[name='dataApprovazione']").attr("disabled", false);
			$("input[type='file'][name='documentoDelibera']").filestyle('disabled', false);
			$("input[name='numeroDelibera']").attr("disabled", false);
		} else {
			$("input[name='dataApprovazione']").attr("disabled", true).val("");
			$("input[type='file'][name='documentoDelibera']").filestyle('clear');
			$("input[type='file'][name='documentoDelibera']").filestyle('disabled', true);
			$("input[name='numeroDelibera']").attr("disabled", true);
		}
	});
	
	$(document).on("click", '#salva', function(event) {
		event.preventDefault();
		
		var $form = $(this).closest("form");
		var $url = event.currentTarget.href;

		var message = '<p>Sei sicuro di voler procedere ?</p>';
		var callbackYes = function() {
			var callback = function() {
				$('#modal_confirm').remove();
				
				$form.attr("action", $url + "?_csrf=" + $form.find("input[type='hidden'][name='_csrf']").val());
				$form.submit();
			};
			
			$(this).showModalProgress(event, callback);
		};
		
		$(this).showModalConfirm(event, message, undefined, callbackYes);
	});
});