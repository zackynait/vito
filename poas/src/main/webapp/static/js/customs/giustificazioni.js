$(function() {
	$(document).on("click", "button[name='pulisci']", function(event) {
		$(this).closest("form").find("select, input[type='text']").val("");
		$(this).closest("form").find("select").val("").selectpicker("refresh");
		$(this).closest("form").submit();
	});
	
	$(document).on("click", '#mostra', function(event) {
		event.preventDefault();
		
		var uuidControllo = $(this).closest("tr").data("uuid-controllo");
		var keyGiustificazione = $(this).closest("tr").data("giustificazione-key");
		var flagDisabled = $(this).data("flag-disabled");
		
		$("#alert-error, #alert-warning, #alert-message").fadeTo(3000, 0).slideUp(1000, function() {
			$(this).remove();
		});
		
		$.get(contextPath + "/static/modals/giustificazione.html", function(data) {
			$("body").append(data);
		}).done(function() {
			$.ajax({
				type: "GET",
				cache: false,
				url: contextPath + "/piano-organizzativo/proposta/giustificazioni/load/" + keyGiustificazione,
				dataType: "json",
				success: function(data, textStatus, jqXHR) {
					if (data != -1) {
						$('#modal_giustificazione form').attr("action", contextPath + "/piano-organizzativo/proposta/giustificazioni/manage/" + uuidControllo);
						$('#modal_giustificazione form').append($("form[name='giustificazioniForm'] input[type='hidden'][name='_csrf']").clone().removeAttr("id"));
						$('#modal_giustificazione form').append('<input type="hidden" name="operation" value="MODIFY" />');
						$('#modal_giustificazione form').append('<input type="hidden" name="key" value="' + keyGiustificazione + '" />');
						$('#modal_giustificazione form').find("input[name='codiceControllo']").val(data.codiceControllo);
						$('#modal_giustificazione form').find("input[name='descrizioneControllo']").val(data.descrizioneControllo);
						$('#modal_giustificazione form').find("input[name='testoErrore']").val(data.testoErrore);
						$('#modal_giustificazione form').find("textarea").val(data.testoGiustificazione);

						if (flagDisabled == "Y") {
							$('#modal_giustificazione form').find(".modal-footer").remove();
							$('#modal_giustificazione form textarea').attr("disabled", true);
						} else {
							$('#modal_giustificazione form').find("button[name='salva']").attr("disabled", false);
						}
			
						$('#modal_giustificazione').modal({backdrop: 'static', keyboard: false}, 'show');
					} else {
						var message = '<div id="alert-error" class="alert alert-danger alert-dismissible"><a href="#" class="close" data-dismiss="alert">&times;</a><strong>' + data.descrizione + '</strong></div>';
						$(document).find("div#content").prepend(message);
					}
				}
			});
		});
	});
	
	$(document).on("click", '#modal_giustificazione button[name="salva"]', function(event) {
		event.preventDefault();
		
		var $form = $(this).closest("form");
		var callback = function() {
			$form.submit();
			$('#modal_giustificazione').remove();
		};
		
		$(this).showModalProgress(event, callback);
	});

	$(document).on("click", '#export', function(event) {
		event.preventDefault();
		
		$("form[name='exportGiustificazioniForm']>input[type='hidden']").remove();
		$(this).closest("form").find("input").each(function() {
			$("form[name='exportGiustificazioniForm']").append("<input type='hidden' name='" + $(this).attr("name") + "' value='" + $(this).val() + "' />");
		});
		
		$("form[name='exportGiustificazioniForm']").attr("action", event.currentTarget.href);
		$("form[name='exportGiustificazioniForm']").submit();
	});
		
	$(document).on("click", '#visualizza', function(event) {
		event.preventDefault();
		
		$(this).closest("form").attr("action", event.currentTarget.href);
		$(this).closest("form").find("input[type='hidden'][name='key']").val($(this).closest("tr").data("giustificazione-key"));
		$(this).closest("form").submit();
	});
	
	$(document).on("click", '#conferma', function(event) {
		event.preventDefault();
		
		var $form = $(this).closest("form");
		var $url = event.currentTarget.href;

		var message = '<p>Sei sicuro di voler procedere ?</p>';
		var callbackYes = function() {
			var callback = function() {
				$('#modal_confirm').remove();
				
				$form.attr("action", $url);
				$form.find("input[type='hidden'][name='operation']").val("CONFIRM");
				$form.submit();
			};
			
			$(this).showModalProgress(event, callback);
		};
		
		$(this).showModalConfirm(event, message, undefined, callbackYes);
	});
});