$(function() {
	$(document).on("click", "button[name='pulisci']", function(event) {
		$(this).closest("form").find("select, input[type='text']").val("");
		$(this).closest("form").find("select").val("").selectpicker("refresh");
		$(this).closest("form").submit();
	});
	
	$(document).on("click", "#undo, #visualizza, #nuovo, #modifica, #elimina", function(event) {
		event.preventDefault();
		
		if ($(this).attr("id") == "nuovo") {
			$(this).closest("form").attr("action", event.currentTarget.href);
			$(this).closest("form").find("input[type='hidden'][name='operation']").val("INSERT");
			$(this).closest("form").submit();
		} else if ($(this).attr("id") == "modifica" || $(this).attr("id") == "visualizza") {
			$(this).closest("form").attr("action", event.currentTarget.href);
			$(this).closest("form").find("input[type='hidden'][name='operation']").val("MODIFY");
			$(this).closest("form").find("input[type='hidden'][name='key']").val($(this).closest("tr").data("funzione-key"));
			$(this).closest("form").submit();
		} else if ($(this).attr("id") == "undo") {
			var $form = $(this).closest("form").attr("action", event.currentTarget.href);
			$form.find("input[type='hidden'][name='operation']").val("UNDO");
			$form.find("input[type='hidden'][name='key']").val($(this).closest("tr").data("funzione-key"));

			var message = '<p>Sei sicuro di voler proseguire ?</p>';
			var callbackYes = function() {
				var callback = function() {
					$form.submit();
					$('#modal_confirm').remove();
				};
				
				$(this).showModalProgress(event, callback);
			};

			$(this).showModalConfirm(event, message, undefined, callbackYes);		
		} else if ($(this).attr("id") == "elimina") {
			if (parseInt($(this).closest("tr").data("numero-dipartimenti-funzionali")) > 0) {
				var message = '<p>Sar\u00E0 possibile eliminare la Funzione solo dopo aver eliminato le associazioni con i Dipartimenti Funzionali.</p>';
				$(this).showModalAlert(event, message);
			} else {
				var $form = $(this).closest("form").attr("action", event.currentTarget.href);
				$form.find("input[type='hidden'][name='operation']").val("DELETE");
				$form.find("input[type='hidden'][name='key']").val($(this).closest("tr").data("funzione-key"));
				
				var message = '<p>Sei sicuro di voler proseguire ?</p>';
				var callbackYes = function() {
					var callback = function() {
						$form.submit();
						$('#modal_confirm').remove();
					};
					
					$(this).showModalProgress(event, callback);
				};
				
				$(this).showModalConfirm(event, message, undefined, callbackYes);
			}
		}
	});
});