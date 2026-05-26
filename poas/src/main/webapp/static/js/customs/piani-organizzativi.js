$(function() {
	$(document).on("click", "button[name='pulisci']", function(event) {
		$(this).closest("form").find("select, input[type='text']").val("");
		$(this).closest("form").find("select").val("").selectpicker("refresh");
		$(this).closest("form").submit();
	});
	
	$(document).on("click", "#export", function(event) {
		event.preventDefault();
		
		$("form[name='exportPianiOrganizzativiForm']>input[type='hidden']").remove();
		$(this).closest("form").find("select").each(function() {
			$("form[name='exportPianiOrganizzativiForm']").append("<input type='hidden' name='" + $(this).attr("name") + "' value='" + $(this).val() + "' />");
		});
		
		$("form[name='exportPianiOrganizzativiForm']").attr("action", event.currentTarget.href);
		$("form[name='exportPianiOrganizzativiForm']").submit();
	});	
	
	$(document).on("click", "#visualizza, #nuovo, #modifica, #elimina", function(event) {
		event.preventDefault();
		
		var $form = $(this).closest("form").attr("action", event.currentTarget.href);
		var $tr = $(this).closest("tr");
		
		if ($(this).attr("id") == "nuovo") {
			$form.submit();
		} else if ($(this).attr("id") == "modifica" || $(this).attr("id") == "visualizza") {
			$form.find("input[type='hidden'][name='operation']").val("MODIFY");
			$form.find("input[type='hidden'][name='key']").val($tr.data("piano-organizzativo-key"));
			$form.submit();
		} else if ($(this).attr("id") == "elimina") {
			var message = '<p>Verranno eliminati tutti i dati del Piano di Organizzazione selezionato e verr\u00E0 contestualmente ripristinata la versione precedente.<br/>Sei sicuro di voler proseguire ?</p>';
			var callbackYes = function() {
				var callback = function() {
					$form.find("input[type='hidden'][name='operation']").val("DELETE");
					$form.find("input[type='hidden'][name='key']").val($tr.data("piano-organizzativo-key"));
					$form.submit();
					
					$('#modal_confirm').remove();
				};
				
				$(this).showModalProgress(event, callback);
			};
			
			$(this).showModalConfirm(event, message, undefined, callbackYes);
		}
	});
});