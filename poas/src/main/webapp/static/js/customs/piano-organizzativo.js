$(function() {
	$("input[type='checkbox'][name='flagDocumenti']").on('change', function(event) {
		var flagDocumenti = $(this).prop('checked');
		$("input[type='checkbox'][name^='pianoOrganizzativoDocumenti'][name$='.documento.key']:not([disabled])").each(function() {
			var $input = $(this);
			$input.closest("tr").find("input[type='hidden']").prop("disabled", !flagDocumenti);
			$input.prop("checked", flagDocumenti);
		});
	});
	
	$("input[type='checkbox'][name^='pianoOrganizzativoDocumenti'][name$='.documento.key']").on('change', function(event) {
		var $input = $(this);
		$input.closest("tr").find("input[type='hidden'][name='pianoOrganizzativoDocumenti[" + $input.closest("tr").index() + "].key']").prop("disabled", !$input.prop("checked"));
	});
	
	$(document).on("click", '#indietro', function(event) {
		event.preventDefault();
		$(this).closest("form").submit();
	});
	
	$(document).on("click", '#salva', function(event) {
		var $button = $(this);
		var $url = event.currentTarget.href;
		
		var message = '<p>Sei sicuro di voler procedere ?</p>';
		var callbackYes = function() {
			var callback = function() {
				$button.closest("form").attr("action", $url);
				$button.closest("form").submit();
				$('#modal_confirm').remove();
			};
			
			$(this).showModalProgress(event, callback);
		};
		
		$(this).showModalConfirm(event, message, undefined, callbackYes);
	});
});