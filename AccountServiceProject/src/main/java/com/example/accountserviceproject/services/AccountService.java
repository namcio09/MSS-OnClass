package com.example.accountserviceproject.services;

import com.example.accountserviceproject.entity.Account;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public interface AccountService {
    List<Account> getAllAccounts();

    Optional<Account> getAccountById(Long id);

    Account createAccount(Account account);

    Account updateAccount(Long id, Account account);

    void deleteAccount(Long id);

    Account findByEmail(String email);

    Account findByAccountName(String accountName);

    List<Account> findByRoleRoleId(Long roleId);

    List<Account> findByRoleName(String roleName);

    boolean checkEmailExists(String email);

    List<Account> searchAccountByEmail(String emailPattern);
}
