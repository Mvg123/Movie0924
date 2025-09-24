package com.du.movie0924.controller;

import com.du.movie0924.domain.Review;
import com.du.movie0924.service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class ReviewController {
    private final ReviewService reviewService;

    @GetMapping("/")
    public String main(Model model) {
        return "main";
    }

    @GetMapping("/reviews")
    public String reviews(Model model) {
        List<Review> reviews = reviewService.findAll();
        model.addAttribute("reviews", reviews);
        return "list";
    }

    // 글 작성 폼
    @GetMapping("/reviews/new")
    public String createForm() {
        return "form";
    }

    // 글 작성 처리
    @PostMapping("/reviews")
    public String create(@RequestParam String title,
                         @RequestParam String watchedDate,
                         @RequestParam int rating,
                         @RequestParam String reviewText) {
        Review reviews = new Review();
        reviews.setTitle(title);

        // 날짜 문자열 -> LocalDateTime 변환 예시 (필요에 따라 수정하세요)
        LocalDateTime watchedDateTime = LocalDateTime.parse(watchedDate);
        reviews.setWatchedDate(watchedDateTime);
        reviews.setRating(rating);
        reviews.setReview(reviewText);
        reviewService.create(reviews);
        return "redirect:/reviews";
    }

    @GetMapping("/reviews/{id}")
    public String detail(@PathVariable Long id, Model model) {
        Review review = reviewService.findById(id);
        model.addAttribute("review", review);
        return "detail";
    }

    // 글 삭제 처리
    @PostMapping("/reviews/{id}/delete")
    public String delete(@PathVariable Long id) {
        reviewService.delete(id);
        return "redirect:/reviews";
    }

    // 리뷰 수정 폼
    @GetMapping("/reviews/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        Review review = reviewService.findById(id);
        model.addAttribute("review", review);  // 수정할 리뷰 정보를 폼에 전달
        return "form";  // 수정 폼을 다시 리턴
    }

    // 글 수정 처리
    @PostMapping("/reviews/{id}/edit")
    public String update(@PathVariable Long id, @ModelAttribute Review review) {
        Review existing = reviewService.findById(id);
        if (existing == null) {
            return "redirect:/reviews";
        }

        // 날짜 변환 처리
        if (review.getWatchedDate() == null) {
            review.setWatchedDate(existing.getWatchedDate());
        }

        // 수정된 값으로 리뷰 업데이트
        existing.setTitle(review.getTitle());
        existing.setWatchedDate(review.getWatchedDate());
        existing.setRating(review.getRating());
        existing.setReview(review.getReview());

        reviewService.update(existing);
        return "redirect:/reviews/" + id;
    }



}
