$(function() {
	$(document).on("click", "#download", function(event) {
		event.preventDefault();
		$(this).closest("form").attr("action", event.currentTarget.href);
		$(this).closest("form").submit();
	});
	
	$(document).on("click", "#allega, #elimina, #genera", function(event) {
		event.preventDefault();
		
		if ($(this).attr("id") == "allega") {
			var url = event.currentTarget.href;
			var key = $(this).closest("tr").data("piano-organizzativo-documento-key");
			
			var callbackYes = function() {
				$('#modal_upload form').attr("action", url + "?_csrf=" + $("form input[type='hidden'][name='_csrf']").val());
				$('#modal_upload form').append($("form input[type='hidden'][name='key']").clone().removeAttr("id").val(key))
				$('#modal_upload form').submit();
			};
			
			$(this).showModalUpload(event, undefined, callbackYes);
		} else if ($(this).attr("id") == "elimina") {
			var $form = $(this).closest("form").attr("action", event.currentTarget.href);
			$form.find("input[type='hidden'][name='key']").val($(this).closest("tr").data("piano-organizzativo-documento-key"));
			
			var message = '<p>Sei sicuro di voler proseguire ?</p>';
			var callbackYes = function() {
				var callback = function() {
					$form.submit();
					$('#modal_confirm').remove();
				};
				
				$(this).showModalProgress(event, callback);
			};
			
			$(this).showModalConfirm(event, message, undefined, callbackYes);
		} else if ($(this).attr("id") == "genera") {
			var $form = $(this).closest("form").attr("action", event.currentTarget.href);
			$form.find("input[type='hidden'][name='key']").val($(this).closest("tr").data("piano-organizzativo-documento-key"));
			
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