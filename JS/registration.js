const contentContainer = document.getElementById('content-container');
const logo = document.getElementById('logo');


const elemAuth = document.getElementById("a-auth");
const btnRegistration = document.getElementById("btn-registration");
const form = document.getElementById("form")


document.addEventListener("DOMContentLoaded", () => {

    listenerLogo();
    listenerAuth();
    listenerBtnRegisration();

})





function listenerLogo(){

    logo.addEventListener('click', () => {
        window.location.href = '/HTML/main.html'
    })
}


function listenerAuth()
{
    elemAuth.addEventListener('click', (event) => {
        event.preventDefault();
        window.location.href = "/HTML/auth.html";

    })

}

function listenerBtnRegisration()
{
    btnRegistration.addEventListener('click', (event) => {

        event.preventDefault();

        requestRegistration();

    })

}

function requestRegistration() {
    const data = {
        username: form.login.value,
        password: form.password.value,
    };

    fetch('http://localhost:8080/api/users/register', {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json'
        },
        body: JSON.stringify(data),
    })
    .then(response => {
        if (response.status === 201 || response.status === 200) {
            return response.json();
        } else {
            alert('Ошибка при регистрации');
            throw new Error('Registration failed'); 
        }
    })
    .then(data => {
        if (data.basketId) {
            localStorage.setItem('basketId', data.basketId);
            window.location.href = '/HTML/auth.html';
        }
    })
    .catch(error => {
        console.error('Ошибка сети или запроса:', error);
    });
}
