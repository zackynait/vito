$(function() {
	$(document).on("click", "#indietro", function(event) {
		event.preventDefault();
		
		$("form#previousForm").attr("action", event.currentTarget.href);
		$("form#previousForm").submit();
	});
	
	$(document).on("click", "button[name='conferma']", function(event) {
		var $button = $(this);
		
		var message = '<p>Sei sicuro di voler procedere ?</p>';
		var callbackYes = function() {
			var callback = function() {
				$button.closest("form").submit();
				$('#modal_confirm').remove();
			};
			
			$(this).showModalProgress(event, callback);
		};
		
		$(this).showModalConfirm(event, message, undefined, callbackYes);
	});
});