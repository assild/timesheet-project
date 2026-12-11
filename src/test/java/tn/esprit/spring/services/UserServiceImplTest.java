package tn.esprit.spring.services;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import tn.esprit.spring.entities.User;
import tn.esprit.spring.repository.UserRepository;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserServiceImpl userService;

    @Test
    void testAddUser() {
        User user = new User("Assil", "Daassi", null, null);
        when(userRepository.save(user)).thenReturn(user);

        User result = userService.addUser(user);

        assertSame(user, result);
        verify(userRepository).save(user);
    }

    @Test
    void testUpdateUser() {
        User user = new User(1L, "Assil", "Daassi", null, null);
        when(userRepository.save(user)).thenReturn(user);

        User result = userService.updateUser(user);

        assertSame(user, result);
        verify(userRepository).save(user);
    }

    @Test
    void testDeleteUser() {
        userService.deleteUser("1");

        verify(userRepository).deleteById(1L);
    }

    @Test
    void testRetrieveUser() {
        User user = new User(1L, "Assil", "Daassi", null, null);
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));

        User result = userService.retrieveUser("1");

        assertSame(user, result);
        verify(userRepository).findById(1L);
    }

    @Test
    void testRetrieveUserNotFound() {
        when(userRepository.findById(99L)).thenReturn(Optional.empty());

        User result = userService.retrieveUser("99");

        assertNull(result);
    }
}
