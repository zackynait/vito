$(function() {
	$(document).on("click", "button[name='pulisci']", function(event) {
		$(this).closest("form").find("select, input[type='text']").val("");
		$(this).closest("form").find("select").val("").selectpicker("refresh");
		$(this).closest("form").submit();
	});
	
	$("select[name='keyTipologiaAggregazioneFilter']").on('changed.bs.select', function(event, clickedIndex, isSelected, previousValue) {
		$("input[name='codiceTipologiaAggregazioneFilter']").val($(this).find("option:selected").data("codice"));
		
		if ($(this).find("option:selected").data("codice") == "") {
			$(this).parent().find('.filter-option-inner-inner').text($(this).find("option:selected").text());
			$("select[name='keyTempoFilter']").val($('select[name=keyTempoFilter] option:eq(0)').val()).selectpicker('refresh');
			$("select[name='keyEnteFilter']").val($('select[name=keyEnteFilter] option:eq(0)').val()).selectpicker('refresh');
		} else if ($(this).find("option:selected").data("codice") != "AGG_ENTE") {
			$(this).parent().find('.filter-option-inner-inner').text($(this).find("option:selected").text());
			$("select[name='keyEnteFilter']").val($('select[name=keyEnteFilter] option:eq(1)').val()).selectpicker('refresh');
		} else {
			$(this).parent().find('.filter-option-inner-inner').text($(this).find("option:selected").text());
			$("select[name='keyEnteFilter']").val($('select[name=keyEnteFilter] option:eq(0)').val()).selectpicker('refresh');
		}
		
		$(this).closest("form").submit();
	});
	
	$("select[name='keyEnteFilter']").on('show.bs.select', function(event, clickedIndex, isSelected, previousValue) {
		if ($("select[name='keyTipologiaAggregazioneFilter'] option:selected").data("codice") != "AGG_ENTE") {
			$("select[name='keyEnteFilter'] option[value='']").remove();
			$("select[name='keyEnteFilter']").selectpicker('refresh');
		}
	});
		
	$("select[name='keyTempoFilter'], select[name='keyEnteFilter']").on('changed.bs.select', function(event, clickedIndex, isSelected, previousValue) {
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
