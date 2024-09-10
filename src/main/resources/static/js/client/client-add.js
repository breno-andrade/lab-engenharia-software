$(document).ready(function() {

    $('#inputCpf').mask('000.000.000-00', {
        placeholder: "000.000.000-00"
    });

    $('#inputPhoneNumber').mask('+00 (00) 00000-0000', {
        placeholder: "+00 (00) 0000-0000"
    });
});