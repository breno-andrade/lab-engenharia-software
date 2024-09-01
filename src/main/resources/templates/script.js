$(document).ready(function() {
    $('#clientesTable').DataTable({
        language: {
            search: "Pesquisar:",
            lengthMenu: "_MENU_ Registros por página",
            zeroRecords: "Nenhum cliente encontrado",
            info: "_END_ de _TOTAL_ Registros",
            infoEmpty: "Nenhum registro disponível",
            infoFiltered: "(filtrado de _MAX_ registros no total)",
        },
        columnDefs: [
            { orderable: false, targets: -1 }
        ]
    });

    $('#inputBirthday').mask('00/00/0000', {
        placeholder: "dd/mm/yyyy"
    });

    $('#inputCPF').mask('000.000.000-00', {
        placeholder: "000.000.000-00"
    });


    $('.inputPhoneType').on('change', function() {
        var selectedType = $(this).val();
        var $inputTelephone = $('#inputTelephone');

        // Exibe o input e define a máscara correta com base no tipo selecionado
        if (selectedType == "1") { // Fixo
            $inputTelephone.removeClass('d-none').mask('(00) 0000-0000', {
                placeholder: "(00) 0000-0000"
            });
            $inputTelephone.attr('placeholder', "(00) 0000-0000");
        } else if (selectedType == "2") { // Celular
            $inputTelephone.removeClass('d-none').mask('(00) 00000-0000', {
                placeholder: "(00) 00000-0000"
            });
            $inputTelephone.attr('placeholder', "(00) 00000-0000");
        } else {
            // Oculta o input se o tipo não for selecionado
            $inputTelephone.addClass('d-none');
        }
    });

    $('#inputCellphoneNumber').mask('(00) 00000-0000', {
        placeholder: "(00) 00000-0000"
    });

    $('#inputTelephoneNumber').mask('(00) 0000-0000', {
        placeholder: "(00) 0000-0000"
    });
});

document.addEventListener("DOMContentLoaded", function() {
    flatpickr("#inputBirthday", {
        dateFormat: "d/m/Y",
        maxDate: "today",
        allowInput: true
    });
});
