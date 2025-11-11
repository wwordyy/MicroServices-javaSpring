const contentContainer = document.getElementById('content-container');
const btnCreateOrder = document.getElementById('create-order');



let basketId = localStorage.getItem('basketId');
let products = ''


document.addEventListener('DOMContentLoaded', () =>  getProductsFromServer())


function getProductsFromServer() {
    if (!basketId) {
        alert("Необходимо авторизоваться!");
        window.location.href = "/HTML/auth.html";
        return;
    }

    fetch(`http://localhost:8080/api/orders/basket/products/${basketId}`, {
        method: 'GET',
        credentials: 'include',
    })
    .then(response => {
        if (response.ok) {
            return response.json();
        } else if (response.status === 500) {
            products = [];
            createHtml();
            throw new Error('Server error, empty basket assumed');
        } else {
            throw new Error('Unexpected error: ' + response.status);
        }
    })
    .then(data => {
        products = data;
        createHtml();
        listenerBtnDelete();
        listenerBtnOrder();
    })
    .catch(error => {
        console.log(error);
        if (products.length === 0) {
            products = [];
            createHtml();
        }
    });
}



function listenerBtnOrder()
{
    btnCreateOrder.addEventListener('click', () => {
        requestCreateOrder();
    })

}


function requestCreateOrder()
{
    
    fetch(`http://localhost:8080/api/orders/basket/${basketId}`, {
        method: 'POST',
        credentials: 'include',
    })
    .then(response => response.json())
    .then(data => {

        localStorage.setItem('sum', data.sum);
        localStorage.setItem('status', data.status);
        localStorage.setItem('idOrder', data.idOrder);

        window.location.href = '/HTML/order.html';

    })
      

    

}


function listenerBtnDelete(){

    contentContainer.addEventListener('click', (event) => {
        if(event.target.classList.contains('delete-btn')){
            const btnDell = event.target;

            requestDelete(btnDell)
        }
    })

}


function requestDelete(btnDell){

    const productId = btnDell.getAttribute('data-id');


    fetch(`http://localhost:8080/api/orders/basket/${basketId}/products/${productId}/delete`, {

        method: 'DELETE',
        credentials: 'include'
        }   
    )
    .then(response => console.log(response.text()))
    .then(text => {
        window.location.reload();
    })
    

}

function createHtml()
{
    if (products.length == 0)
    {
        document.body.innerHTML = '<h1 id="basketEmpty">КОРЗИНА ПУСТА</h1>';
        return;
    }

    products.forEach(product => {
        const productDiv = document.createElement('div');
        productDiv.className = 'product';
        productDiv.innerHTML = completionHTML(product);  
        contentContainer.appendChild(productDiv);   
    });
}

function completionHTML(product) {
    return `
        <h3>${product.modelProduct.title}</h3> <!-- fixed field name -->
        <div class="content-product">
            <p><strong>Тип:</strong> ${product.typeOfProduct.title}</p>
            <p><strong>Производитель:</strong> ${product.manufacturer.name}</p>
            <p><strong>Страна:</strong> ${product.country.title}</p>
            <p><strong>Цена:</strong> <span class="price">${product.price} руб.</span></p>
            <p><strong>Описание:</strong> ${product.productDescription}</p>
        </div>
        <button class="delete-btn" data-id="${product.id}">Удалить</button> <!-- also add data-id to button to work with delete -->
    `;
}
