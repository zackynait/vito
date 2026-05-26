$(function() {
	$(document).on("click", "button[name='pulisci']", function(event) {
		$(this).closest("form").find("select, input[type='text']").val("");
		$(this).closest("form").find("select").val("").selectpicker("refresh");
		$(this).closest("form").submit();
	});
	
	$(document).on("click", '#modify', function(event) {
		event.preventDefault();
		
		var $form = $(this).closest("form");
		$form.attr("action", event.currentTarget.href);
		$form.find("input[name='key']").val($(this).closest("tr").data("rilevazione-key"));
		$form.find("input[name='operation']").val($(this).attr("id").toUpperCase());
		$form.submit();
	});
});