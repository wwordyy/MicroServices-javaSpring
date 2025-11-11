const container = document.getElementById('reviews-container');
const btnCreateReview = document.getElementById('btn-create-review');
const formReview = document.getElementById('form-review');

btnCreateReview.addEventListener('click', listenerCreateReview);

function listenerCreateReview() {
    if (!localStorage.getItem("currentUsername")) {
        alert("Необходимо авторизоваться");
        window.location.href = "/HTML/auth.html";
        return;
    }

    const data = {
        'text': formReview.text.value.trim(),
        'rating': parseFloat(formReview.rating.value),
        'username': localStorage.getItem("currentUsername")
    };

    if (!data.text || data.text.length < 3) {
        alert('Текст отзыва должен быть минимум 3 символа');
        return;
    }
    if (isNaN(data.rating) || data.rating < 0 || data.rating > 5) {
        alert('Рейтинг должен быть числом от 0 до 5');
        return;
    }

    fetch('http://localhost:8080/api/users/review', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(data),
    })
    .then(response => {
        if (response.ok) {
            formReview.reset();
            loadReviews();
        } else {
            alert('Ошибка при отправке отзыва');
        }
    })
    .catch(() => alert('Ошибка сети при отправке отзыва'));
}

function renderStars(rating) {
    const maxStars = 5;
    let starsHtml = '';
    const fullStars = Math.floor(rating);
    for (let i = 1; i <= maxStars; i++) {
        if (i <= fullStars) {
            starsHtml += '★';
        } else {
            starsHtml += '☆';
        }
    }
    return starsHtml;
}

async function loadReviews() {
    try {
        const response = await fetch('http://localhost:8080/api/users/reviews', {
            method: "GET"
        });

        if (!response.ok) throw new Error('Ошибка при загрузке отзывов');

        const reviews = await response.json();

        container.innerHTML = '';

        reviews.forEach(review => {
            const card = document.createElement('div');
            card.classList.add('review-card');

            const userNick = document.createElement('div');
             userNick.textContent = review.users[0].username;   
            userNick.classList.add('review-username');

            const text = document.createElement('p');
            text.textContent = review.text;
            text.classList.add('review-text');

            const stars = document.createElement('div');
            stars.innerHTML = renderStars(review.rating);
            stars.classList.add('review-stars');

            card.appendChild(userNick);
            card.appendChild(text);
            card.appendChild(stars);

            container.appendChild(card);
        });
    } catch (error) {
        console.error('Ошибка:', error);
    }
}

document.addEventListener('DOMContentLoaded', loadReviews);
