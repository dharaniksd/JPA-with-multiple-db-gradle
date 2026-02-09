package com.ksd.JPA_with_multiple_db_gradle.mysql.repo;

import com.ksd.JPA_with_multiple_db_gradle.mysql.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<User, Long> {
}
