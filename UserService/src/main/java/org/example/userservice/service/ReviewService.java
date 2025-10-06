package org.example.userservice.service;

import jakarta.persistence.Entity;
import org.example.userservice.model.Review;
import org.example.userservice.model.User;
import org.example.userservice.repository.ReviewRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly = true)
public class ReviewService {

    private final ReviewRepo reviewRepo;
    private final UserService userService;

    @Autowired
    public ReviewService(ReviewRepo reviewRepo, UserService userService) {
        this.reviewRepo = reviewRepo;
        this.userService = userService;
    }

    public List<Review> findAll()
    {
        return reviewRepo.findAll();
    }

    public Optional<Review> findById(int id)
    {
        return reviewRepo.findById(id);
    }

    @Transactional
    public void save(Review review, String username) // после того как сделаю авторизацию доставать пользователя через токен и тд todo
    {

        reviewRepo.save(review);

        addInTableUserReview(review, username);

    }

    @Transactional
    public void addInTableUserReview(Review review, String username)
    {
        Optional<User> user = userService.findByUsername(username);
        if (user.isPresent()) {

            user.get().getReviews().add(review);
            review.getUsers().add(user.get());

            userService.save(user.get());
        }


    }


}
