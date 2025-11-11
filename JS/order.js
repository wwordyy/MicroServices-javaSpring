const contentContainer = document.getElementById('content-container');
const spanSumOrder = document.getElementById('sum-order');
const spanStatusOrder = document.getElementById('status-order')
const userEmail = document.getElementById('user-email');

const btnCheck = document.getElementById('btn-create-check');

let statusOrder = localStorage.getItem('status');
let sumOrder = localStorage.getItem('sum');
let idOrder = localStorage.getItem('idOrder');

document.addEventListener('DOMContentLoaded', () => {




    spanStatusOrder.innerHTML = statusOrder;
    spanSumOrder.innerHTML = sumOrder;

    listenerBtnCheck();
})




function listenerBtnCheck() 
{
    btnCheck.addEventListener('click', () => {

        if (userEmail.value.trim() === '')
        {
            console.log("Заполните поле!"); //todo
            return;
        }

        requestCheck();

    })

}

function requestCheck() {

    let  data = {
        'emailAddress': userEmail.value,
    }
        

    fetch(`http://localhost:8080/api/orders/${idOrder}/cheque`, {
        method: 'POST',
        credentials: 'include',
        headers: {
            'Content-Type': 'application/json'  
        },
        body: JSON.stringify(data)
    })
    .then(response => {
        if (response.ok)
            window.location.href = '/HTML/main.html';
            alert(`Покупка совершена, на почту отправлено уведомление!`);
            window.location.href = '/HTML/main.html';
        
    })

    .catch(error => {
        console.error(error);
        alert("Произошла ошибка!")
    })
}
