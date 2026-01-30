package com.example.accountserviceproject.config;

import com.example.accountserviceproject.entity.Account;
import com.example.accountserviceproject.entity.Role;
import com.example.accountserviceproject.repositories.AccountRepository;
import com.example.accountserviceproject.repositories.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
    @Autowired
    private AccountRepository accountRepository;

   @Autowired
    private RoleRepository roleRepository;

    @Override
    public void run(String... args) throws Exception {
        // This method can be used to initialize data at application startup
        // For example, you can create default roles and accounts here
        if(roleRepository.count() > 0 || accountRepository.count() > 0) {
            System.out.println("Data already exists, skipping initialization.");
            return;
        }
        System.out.println("Initializing default roles and accounts...");

        Role adminRole = new Role();
        adminRole.setRoleName("ADMIN");
        roleRepository.save(adminRole);

        //Create role
        Role userRole = new Role();
        userRole.setRoleName("USER");
        roleRepository.save(userRole);

        Account admin = new Account();
        admin.setAccountName("admin");
        admin.setEmail("admin@gmai.com");
        admin.setPassword("admin123");
        admin.setRole(adminRole);
        accountRepository.save(admin);

        Account user = new Account();
        user.setAccountName("user");
        user.setEmail("user@gmail.com");
        user.setPassword("user123");
        user.setRole(userRole);
        accountRepository.save(user);

        System.out.printf("Data initialization complete.");
    }

}
