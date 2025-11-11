const btnAuth = document.getElementById("auth");

let basketId = localStorage.getItem("basketId");



document.addEventListener('DOMContentLoaded', () => {
    
    console.log("Basket id: ",basketId);
})


document.querySelectorAll('.btn-add-basket').forEach(btn => {
    btn.addEventListener('click', (event) => {
         console.log('Нажата кнопка:', event.target.id);

         requestAddBasket(event.target.id)
    })
}
)

btnAuth.addEventListener("click", () => {

    window.location.href = "/HTML/auth.html";
})



function requestAddBasket(idProduct)
{   

    let data = {
    "basketId": basketId,
    "productId":  idProduct,
    }  



    console.log(data);

    if (basketId == null || basketId == undefined)
    {
        alert("Необходимо авторизоваться!")
        window.location.href = "/HTML/auth.html"
        return
    }


    fetch('http://localhost:8080/api/orders/basket/item', {
        method: 'POST',
        headers: {
             'Content-Type': 'application/json'
        },
        body: JSON.stringify(data),
        credentials: 'include',
    })
    .then(response => {
        if (response.ok)
        {
            alert("Товар добавлен в корзину!")
        }

    })



}