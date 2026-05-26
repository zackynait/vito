$(function() {
	$(document).on("click", "#download", function(event) {
		event.preventDefault();
		$("form#nextForm").attr("action", event.currentTarget.href);
		$("form#nextForm").submit();
	});
});