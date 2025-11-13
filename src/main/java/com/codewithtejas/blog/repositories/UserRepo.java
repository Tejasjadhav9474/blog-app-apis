package com.codewithtejas.blog.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.codewithtejas.blog.entities.User;

public interface UserRepo extends JpaRepository <User, Integer>{

}
