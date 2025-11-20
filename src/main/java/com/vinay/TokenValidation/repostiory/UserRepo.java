package com.vinay.TokenValidation.repostiory;

import com.vinay.TokenValidation.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<Users, Long> {
    Users findByToken(String tokenId);
    Users findByEmailId(String emailId);
}
