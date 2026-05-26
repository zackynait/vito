$(function() {
	$("input[name='dataRilevazione']").datepicker()
		.on("changeDate", function(event) {
			var date = new Date(event.date);
			date.setDate(date.getDate()+30);
			$("input[name='dataScadenza']").datepicker('update', new Date(date.getFullYear(), date.getMonth(), 15));
		});
		
	$(document).on("click", "#indietro", function(event) {
		event.preventDefault();
		
		$(this).closest("form").attr("action", event.currentTarget.href);
		$(this).closest("form").submit();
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