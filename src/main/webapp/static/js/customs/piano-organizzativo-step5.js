$(function() {
	// Aggiungi controllo per verificare che gli elementi esistano
	if ($("input[type='checkbox'][name='flagDocumenti']").length === 0) {
		console.error('Checkbox flagDocumenti non trovato - possibile errore di caricamento');
		return;
	}
	
	// Inizializza lo stato dei dropdown basandosi sui checkbox già selezionati
	$("input[type='checkbox'][name^='documentoEnti'][name$='.keyDocumento']").each(function() {
		var $input = $(this);
		var isChecked = $input.prop('checked');
		var $select = $input.closest("tr").find("select[name^='documentoEnti'][name$='.keysEnte']");
		
		// Se il checkbox è pre-selezionato (POAS semplificato), abilita il dropdown
		if (isChecked) {
			$input.closest("tr").find("input[type='hidden']").prop("disabled", false);
			$select.attr("disabled", false);
			$select.selectpicker('refresh');
		} else {
			$input.closest("tr").find("input[type='hidden']").prop("disabled", true);
			$select.attr("disabled", true);
			$select.val("").selectpicker('refresh');
		}
	});
	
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
	
	// Impedisce l'apertura del dropdown quando è disabilitato
	$(document).on("show.bs.select", "select[name^='documentoEnti'][name$='.keysEnte']", function(e) {
		if ($(this).prop('disabled')) {
			e.preventDefault();
			return false;
		}
	});
	
	$(document).on("click", "#indietro", function(event) {
		event.preventDefault();
		
		$("form#previousForm").attr("action", event.currentTarget.href);
		$("form#previousForm").submit();
	});
});