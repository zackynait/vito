$(function() {
	$(document).on("click", "button[name='pulisci']", function(event) {
		$(this).closest("form").find("select, input[type='text']").val("");
		$(this).closest("form").find("select").val("").selectpicker("refresh");
		$(this).closest("form").submit();
	});
	
	$(document).on("click", "#visualizza, #nuovo, #modifica, #elimina", function(event) {
		event.preventDefault();
		
		if ($(this).attr("id") == "visualizza") {
			$(this).closest("form").attr("action", event.currentTarget.href);
			$(this).closest("form").find("input[type='hidden'][name='operation']").val("MODIFY");
			$(this).closest("form").find("input[type='hidden'][name='key']").val($(this).closest("tr").data("contatto-key"));
			$(this).closest("form").submit();
		} else if ($(this).attr("id") == "nuovo") {
			$(this).closest("form").attr("action", event.currentTarget.href);
			$(this).closest("form").find("input[type='hidden'][name='operation']").val("INSERT");
			$(this).closest("form").submit();
		} else if ($(this).attr("id") == "modifica") {
			$(this).closest("form").attr("action", event.currentTarget.href);
			$(this).closest("form").find("input[type='hidden'][name='operation']").val("MODIFY");
			$(this).closest("form").find("input[type='hidden'][name='key']").val($(this).closest("tr").data("contatto-key"));
			$(this).closest("form").submit();
		} else if ($(this).attr("id") == "elimina") {
			var $form = $(this).closest("form").attr("action", event.currentTarget.href);
			$form.find("input[type='hidden'][name='operation']").val("DELETE");
			$form.find("input[type='hidden'][name='key']").val($(this).closest("tr").data("contatto-key"));
			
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
	});
});