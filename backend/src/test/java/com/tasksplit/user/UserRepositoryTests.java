package com.tasksplit.user;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.dao.DataIntegrityViolationException;

@DataJpaTest
class UserRepositoryTests {

    @Autowired
    private UserRepository users;

    @Test
    void savesUserWithGeneratedIdAndCreatedAt() {
        User saved = users.saveAndFlush(newUser("sam", "sam@example.com"));

        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getCreatedAt()).isNotNull();
    }

    @Test
    void rejectsDuplicateUsername() {
        users.saveAndFlush(newUser("sam", "sam@example.com"));

        assertThatThrownBy(() -> users.saveAndFlush(newUser("sam", "other@example.com")))
                .isInstanceOf(DataIntegrityViolationException.class);
    }

    @Test
    void rejectsDuplicateEmail() {
        users.saveAndFlush(newUser("sam", "sam@example.com"));

        assertThatThrownBy(() -> users.saveAndFlush(newUser("alex", "sam@example.com")))
                .isInstanceOf(DataIntegrityViolationException.class);
    }

    private User newUser(String username, String email) {
        User user = new User();
        user.setUsername(username);
        user.setEmail(email);
        user.setPasswordHash("not-a-real-hash");
        return user;
    }
}
