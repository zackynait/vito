$(function() {
	$(document).on("click", "button[name='pulisci']", function(event) {
		$(this).closest("form").find("select, input[type='text']").val("");
		$(this).closest("form").find("select").val("").selectpicker("refresh");
		$(this).closest("form").submit();
	});
	
	$(document).on("changed.bs.select", "select[name='keyTempoFilter'], select[name='keyRilevazioneFilter'], select[name='keyTipologiaEnteFilter']", function(event, clickedIndex, isSelected, previousValue) {
		$(this).closest("form").submit();
	});
	
	$(document).on("click", '#export', function(event) {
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