$(document).ready(function() {
    $('#example').DataTable({
        "columnDefs": [
            { "orderable": false, "targets": -1 }  // Desativa a ordenação na última coluna
        ]
    });
});