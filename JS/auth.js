
const contentContainer = document.getElementById('content-container');
const logo = document.getElementById('logo');

const btnLogin = document.getElementById("login-btn")
const elemRegistration = document.getElementById("a-registration")
const form = document.getElementById("form-login")



document.addEventListener("DOMContentLoaded", () => {
            
        listenerBtnLogin();
        listenerRegistation();
        listenerLogo();

    
})


function listenerLogo(){

    logo.addEventListener('click', () => {
        window.location.href = '/HTML/main.html'
    })
}


function requestAuthorization() {
    const data = {
        username: form.username.value,
        password: form.password.value
    };

    fetch('http://localhost:8080/api/users/login', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify(data),
        credentials: 'include',
    })
    .then(response => response.json())
    .then(data => {
        if (data.basketId) {

            localStorage.setItem('currentUsername', data.username);
            

            localStorage.setItem('basketId', data.basketId);
            window.location.href = "/HTML/main.html";
        } else {
            alert('Ошибка при авторизации!');
        }
    })
    .catch(error => {
        console.error(`Ошибка сети, ${error}`);
    });
}


function listenerRegistation()
{   
    elemRegistration.addEventListener('click', (event) => {

        event.preventDefault();

        window.location.href = "/HTML/registration.html"

    })
}


function listenerBtnLogin()
{

    btnLogin.addEventListener('click', (event) => {
        
        event.preventDefault();
        console.log("Login")

        requestAuthorization();
    })
}


