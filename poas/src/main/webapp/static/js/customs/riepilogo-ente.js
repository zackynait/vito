$(function() {
	$(document).on("change", "select[name='keyEnteGlobale']", function(event) {
		$(this).closest("form").submit();
	});
});