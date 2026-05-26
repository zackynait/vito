$(function() {
	$(document).on("change", "select[name='keyEnteGlobale'], select[name='keyRilevazioneGlobale']", function(event) {
		if ($(this).attr("name") == "keyEnteGlobale") {
			$("select[name='keyRilevazioneGlobale']").val("").selectpicker('refresh');
		}
		
		$(this).closest("form").submit();
	});
});