package ru.kata.spring.boot_security.demo.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import ru.kata.spring.boot_security.demo.repository.UserRepository;
import ru.kata.spring.boot_security.demo.entity.User;

import java.util.Optional;
import java.util.logging.Logger;

@Service
public class UserDetailService implements UserDetailsService {
    private static final Logger LOGGER = Logger.getLogger(UserDetailService.class.getName());
    private final UserRepository userRepository;

    public UserDetailService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Optional<User> userOptional = userRepository.findByEmail(email);

        if (userOptional.isPresent()) {
            User user = userOptional.get();
            LOGGER.info(String.format("User '%s' (email: %s) loaded successfully",
                    user.getFullName(), email));
            return user;
        } else {
            LOGGER.warning(String.format("User with email '%s' not found", email));
            throw new UsernameNotFoundException("User not found with email: " + email);
        }
    }
}