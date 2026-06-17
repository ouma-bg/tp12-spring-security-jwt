package ma.ens.security;

import ma.ens.security.entities.Role;
import ma.ens.security.entities.User;
import ma.ens.security.repositories.RoleRepository;
import ma.ens.security.repositories.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

@SpringBootApplication
public class SpringJwtApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringJwtApiApplication.class, args);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    CommandLineRunner initData(UserRepository userRepo, RoleRepository roleRepo, PasswordEncoder encoder) {
        return args -> {
            if (roleRepo.count() == 0) {
                Role adminRole = roleRepo.save(new Role(null, "ROLE_ADMIN"));
                Role userRole  = roleRepo.save(new Role(null, "ROLE_USER"));

                userRepo.save(new User(null, "admin", encoder.encode("1234"), true, List.of(adminRole, userRole)));
                userRepo.save(new User(null, "user1", encoder.encode("1234"), true, List.of(userRole)));
                System.out.println(">>> Données initiales insérées !");
            }
        };
    }
}
