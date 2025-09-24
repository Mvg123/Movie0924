package com.du.movie0924.service;

import com.du.movie0924.domain.Review;
import com.du.movie0924.mapper.ReviewMapper;
import lombok.RequiredArgsConstructor;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewService {
    private final ReviewMapper reviewMapper;
    public List<Review> searchByKeyword(String keyword){
        return reviewMapper.searchByKeyword(keyword);
    }
    public List<Review> findAll(){
        return reviewMapper.findAll();
    }
    public Review findById(Long id){ return reviewMapper.findById(id);}
    public void create(Review review){ reviewMapper.insert(review);}
    public void update(Review review){ reviewMapper.update(review);}
    public void delete(Long id){ reviewMapper.delete(id);}
}
