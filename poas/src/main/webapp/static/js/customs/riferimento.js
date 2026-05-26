$(function() {
	$(document).on("click", '#indietro', function(event) {
		event.preventDefault();
		$("form[action='" + event.currentTarget.pathname + "']").submit();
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