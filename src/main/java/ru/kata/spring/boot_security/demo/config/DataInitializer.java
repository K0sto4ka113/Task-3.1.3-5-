package ru.kata.spring.boot_security.demo.config;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import ru.kata.spring.boot_security.demo.entity.Role;
import ru.kata.spring.boot_security.demo.entity.User;
import ru.kata.spring.boot_security.demo.service.RoleService;
import ru.kata.spring.boot_security.demo.service.UserService;

import java.util.List;

@Component
public class DataInitializer implements ApplicationRunner {

    private final UserService userService;
    private final RoleService roleService;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserService userService, RoleService roleService, PasswordEncoder passwordEncoder) {
        this.userService = userService;
        this.roleService = roleService;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        Role adminRole = createRoleIfNotExists("ROLE_ADMIN");
        Role userRole = createRoleIfNotExists("ROLE_USER");

        createUserIfNotExists("admin@mail.ru", "Admin", "Admin", 35, "admin", List.of("ADMIN", "USER"));
        createUserIfNotExists("user@mail.ru", "User", "User", 30, "user", List.of("USER"));
    }

    private Role createRoleIfNotExists(String roleName) {
        return roleService.getRoleByName(roleName)
                .orElseGet(() -> {
                    Role role = new Role(roleName);
                    roleService.save(role);
                    return role;
                });
    }

    private void createUserIfNotExists(String email, String firstName, String lastName,
                                       Integer age, String password, List<String> roles) {
        if (!userService.existsUserByEmail(email)) {
            User user = new User();
            user.setFirstName(firstName);
            user.setLastName(lastName);
            user.setAge(age);
            user.setEmail(email);
            user.setPassword(password); // Пароль закодируется в createUserWithRoles

            userService.createUserWithRoles(user, roles);
        }
    }
}