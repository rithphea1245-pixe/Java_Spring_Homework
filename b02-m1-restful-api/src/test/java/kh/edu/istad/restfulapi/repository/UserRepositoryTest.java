package kh.edu.istad.restfulapi.repository;

import kh.edu.istad.restfulapi.model.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    // Prefix Search
    @Test
    void testFindByFullNameStartsWith() {

        String search = "c";

        List<User> users = userRepository
                .findByFullNameStartingWithIgnoreCase(search);

        users.forEach(user -> {
            System.out.println("Found user: " + user.getFullName());
            System.out.println("--------------------------------");
        });
    }

    // Infix Search
    @Test
    void testFindByFullNameContains() {

        String search = "r";

        List<User> users = userRepository
                .findByFullNameContainingIgnoreCase(search);

        users.forEach(user -> {
            System.out.println("Found user: " + user.getFullName());
            System.out.println("--------------------------------");
        });
    }
}