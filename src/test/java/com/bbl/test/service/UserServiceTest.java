package com.bbl.test.service;

import com.bbl.test.exception.UserNotFoundException;
import com.bbl.test.model.UserModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@MockitoSettings(strictness = Strictness.LENIENT)
@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @BeforeEach
    void setUp() {
        userService.init();
    }

    @InjectMocks
    private UserService userService;

    @Test
    void testGetAllUsers_success() {
        List<UserModel> users = userService.getAllUsers();
        assertNotNull(users);
        assertEquals(5, users.size());
    }

    @Test
    void testGetUsersById_success() {
        UserModel users = userService.getUserById(1L);
        assertNotNull(users);
        assertEquals(1L, users.getId());
    }

    @Test
    void testGetUsersById_notFound() {
        assertThrows(UserNotFoundException.class, ()
                -> userService.getUserById(10L)
        );
    }
}
