package com.example.accountserviceproject.services;

import com.example.accountserviceproject.entity.Account;
import com.example.accountserviceproject.repositories.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AccountServiceImpl implements AccountService {

    @Autowired
    private AccountRepository accountRepository;

    @Override
    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }
    @Override
    public Optional<Account> getAccountById(Long id) {
        return accountRepository.findById(id);
    }
    @Override
    public Account createAccount(Account account) {
        return accountRepository.save(account);
    }
    @Override
    public Account updateAccount(Long id, Account account) {
        if(accountRepository.existsById(id)) {
            account.setAccountId(id);
            return accountRepository.save(account);
        }
        return null;
    }

    @Override
    public void deleteAccount(Long id) {
        accountRepository.deleteById(id);
    }

    @Override
    public Account findByEmail(String email) {
        return accountRepository.findByEmail(email);
    }

    @Override
    public Account findByAccountName(String accountName) {
        return accountRepository.findByAccountName(accountName);
    }

    @Override
    public List<Account> findByRoleRoleId(Long roleId) {
        return accountRepository.findByRoleRoleId(roleId);
    }

    @Override
    public List<Account> findByRoleName(String roleName) {
        return accountRepository.findByRoleRoleName(roleName);
    }

    @Override
    public boolean checkEmailExists(String email) {
        return  accountRepository.existsByEmail(email);
    }

    @Override
    public List<Account> searchAccountByEmail(String emailPattern) {
        return accountRepository.search(emailPattern);
    }

}
