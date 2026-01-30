package com.example.accountserviceproject.controller;
import com.example.accountserviceproject.entity.Account;
import com.example.accountserviceproject.services.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
@CrossOrigin
public class AccountController {
    @Autowired
    private AccountService accountService;

    //get all accounts
    @GetMapping
    public ResponseEntity<List<Account>> getAllAccounts() {
        return ResponseEntity.ok(accountService.getAllAccounts());
    }

    //get account by id
    @GetMapping("/{id}")
    public ResponseEntity<Account> getAccountById(@PathVariable Long id) {
        return accountService.getAccountById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    //create account
    @PostMapping
    public ResponseEntity<Account> createAccount(@RequestBody Account account) {
        Account createdAccount = accountService.createAccount(account);
        return ResponseEntity.ok(createdAccount);
    }

    //update account
    @PutMapping("/{id}")
    public ResponseEntity<Account> updateAccount(@PathVariable Long id, @RequestBody Account account) {
        Account updatedAccount = accountService.updateAccount(id, account);
        return updatedAccount != null ? ResponseEntity.ok(updatedAccount) : ResponseEntity.notFound().build();
    }

    //delete account
    @DeleteMapping("/{id}")
    public ResponseEntity<Account> deleteAccount(@PathVariable Long id) {
        accountService.deleteAccount(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<Account> findByEmail(@PathVariable String email) {
        Account account = accountService.findByEmail(email);
        return ResponseEntity.ok(account);
    }

    @GetMapping("/accountName/{accountName}")
    public ResponseEntity<Account> findByAccountName(@PathVariable String accountName) {
        Account account = accountService.findByAccountName(accountName);
        return account != null ?
                ResponseEntity.ok(account) :
                ResponseEntity.noContent().build();
    }

    @GetMapping("/roleId/{roleId}")
    public ResponseEntity<List<Account>> findByRoleId(@PathVariable Long roleId) {
        List<Account> account = accountService.findByRoleRoleId(roleId);
        return ResponseEntity.ok(account);
    }

    @GetMapping("/role/name/{roleName}")
    public ResponseEntity<List<Account>> findByRoleName(@PathVariable String roleName) {
        List<Account> account = accountService.findByRoleName(roleName);
        return ResponseEntity.ok(account);
    }

    @GetMapping("/search")
    public ResponseEntity<List<Account>> findBySearch(@RequestParam String search) {
        List<Account> accounts = accountService.searchAccountByEmail(search);
        return ResponseEntity.ok(accounts);
    }

    @GetMapping("/exists/{email}")
    public ResponseEntity<Boolean> checkEmailExists(@PathVariable String email) {
        return ResponseEntity.ok(accountService.checkEmailExists(email));
    }
}
