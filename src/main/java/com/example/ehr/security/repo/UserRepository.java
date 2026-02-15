package com.example.ehr.security.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.example.ehr.security.model.User;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
    User findByUsername(String username);

    @Query(value = "SELECT role_name from roles where id in (select role_id from user_in_role where user_id=:id)",nativeQuery = true)
    List<String> getRole(int id);
}
