package com.capstone.banking_system.repository;

import com.capstone.banking_system.entity.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    void testFindByEmail() {
        User user = new User();
        user.setName("Tharun");
        user.setEmail("tharun@gmail.com");
        user.setPhoneNumber("9999999999");

        userRepository.save(user);

        Optional<User> result = userRepository.findByEmail("tharun@gmail.com");

        assertTrue(result.isPresent());
        assertEquals("tharun@gmail.com", result.get().getEmail());
    }

    @Test
    void testFindByEmail_NotFound() {
        Optional<User> result = userRepository.findByEmail("notfound@gmail.com");

        assertFalse(result.isPresent());
    }
}