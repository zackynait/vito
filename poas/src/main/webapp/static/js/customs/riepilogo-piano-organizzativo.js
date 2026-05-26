$(function() {
	$(document).on("change", "select[name='keyEnteGlobale'], select[name='keyPianoOrganizzativoGlobale']", function(event) {
		if ($(this).attr("name") == "keyEnteGlobale") {
			$("select[name='keyPianoOrganizzativoGlobale']").val("").selectpicker('refresh');
		}
		
		$(this).closest("form").submit();
	});
});