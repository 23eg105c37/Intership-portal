package com.portal.internshipportal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.portal.internshipportal.model.User;
public interface UserRepository extends JpaRepository<User, Long> {

    User findByUsername(String username);  // ✅ REQUIRED
}
