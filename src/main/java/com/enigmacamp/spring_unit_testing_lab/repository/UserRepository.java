package com.enigmacamp.spring_unit_testing_lab.repository;

import com.enigmacamp.spring_unit_testing_lab.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsByEmail (String email);

}
