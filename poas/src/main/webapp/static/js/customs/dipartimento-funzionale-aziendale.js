$(function() {
	$('.summernote').summernote({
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
	
	$("input[name='dataAttuazione']")
		.datepicker('setStartDate', $.fn.datepicker.DPGlobal.parseDate($("[data-inizio-validita]").data("inizio-validita"), "dd/mm/yyyy"))
		.datepicker('setEndDate', $.fn.datepicker.DPGlobal.parseDate($("[data-fine-validita]").data("fine-validita"), "dd/mm/yyyy"));
	$("input[name='dataTermine']")
		.datepicker('setStartDate', $.fn.datepicker.DPGlobal.parseDate($("[data-inizio-validita]").data("inizio-validita"), "dd/mm/yyyy"))
		.datepicker('setEndDate', $.fn.datepicker.DPGlobal.parseDate($("[data-fine-validita]").data("fine-validita"), "dd/mm/yyyy"));
	
	$("select[name='dipartimentoFunzionaleSource.codice']").on('loaded.bs.select', function(event, clickedIndex, isSelected, previousValue) {
		$(this).parent().find('.filter-option-inner-inner').text($(this).find("option:selected").text());
	});
	
	$("select[name='dipartimentoFunzionaleSource.codice']").on('changed.bs.select', function(event, clickedIndex, isSelected, previousValue) {
		$(this).parent().find('.filter-option-inner-inner').text($(this).find("option:selected").text());
		$(this).closest("form").find("input[name='descrizione']").val($(this).find("option:selected").attr("title"));
		$(this).closest("form").submit();
	});
	
	$("select[name='azione.key']").on('changed.bs.select', function(event, clickedIndex, isSelected, previousValue) {
		if ($(this).find("option:selected").data("codice-config") == "AZIONE_CAMBIO_DENOMINAZIONE") {
			$("input[type='text'][name='descrizione']").attr("disabled", false);
			$("input[type='hidden'][name='descrizione']").attr("disabled", true);
			
			$("input[type='text'][name='dataAttuazione']").attr("disabled", false).val("");
			$("input[type='hidden'][name='dataAttuazione']").attr("disabled", true).val("");
			
			$("input[type='checkbox'][name='flagApprovazioneDataAttuazione']").attr("disabled", false).prop("checked", false);
			$("input[type='hidden'][name='flagApprovazioneDataAttuazione']").attr("disabled", true);
			
			$("input[type='text'][name='dataTermine']").attr("disabled", true).val("");
			$("input[type='hidden'][name='dataTermine']").attr("disabled", false).val("");
			
			$("input[type='checkbox'][name='flagApprovazioneDataTermine']").attr("disabled", true).prop("checked", false);
			$("input[type='hidden'][name='flagApprovazioneDataTermine']").attr("disabled", false);
			
			$("input[type='hidden'][name='azione.key']").attr("disabled", true);
			$("input[type='hidden'][name='azione.config.codice']").val($(this).find("option:selected").data("codice-config"));
		} else if ($(this).find("option:selected").data("codice-config") == "AZIONE_SOPPRIMERE") {
			$("input[type='text'][name='descrizione']").attr("disabled", true).val($("input[type='text'][name='descrizione']").data("descrizione"));
			$("input[type='hidden'][name='descrizione']").attr("disabled", false).val($("input[type='text'][name='descrizione']").data("descrizione"));

			$("input[type='text'][name='dataAttuazione']").attr("disabled", true).val($("input[type='text'][name='dataAttuazione']").data("data-attuazione"));
			$("input[type='hidden'][name='dataAttuazione']").attr("disabled", false).val($("input[type='text'][name='dataAttuazione']").data("data-attuazione"));
			
			$("input[type='checkbox'][name='flagApprovazioneDataAttuazione']").attr("disabled", true).prop("checked", $("input[type='checkbox'][name='flagApprovazioneDataAttuazione']").data("flag-attivazione-dta") == "Y" ? true : false);
			$("input[type='hidden'][name='flagApprovazioneDataAttuazione']").attr("disabled", false).val($("input[type='checkbox'][name='flagApprovazioneDataAttuazione']").data("flag-attivazione-dta"));
			
			$("input[type='text'][name='dataTermine']").attr("disabled", false).val("");
			$("input[type='hidden'][name='dataTermine']").attr("disabled", true).val("");
			
			$("input[type='checkbox'][name='flagApprovazioneDataTermine']").attr("disabled", false);
			$("input[type='hidden'][name='flagApprovazioneDataTermine']").attr("disabled", true);
			
			$("input[type='hidden'][name='azione.key']").attr("disabled", true);
			$("input[type='hidden'][name='azione.config.codice']").val($(this).find("option:selected").data("codice-config"));
		}
	});
	
	$("input[name='flagApprovazioneDataAttuazione']").on('change', function(event) {
		if ($(this).is(":checked")) {
			$("input[type='text'][name='dataAttuazione']").attr("disabled", true).val("");
			$("input[type='hidden'][name='dataAttuazione']").attr("disabled", false).val("");
			$("input[name='flagApprovazioneDataAttuazione']").val("Y");
		} else {
			$("input[type='text'][name='dataAttuazione']").attr("disabled", false).val("");
			$("input[type='hidden'][name='dataAttuazione']").attr("disabled", true).val("");
			$("input[name='flagApprovazioneDataAttuazione']").val("");
		}
	});
	
	$("input[name='flagApprovazioneDataTermine']").on('change', function(event) {
		if ($(this).is(":checked")) {
			$("input[type='text'][name='dataTermine']").attr("disabled", true).val("");
			$("input[type='hidden'][name='dataTermine']").attr("disabled", false).val("");
			$("input[name='flagApprovazioneDataTermine']").val("Y");
		} else {
			$("input[type='text'][name='dataTermine']").attr("disabled", false).val("");
			$("input[type='hidden'][name='dataTermine']").attr("disabled", true).val("");
			$("input[name='flagApprovazioneDataTermine']").val("");
		}
	});
	
	$(document).on("click", '#indietro', function(event) {
		event.preventDefault();
		
		$(this).closest("form").attr("action", event.currentTarget.href);
		$(this).closest("form").submit();
	});
	
	$(document).on("click", '#salva', function(event) {
		var $form = $(this).closest("form");
		var $url = event.currentTarget.href;

		var message = '<p>Sei sicuro di voler procedere ?</p>';
		var callbackYes = function() {
			var callback = function() {
				$('#modal_confirm').remove();
				if ($('.summernote').summernote('isEmpty')) $('.summernote').summernote("code", "");

				$form.attr("action", $url);
				$form.submit();
			};
			
			$(this).showModalProgress(event, callback);
		};
		
		$(this).showModalConfirm(event, message, undefined, callbackYes);
	});
	
	$(document).on("load-unita-organizzative", '#modal_unita_organizzative', function() {
		$.ajax({
			type: "GET",
			cache: false,
			url: contextPath + "/piano-organizzativo/proposta/dipartimenti-funzionali/unita-organizzative/load",
			dataType: "json",
			error: function(jqXHR, textStatus, errorThrown) {
				var message = jqXHR.responseJSON;
				$('#modal_unita_organizzative').find('tbody').append(
					'<tr><td class="text-center text-error" colspan="7">'+ message + '</td></tr>'
				);
			},
			success: function(data, textStatus, jqXHR) {
				var unitaOrganizzativeSelected = new Array;
				$("input[type='hidden'][name^='dipartimentoFunzionaleUnitaOrganizzative'][name$='.unitaOrganizzativa.key']").each(function() {
					unitaOrganizzativeSelected.push($(this).val());
				});
				
				$('#modal_unita_organizzative').find('tbody').empty();
				if (data.length == 0 || data.length == unitaOrganizzativeSelected.length) {
					$('#modal_unita_organizzative').find('tbody').append(
						'<tr><td class="text-center" colspan="7">Nessuna struttura presente.</td></tr>'
					);
				}
				
				for (var count=0; count<data.length; count++) {
					var key = data[count].key;
					var codiceDipartimento = data[count].dipartimentoGestionale.codice;
					var descrizioneDipartimento = data[count].dipartimentoGestionale.descrizione;
					var codice = data[count].codice;
					var descrizione = data[count].descrizione;
					var codicePresidio = data[count].presidioSource.codice;
					var descrizionePresidio = data[count].presidioSource.descrizione;
					var codiceTipologiaStruttura = data[count].tipologiaStruttura.codice;
					var descrizioneTipologiaStruttura = data[count].tipologiaStruttura.descrizione;
					var dataAttuazione = data[count].dataAttuazione;
					var flagApprovazioneDataAttuazione = data[count].flagApprovazioneDataAttuazione;
											
					if ($.inArray(key, unitaOrganizzativeSelected) == -1) {
						$('#modal_unita_organizzative').find('tbody').append(
							'<tr>' +
								'<td class="w45p text-center"><input type="checkbox" name="unitaOrganizzativa.key" value="' + key + '" data-index="' + count + '" /></td>' + 
								'<td><span data-toggle="tooltip" title="' + descrizioneDipartimento + '">' + codiceDipartimento + '</span></td>' + 
								'<td>' + codice + '</td>' + 
								'<td><span data-toggle="tooltip" title="' + descrizione + '">' + (descrizione.length>35 ? descrizione.substring(0, 35) + "..." : descrizione) + '</span></td>' + 
								'<td><span data-toggle="tooltip" title="' + descrizionePresidio + '">' + codicePresidio + '</span></td>' + 
								'<td><span data-toggle="tooltip" title="' + descrizioneTipologiaStruttura + '">' + codiceTipologiaStruttura + '</span></td>' +
								'<td>' + (flagApprovazioneDataAttuazione == "Y" ? "DATA APPROVAZIONE" : dataAttuazione) + '</span></td>' + 
							'</tr>'
						);
					}
				}
				
				$("[data-toggle='tooltip']").tooltip({html: true, trigger: 'hover', container: 'body'});
			}, 
			complete: function(jqXHR, textStatus) {
				$('#modal_unita_organizzative table').bootstrapTable();
				$('#modal_unita_organizzative').modal({backdrop: 'static', keyboard: false}, 'show');
			}
		});
	});		

	$(document).on("click", "[data-target='#modal_unita_organizzative']", function(event) {
		event.preventDefault();

		$.get(contextPath + "/static/modals/unita_organizzative.html", function(data) {
			$("body").append(data);
		}).done(function() {
			$('#modal_unita_organizzative').trigger("load-unita-organizzative");
			$('#modal_unita_organizzative').find('tbody').append(
				'<tr><td class="text-center" colspan="7">Caricamento in corso...</td></tr>'
			);
			$('#modal_unita_organizzative').modal({backdrop: 'static', keyboard: false}, 'show');
		});
	});

	$(document).on("click", '#mostra_unita_organizzativa', function(event) {
		event.preventDefault();
		$(this).closest("tr").next().toggleClass("hidden");
	});
		
	$(document).on("click", '#aggiungi_unita_organizzativa', function(event) {
		$("#modal_unita_organizzative input[type='checkbox'][name='unitaOrganizzativa.key']:checked").each(function() {
			var key = $(this).val();
			var codiceDipartimentoGestionale = $(this).closest("tr").find("td:eq(1)").text();
			var descrizioneDipartimentoGestionale = $(this).closest("tr").find("td:eq(1) span").attr("data-original-title");
			var codice = $(this).closest("tr").find("td:eq(2)").text();
			var descrizioneAbbreviata = $(this).closest("tr").find("td:eq(3)").text();
			var descrizione = $(this).closest("tr").find("td:eq(3) span").attr("data-original-title");
			var codicePresidio = $(this).closest("tr").find("td:eq(4)").text();
			var descrizionePresidio = $(this).closest("tr").find("td:eq(4) span").attr("data-original-title");
			var codiceTipologiaStruttura = $(this).closest("tr").find("td:eq(5)").text();
			var descrizioneTipologiaStruttura = $(this).closest("tr").find("td:eq(5) span").attr("data-original-title");
			var dataAttivazione = $(this).closest("tr").find("td:eq(6)").text();
			var countUnitaOrganizzativeSelected = $("input[type='hidden'][name^='dipartimentoFunzionaleUnitaOrganizzative'][name$='.unitaOrganizzativa.key']").length;
			
			if (countUnitaOrganizzativeSelected == 0) $("form#attribute #table-unita-organizzative tbody").empty();
			
			$("form#attribute #table-unita-organizzative tbody").append(
				'<tr data-unita-organizzativa-row="' + (countUnitaOrganizzativeSelected == 0 ? 0 : countUnitaOrganizzativeSelected) + '">' +
					'<td>' + 
						'<span data-toggle="tooltip" title="' + descrizioneDipartimentoGestionale + '">' + codiceDipartimentoGestionale + '</span>' +
						'<input type="hidden" name="dipartimentoFunzionaleUnitaOrganizzative[' + countUnitaOrganizzativeSelected + '].unitaOrganizzativa.key" value="' + key + '" />' +
					'</td>' + 
					'<td>' + codice + '</td>' + 
					'<td><span data-toggle="tooltip" title="' + descrizione + '">' + descrizioneAbbreviata + '</span></td>' + 
					'<td><span data-toggle="tooltip" title="' + descrizionePresidio + '">' + codicePresidio + '</span></td>' + 
					'<td><span data-toggle="tooltip" title="' + descrizioneTipologiaStruttura + '">' + codiceTipologiaStruttura + '</span></td>' + 
					'<td>' + dataAttivazione + '</td>' + 
					'<td class="text-center w45p"><a href="javascript:void(0);" id="mostra_unita_organizzativa" data-toggle="tooltip" title="Mostra Contributo"><span class="fa-regular fa-message"></span></a></td>' + 
					'<td class="text-center w45p"><a href="javascript:void(0);" id="elimina_unita_organizzativa" data-toggle="tooltip" title="Elimina"><span class="fas fa-trash"></span></a></td>' +
				'</tr>' +
				'<tr class="hidden" data-unita-organizzativa-row="' + (countUnitaOrganizzativeSelected == 0 ? 0 : countUnitaOrganizzativeSelected) + '">' +
					'<td colspan="8"><textarea id="dipartimentoFunzionaleUnitaOrganizzative[' + countUnitaOrganizzativeSelected + '].competenza" name="dipartimentoFunzionaleUnitaOrganizzative[' + countUnitaOrganizzativeSelected + '].competenza" value="" cols="140" rows="5" class="form-control summernote" /></td>' +
				'</tr>'
			);
			
			$(".summernote").summernote({lang: 'it-IT'});
		});
		
		$("[data-toggle='tooltip']").tooltip({html: true, trigger: 'hover', container: 'body'});
		$('#modal_unita_organizzative').modal('hide');
	});

	$(document).on("click", '#elimina_unita_organizzativa', function(event) {
		var numRow = $(this).closest("tr").data("unita-organizzativa-row");
		$(this).closest("table").find("tr[data-unita-organizzativa-row=" + numRow + "] a").tooltip('destroy');
		$(this).closest("table").find("tr[data-unita-organizzativa-row=" + numRow + "]").remove();

		$("form#attribute #table-unita-organizzative tbody tr:not([class='hidden'])").each(function(indexRow) {
			$(this).find("input[type='hidden']").each(function(indexInput) {
				var $name = $(this).attr("name");
				$(this).attr("name", $name.replace(/\[.*?\]/, "[" + indexRow + "]"));
			});
			
			var $trNext = $(this).next().find("textarea");
			$trNext.find("textarea").attr("name", $trNext.attr("name").replace(/\[.*?\]/, "[" + indexRow + "]"));
			
			$(this).attr("data-unita-organizzativa-row", indexRow);
			$(this).next().attr("data-unita-organizzativa-row", indexRow);
		});
		
		if ($("form#attribute #table-unita-organizzative tbody tr").length == 0)
			$("form#attribute #table-unita-organizzative tbody").append('<tr><td class="text-center" colspan="8">Nessuna struttura presente.</td></tr>');
	});
	
	$(document).on("load-funzioni", '#modal_funzioni', function() {
		$.ajax({
			type: "GET",
			cache: false,
			url: contextPath + "/piano-organizzativo/proposta/dipartimenti-funzionali/funzioni/load",
			dataType: "json",
			error: function(jqXHR, textStatus, errorThrown) {
				var message = jqXHR.responseJSON;
				$('#modal_funzioni').find('tbody').append(
					'<tr><td class="text-center text-error" colspan="5">'+ message + '</td></tr>'
				);
			},
			success: function(data, textStatus, jqXHR) {
				var funzioniSelected = new Array;
				$("input[type='hidden'][name^='dipartimentoFunzionaleFunzioni'][name$='.funzione.key']").each(function() {
					funzioniSelected.push($(this).val());
				});

				$('#modal_funzioni').find('tbody').empty();
				if (data.length == 0 || data.length == funzioniSelected.length) {
					$('#modal_funzioni').find('tbody').append(
						'<tr><td class="text-center" colspan="5">Nessuna funzione presente.</td></tr>'
					);
				}
				
				for (var count=0; count<data.length; count++) {
					var key = data[count].key;
					var codiceDipartimento = data[count].staffSource.codice;
					var descrizioneDipartimento = data[count].staffSource.descrizione;
					var codice = data[count].codice;
					var descrizione = data[count].descrizione;
					var dataAttuazione = data[count].dataAttuazione;
					var flagApprovazioneDataAttuazione = data[count].flagApprovazioneDataAttuazione;
											
					if ($.inArray(key, funzioniSelected) == -1) {
						$('#modal_funzioni').find('tbody').append(
							'<tr>' +
								'<td class="w45p text-center"><input type="checkbox" name="funzione.key" value="' + key + '" /></td>' + 
								'<td><span data-toggle="tooltip" title="' + descrizioneDipartimento + '">' + codiceDipartimento + '</span></td>' + 
								'<td>' + codice + '</td>' + 
								'<td><span data-toggle="tooltip" title="' + descrizione + '">' + (descrizione.length>35 ? descrizione.substring(0, 35) + "..." : descrizione) + '</span></td>' + 
								'<td>' + (flagApprovazioneDataAttuazione == "Y" ? "DATA APPROVAZIONE" : dataAttuazione) + '</span></td>' + 
							'</tr>'
						);
					}
				}
				
				$("[data-toggle='tooltip']").tooltip({html: true, trigger: 'hover', container: 'body'});
			}, 
			complete: function(jqXHR, textStatus) {
				$('#modal_funzioni table').bootstrapTable();
				$('#modal_funzioni').modal({backdrop: 'static', keyboard: false}, 'show');
			}
		});
	});	

	$(document).on("click", "[data-target='#modal_funzioni']", function(event) {
		event.preventDefault();

		$.get(contextPath + "/static/modals/funzioni.html", function(data) {
			$("body").append(data);
		}).done(function() {
			$('#modal_funzioni').trigger("load-funzioni");
			$('#modal_funzioni').find('tbody').append(
				'<tr><td class="text-center" colspan="5">Caricamento in corso...</td></tr>'
			);
			$('#modal_funzioni').modal({backdrop: 'static', keyboard: false}, 'show');
		});
	});
	
	$(document).on("click", '#aggiungi_funzione', function(event) {
		$("#modal_funzioni input[type='checkbox'][name='funzione.key']:checked").each(function() {
			var key = $(this).val();
			var codiceDipartimento = $(this).closest("tr").find("td:eq(1)").text();
			var descrizioneDipartimento = $(this).closest("tr").find("td:eq(1) span").attr("data-original-title");
			var codice = $(this).closest("tr").find("td:eq(2)").text();
			var descrizioneAbbreviata = $(this).closest("tr").find("td:eq(3)").text();
			var descrizione = $(this).closest("tr").find("td:eq(3) span").attr("data-original-title");
			var dataAttivazione = $(this).closest("tr").find("td:eq(4)").text();
			var countFunzioniSelected = $("input[type='hidden'][name^='dipartimentoFunzionaleFunzioni'][name$='.funzione.key']").length;

			if (countFunzioniSelected == 0) $("form#attribute #table-funzioni tbody").empty();
			
			$("form#attribute #table-funzioni tbody").append(
				'<tr data-funzione-row="' + (countFunzioniSelected == 0 ? 0 : countFunzioniSelected) + '">' +
					'<td>' + 
						'<span data-toggle="tooltip" title="' + descrizioneDipartimento + '">' + codiceDipartimento + '</span>' +
						'<input type="hidden" name="dipartimentoFunzionaleFunzioni[' + countFunzioniSelected + '].funzione.key" value="' + key + '" />' +
					'</td>' + 
					'<td>' + codice + '</td>' + 
					'<td><span data-toggle="tooltip" title="' + descrizione + '">' + descrizioneAbbreviata + '</span></td>' + 
					'<td>' + dataAttivazione + '</td>' + 
					'<td class="text-center w45p"><a href="javascript:void(0);" id="elimina_funzione" data-toggle="tooltip" title="Elimina"><span class="fas fa-trash"></span></a></td>' +
				'</tr>'
			);
		});

		$("[data-toggle='tooltip']").tooltip({html: true, trigger: 'hover', container: 'body'});
		$('#modal_funzioni').modal('hide');
	});
	
	$(document).on("click", '#elimina_funzione', function(event) {
		var numRow = $(this).closest("tr").data("funzione-row");
		$(this).closest("table").find("tr[data-funzione-row=" + numRow + "] a").tooltip('destroy');
		$(this).closest("table").find("tr[data-funzione-row=" + numRow + "]").remove();

		$("form#attribute #table-funzioni tbody tr").each(function(indexRow) {
			$(this).find("input[type='hidden']").each(function(indexInput) {
				var $name = $(this).attr("name");
				$(this).attr("name", $name.replace(/\[.*?\]/, "[" + indexRow + "]"));
			});
			
			$(this).attr("data-funzione-row", indexRow);
		});

		if ($("form#attribute #table-funzioni tbody tr").length == 0)
			$("form#attribute #table-funzioni tbody").append('<tr><td class="text-center" colspan="5">Nessuna funzione presente.</td></tr>');
	});
});