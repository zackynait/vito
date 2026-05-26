$(function() {
	if ($("#aggiungi").length == 0) {
		$(".summernote").summernote({lang: 'it-IT', toolbar: false});
		$(".note-editable").attr("contenteditable", false);
	} else {
		$(".summernote").summernote({
			lang: 'it-IT',
			toolbar: [
			    ['style', ['style']],
			    ['fontsize', ['fontsize']],
			    ['font', ['bold', 'italic', 'underline', 'clear']],
			    ['fontname', ['fontname']],
			    ['color', ['color']],
			    ['para', ['ul', 'ol', 'paragraph']],
			    ['height', ['height']],
			    ['insert', ['hr']],
			    ['table', ['table']]
			  ],
			  fontSizes: ['8','9','10','11','12','14','16','18','20','22','24','36','48','64'],
			  focus: false
		});
	}

	$(document).on("click", '#aggiungi, #salva, #elimina', function(event) {
		event.preventDefault();
		
		var $form = $(this).closest("form");
		var $url = event.currentTarget.href;
		
		if ($(this).attr("id") == "aggiungi") $form.find("input[name='operation']").val("INSERT");
		else if ($(this).attr("id") == "salva") $form.find("input[name='operation']").val("MODIFY");
		else if ($(this).attr("id") == "elimina") $form.find("input[name='operation']").val("DELETE");
		
		if ($(this).attr("id") == "aggiungi") {
			$form.attr("action", $url);
			$form.submit();
		} else {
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
		}
	});
});