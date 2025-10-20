package com.enigmacamp.spring_unit_testing_lab.repository;

import com.enigmacamp.spring_unit_testing_lab.entity.User;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@ActiveProfiles("test")
public class UserRepositoryTest {
    @Autowired
    private UserRepository userRepository;

    User user = new User();
    User u = new User();

    @BeforeEach
    void setup() {
        userRepository.deleteAll();
        // set data user
        user = User.builder()
                        .username("Mega")
                        .email("wati@mail.com")
                        .build();

        u.setUsername("Gibran");
        u.setEmail("pangarep@mail.com");
    }

    @Nested
    @DisplayName("UserRepository - Positive Case")
    class PositiveCaseTests {

        @Test
        @DisplayName("Should save user to database")
        void shouldSaveUserToDatabase() {
            User actual = userRepository.save(user);

            assertNotNull(actual.getId());
            assertEquals(user.getUsername(), actual.getUsername());
            assertEquals(user.getEmail(), actual.getEmail());


        }
    }

    @Nested
    @DisplayName("UserRepository - Negative Case")
    class NegativeCaseTests {
        @Test
        @DisplayName( "Should Throw Exception for Duplicate Email" )
        void shouldThrowExceptionForDuplicateEmail () {
            User dupEmail = User.builder().email("wati@mail.com").build();
            userRepository.save(user);
            assertThrows(
                    DataIntegrityViolationException.class, () -> {
                        userRepository.save(dupEmail);
                        userRepository.flush();

                    });
        }

    }
}
