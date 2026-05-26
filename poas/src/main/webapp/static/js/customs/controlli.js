$(function() {
	$(document).on("click", '#controlla, #protocolla', function(event) {
		event.preventDefault();
		
		var $button = $(this);
		var message = '<p>Sei sicuro di voler procedere ?</p>';
		var callbackYes = function() {
			var callback = function() {
				$button.closest("form").attr("action", $button.attr("href"));
				$button.closest("form").find("input[name='uuid']").val($(this).closest("tr").data("uuid"));
				$button.closest("form").submit();
				
				$('#modal_confirm').remove();
			};
			
			$(this).showModalProgress(event, callback);
		};
		
		$(this).showModalConfirm(event, message, undefined, callbackYes);
	});
});