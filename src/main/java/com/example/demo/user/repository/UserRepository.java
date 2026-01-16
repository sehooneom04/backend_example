package com.example.demo.user.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.user.entity.UserEntity;

// 쿼리를 대신 짜주는 
public interface UserRepository extends JpaRepository<UserEntity, Long> {
    UserEntity findByName(String name); //겹치는지 확인하기 위해서 
}
