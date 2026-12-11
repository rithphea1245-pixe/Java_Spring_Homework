package kh.edu.istad.restfulapi.repository;


import kh.edu.istad.restfulapi.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
    boolean existsAllByUsername (String username);
   Optional<User> findUserByUsername(String username);

   // Prefix
 List<User> findByFullNameStartingWithIgnoreCase(String fullName);
 // Infix
 List<User> findByFullNameContainingIgnoreCase(String fullName);




}
