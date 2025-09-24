package com.du.movie0924.mapper;

import com.du.movie0924.domain.Review;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ReviewMapper {
    List<Review> findAll();
    Review findById(Long id);
    void insert(Review review);
    void update(Review review);
    void delete(Long id);
    List<Review> searchByKeyword(@Param("keyword") String keyword);
}
