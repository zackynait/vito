$(function() {
	$(document).on("click", "#modifica", function(event) {
		event.preventDefault();
		
		if ($(this).attr("id") == "modifica") {
			$(this).closest("form").attr("action", event.currentTarget.href);
			$(this).closest("form").find("input[type='hidden'][name='operation']").val("MODIFY");
			$(this).closest("form").find("input[type='hidden'][name='key']").val($(this).closest("tr").data("parametro-key"));
			$(this).closest("form").submit();
		}
	});
});