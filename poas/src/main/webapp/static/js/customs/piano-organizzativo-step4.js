$(function() {
	$(document).on("click", "#indietro", function(event) {
		event.preventDefault();
		
		$("form#previousForm").attr("action", event.currentTarget.href);
		$("form#previousForm").submit();
	});
});