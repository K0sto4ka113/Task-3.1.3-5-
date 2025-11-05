package ru.kata.spring.boot_security.demo.service;

import org.springframework.transaction.annotation.Transactional;
import ru.kata.spring.boot_security.demo.entity.User;
import java.util.List;

public interface UserService {
        void updateUserWithRoles(User user, String password, List<String> roles);
        void updateUserWithRoles(Long id, String firstName, String lastName, int age,
                                 String email, String password, List<String> roles);

        List<User> findAllUsers();
        User findUserById(Long id);
        User findUserByEmail(String email);
        boolean existsUserByEmail(String email);
        User createUserWithRoles(User user, List<String> roles);

        void deleteUser(Long id);


}