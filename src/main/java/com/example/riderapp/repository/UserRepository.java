package com.example.riderapp.repository;


import com.example.riderapp.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    Optional<User> findByPhone(String phone);
    List<User> findByUserType(User.UserType userType);
    boolean existsByEmail(String email);
    boolean existsByPhone(String phone);
}

