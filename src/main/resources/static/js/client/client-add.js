$(document).ready(function() {
    // Máscara para CPF e telefone
    $('#inputCpf').mask('000.000.000-00', {
        placeholder: "000.000.000-00"
    });

    $('#inputPhoneNumber').mask('+00 (00) 00000-0000', {
        placeholder: "+00 (00) 0000-0000"
    });

    // Recupera os valores dos campos hidden
    var hiddenPassword = document.getElementById('hiddenPassword').value;
    var hiddenConfirmPassword = document.getElementById('hiddenConfirmPassword').value;

    // Se os valores não forem vazios, preenche os campos de password novamente
    if (hiddenPassword) {
        document.getElementById('inputPassword').value = hiddenPassword;
    }

    if (hiddenConfirmPassword) {
        document.getElementById('inputConfirmPassword').value = hiddenConfirmPassword;
    }

    // Função para alternar a visibilidade das senhas
    const togglePassword = document.querySelector('#togglePassword');
    const passwordInput = document.querySelector('#inputPassword');

    togglePassword.addEventListener('click', function() {
        const type = passwordInput.getAttribute('type') === 'password' ? 'text' : 'password';
        passwordInput.setAttribute('type', type);
        this.classList.toggle('bi-eye');
        this.classList.toggle('bi-eye-slash');
    });

    const toggleConfirmPassword = document.querySelector('#toggleConfirmPassword');
    const confirmPasswordInput = document.querySelector('#inputConfirmPassword');

    toggleConfirmPassword.addEventListener('click', function() {
        const type = confirmPasswordInput.getAttribute('type') === 'password' ? 'text' : 'password';
        confirmPasswordInput.setAttribute('type', type);
        this.classList.toggle('bi-eye');
        this.classList.toggle('bi-eye-slash');
    });
});