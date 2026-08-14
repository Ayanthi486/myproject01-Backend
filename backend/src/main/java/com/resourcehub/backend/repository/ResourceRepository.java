package com.resourcehub.backend.repository;

import com.resourcehub.backend.entity.Resource;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ResourceRepository extends JpaRepository<Resource, Long> {

    // 'uploaderId' වෙනුවට 'userId' ලෙස වෙනස් කරන්න:
    List<Resource> findByUserId(Long userId);

}