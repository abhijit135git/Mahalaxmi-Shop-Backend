package com.enterprises.shop.repository;

import com.enterprises.shop.model.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<AppUser,String> {
}
