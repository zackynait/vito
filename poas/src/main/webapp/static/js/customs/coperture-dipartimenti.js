$(function() {
	$(document).on("click", "button[name='pulisci']", function(event) {
		$(this).closest("form").find("select, input[type='text']").val("");
		$(this).closest("form").find("input[type='checkbox']").attr("checked", false);
		$(this).closest("form").find("select").val("").selectpicker("refresh");
		$(this).closest("form").submit();
	});
	
	$(document).on("change", "input[type='checkbox'][name='flagTipologiaCoperturaFilter']", function(event) {
		if($(this).is(":checked")) {
			$(this).closest("form").find("select[name='keyTipologiaCoperturaFilter']").attr("disabled", true).selectpicker('refresh');
		} else {
			$(this).closest("form").find("select[name='keyTipologiaCoperturaFilter']").attr("disabled", false).selectpicker('refresh');
		}
	});
	
	$(document).on("click", "#visualizza, #modifica", function(event) {
		event.preventDefault();
		
		$(this).closest("form").attr("action", event.currentTarget.href);
		$(this).closest("form").find("input[type='hidden'][name='operation']").val("MODIFY");
		$(this).closest("form").find("input[type='hidden'][name='key']").val($(this).closest("tr").data("copertura-dipartimento-key"));
		$(this).closest("form").find("input[type='hidden'][name='categoria.config.codice']").val($(this).closest("tr").data("categoria-config-codice"));
		$(this).closest("form").submit();
	});
		
	$(document).on("click", '#confirm:not([disabled])', function(event) {
		event.preventDefault();
		
		var $id = $(this).attr("id");
		var $form = $(this).closest("form");
		var $url = event.currentTarget.href;

		var message = '<p>Proseguendo verranno confermate tutte le coperture selezionate e non sar\u00E0 pi\u00F9 possibile modificarle. Sei sicuro di voler procedere ?</p>';
		var callbackYes = function() {
			var callback = function() {
				$('#modal_confirm').remove();
				
				$form.attr("action", $url);
				$form.find("input[name='operation']").val($id.toUpperCase());
				$form.submit();
			};
			
			$(this).showModalProgress(event, callback);
		};
		
		$(this).showModalConfirm(event, message, undefined, callbackYes);
	});
});