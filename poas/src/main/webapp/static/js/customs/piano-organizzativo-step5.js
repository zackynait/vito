$(function() {
	$("input[type='checkbox'][name='flagDocumenti']").on('change', function(event) {
		var flagDocumenti = $(this).prop('checked');
		$("input[type='checkbox'][name^='documentoEnti'][name$='.keyDocumento']:not([disabled])").each(function() {
			var $input = $(this);
			$input.closest("tr").find("input[type='hidden']").prop("disabled", !flagDocumenti);
			$input.prop("checked", flagDocumenti);
		});
		
		$("select[name^='documentoEnti'][name$='.keysEnte']").each(function() {
			var $select = $(this);
			$select.attr("disabled", !flagDocumenti).val("").selectpicker('refresh');
		});
	});
	
	$("input[type='checkbox'][name^='documentoEnti'][name$='.keyDocumento']").on('change', function(event) {
		var $input = $(this);
		$input.closest("tr").find("input[type='hidden']").prop("disabled", !$input.prop('checked'));
		$input.prop("checked", $input.prop('checked'));
		$input.closest("tr").find("select[name^='documentoEnti'][name$='.keysEnte']").attr("disabled", !$input.prop('checked')).val("").selectpicker('refresh');
	});
	
	$(document).on("click", "#indietro", function(event) {
		event.preventDefault();
		
		$("form#previousForm").attr("action", event.currentTarget.href);
		$("form#previousForm").submit();
	});
});