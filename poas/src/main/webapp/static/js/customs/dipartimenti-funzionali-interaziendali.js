$(function() {
	$(document).on("click", "button[name='pulisci']", function(event) {
		$(this).closest("form").find("select, input[type='text']").val("");
		$(this).closest("form").find("select").val("").selectpicker("refresh");
		$(this).closest("form").submit();
	});
	
	$(document).on("click", "#undo, #visualizza, #nuovo, #modifica, #elimina", function(event) {
		event.preventDefault();
	
		if ($(this).attr("id") == "visualizza") {
			$(this).closest("form").attr("action", event.currentTarget.href);
			$(this).closest("form").find("input[type='hidden'][name='operation']").val("MODIFY");
			$(this).closest("form").find("input[type='hidden'][name='key']").val($(this).closest("tr").data("dipartimento-funzionale-key"));
			$(this).closest("form").submit();
		} else if ($(this).attr("id") == "nuovo") {
			var $form = $(this).closest("form").attr("action", event.currentTarget.href);
			$form.find("input[type='hidden'][name='operation']").val("INSERT");
			
			var message = '<p>Prosegui solo se sei un Ente Capofila; qualora fossi un Ente Aggregato vedrai il Dipartimento Funzionale non appena il proprio capofila lo avr\u00E0 inserito nel sistema. Sei sicuro di voler continuare?</p>';
			var callbackYes = function() {
				$form.submit();
				$('#modal_confirm').modal('hide').data('bs.modal', null);
			};
			
			$(this).showModalConfirm(event, message, undefined, callbackYes);
		} else if ($(this).attr("id") == "modifica") {
			$(this).closest("form").attr("action", event.currentTarget.href);
			$(this).closest("form").find("input[type='hidden'][name='operation']").val("MODIFY");
			$(this).closest("form").find("input[type='hidden'][name='key']").val($(this).closest("tr").data("dipartimento-funzionale-key"));
			$(this).closest("form").submit();
		} else if ($(this).attr("id") == "undo") { 
			var $form = $(this).closest("form").attr("action", event.currentTarget.href);
			$form.find("input[type='hidden'][name='operation']").val("UNDO");
			$form.find("input[type='hidden'][name='key']").val($(this).closest("tr").data("dipartimento-funzionale-key"));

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
			var message;
			
			if (parseInt($(this).closest("tr").data("numero-unita-organizzative")) > 0) {
				message = '<p>Il Dipartimento Funzionale raggruppa una o pi\u00F9 Strutture. Proseguire eliminando anche le associazioni ?</p>';
			} else {
				message = '<p>Sei sicuro di voler proseguire ?</p>';
			}
			
			var $form = $(this).closest("form").attr("action", event.currentTarget.href);
			$form.find("input[type='hidden'][name='operation']").val("DELETE");
			$form.find("input[type='hidden'][name='key']").val($(this).closest("tr").data("dipartimento-funzionale-key"));
			
			var callbackYes = function() {
				var callback = function() {
					$form.submit();
					$('#modal_confirm').remove();
				};
				
				$(this).showModalProgress(event, callback);
			};
			
			$(this).showModalConfirm(event, message, undefined, callbackYes);
		}
	});
});