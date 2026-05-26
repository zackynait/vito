$(function() {
	$.fn.selectpicker.Constructor.BootstrapVersion = '3';
	$.fn.datepicker.defaults.language = 'it';
	$.fn.datepicker.defaults.format = "dd/mm/yyyy";
	
	$("[data-toggle='tooltip']").tooltip({html: true, trigger: 'hover'});
	$("select").selectpicker({liveSearch: true, styleBase: 'form-control', container: 'body'});
	$('div.date input[type="text"]').datepicker();
	
	$(document).on("click", 'a[disabled]', function(event) {
		event.preventDefault();
	});
	
	$.fn.showResponse = function(event, data, target) {
		if ($("body").find("#alert-message").length > 0) $("#alert-message").remove();
		if ($("body").find("#alert-warning").length > 0) $("#alert-warning").remove();
		if ($("body").find("#alert-error").length > 0) $("#alert-error").remove();
		
		if (data.codice == "INFO") {
			$('<div id="alert-message" class="alert alert-info alert-dismissible"><a href="#" class="close" data-dismiss="alert">&times;</a><strong>' + data.descrizione + '</strong></div>').insertBefore(target);
		} else if (data.codice == "ERROR") {
			$('<div id="alert-error" class="alert alert-danger alert-dismissible"><a href="#" class="close" data-dismiss="alert">&times;</a><strong>' + data.descrizione + '</strong></div>').insertBefore(target);
		}
	};

	$(document).on("click", "#modal_upload button[name='carica']", function(event) {
		event.preventDefault();

		var $button = $(this);
		var callback = function() {
			$("form[name='" + $button.data("form") + "']").submit();
			$("#" + $button.closest(".modal").attr("id")).remove();
		};
		
		$(this).showModalProgress(event, callback);
	});
	
	$.fn.showModalUpload = function(event, callbackNo, callbackYes) {
		event.preventDefault();
		
		$.get(contextPath + "/static/modals/upload.html", function(data) {
			$("body").append(data);
		}).done(function() {
			$("#modal_upload input[type='file']").filestyle({input: true, placeholder: "Nessun documento selezionato.", buttonText: "Scegli..."});
			if (callbackNo != undefined) $('#modal_upload button[name="chiudi"]').on("click", callbackNo);
			if (callbackYes != undefined) $('#modal_upload button[name="carica"]').on("click", callbackYes);
			
			$('#modal_upload').modal({backdrop: 'static', keyboard: false}, 'show');
		});
	};
	
	$.fn.showModalAlert = function(event, message) {
		event.preventDefault();

		$.get(contextPath + "/static/modals/alert.html", function(data) {
			$("body").append(data);
		}).done(function() {
			if (message != undefined) $('#modal_alert .modal-body').html(message);
			$('#modal_alert').modal({backdrop: 'static', keyboard: false}, 'show');
		});
	};
	
	$.fn.showModalConfirm = function(event, message, callbackNo, callbackYes) {
		event.preventDefault();
		
		$.get(contextPath + "/static/modals/confirm.html", function(data) {
			$("body").append(data);
		}).done(function() {
			if (message != undefined) $('#modal_confirm .modal-body').html(message);
			if (callbackNo != undefined) $('#modal_confirm button[name="no"]').on("click", callbackNo);
			if (callbackYes != undefined) $('#modal_confirm button[name="si"]').on("click", callbackYes);
			
			$('#modal_confirm').modal({backdrop: 'static', keyboard: false}, 'show');
		});
	};
	
	$.fn.showModalProgress = function(event, callback) {
		$.get(contextPath + "/static/modals/progress.html", function(data) {
			$("#alert-error, #alert-warning, #alert-message").fadeTo(3000, 0).slideUp(1000, function() {
				$(this).remove();
			});
			
			$("body").append(data);
		}).done(function() {
			if (callback != undefined) callback();
			$('#modal_progress').modal({backdrop: 'static', keyboard: false}, 'show');
		});
	};
	
	$(document).ajaxSend(function(event, jqxhr, settings) {
		jqxhr.setRequestHeader($("meta[name='_csrf_header']").attr("content"), $("meta[name='_csrf']").attr("content"));
	});
	
	$(".input-group-addon").click(function(event) {
	    event.preventDefault();
	    $(this).closest(".date").find("input[type='text']").focus();
	});
	
	$(document).on("hidden.bs.modal", ".modal", function(event) {
		$(this).remove();
	});
	
	$(document).on("click", "#linkPage", function(event) {
		event.preventDefault();

		var $form = $(this).closest("form");
		if ($(this).is("[data-flag-alert]") && $(this).data("flag-alert") == "Y") {
			var message = "&Egrave; necessario salvare tutti i dati prima di procedere.";			
			$(this).showModalAlert(event, message);
		} else {
			$form.attr("action", event.currentTarget.href);
			$form.submit();
		}
	});
	
	$(document).on("click", ".menu_verticale li.list-group-item", function(event) {
		$(this).find("a span").toggleClass("fa-chevron-up fa-chevron-down");
	});
	
	$(document).on("click", "a#logout", function(event) {
		event.preventDefault();
		$("form#logout").submit();
	});
});