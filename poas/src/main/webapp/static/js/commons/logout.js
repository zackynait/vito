$(function() {
	window.setTimeout(function() {
		window.location.href = $("a#returnUrl").attr("href");
	}, 3000);
});