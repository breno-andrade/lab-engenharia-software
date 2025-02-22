$(document).ready(function() {
    function loadStates(countryId) {
        if (countryId) {
            fetch('/enderecos/estados/' + countryId)
                .then(response => response.json())
                .then(data => {
                    let stateSelect = document.getElementById('state');
                    stateSelect.innerHTML = '<option value="">Selecione o estado</option>'; // Limpa o dropdown antes de preenchê-lo

                    data.forEach(state => {
                        let option = document.createElement('option');
                        option.value = state.id;
                        option.text = state.name;
                        stateSelect.appendChild(option);
                    });

                    stateSelect.disabled = false; // Desbloqueia o dropdown de estados
                    document.getElementById('city').disabled = true; // Desativa o dropdown de cidades até que um estado seja selecionado
                })
                .catch(error => console.error('Erro ao carregar os estados:', error));
        } else {
            document.getElementById('state').disabled = true;
            document.getElementById('city').disabled = true;
        }
    }

    document.getElementById('state').addEventListener('change', function () {
        let stateId = this.value;
        if (stateId) {
            fetch('/enderecos/cidades/' + stateId)
                .then(response => response.json())
                .then(data => {
                    let citySelect = document.getElementById('city');
                    citySelect.innerHTML = '<option value="">Selecione a cidade</option>'; // Limpa o dropdown antes de preenchê-lo

                    data.forEach(city => {
                        let option = document.createElement('option');
                        option.value = city.id;
                        option.text = city.name;
                        citySelect.appendChild(option);
                    });

                    citySelect.disabled = false; // Desbloqueia o dropdown de cidades
                })
                .catch(error => console.error('Erro ao carregar as cidades:', error));
        } else {
            document.getElementById('city').disabled = true;
        }
    });

    document.getElementById('country').addEventListener('change', function () {
        const countryId = this.value;
        loadStates(countryId);
    });
});