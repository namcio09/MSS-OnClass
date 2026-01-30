package com.example.accountserviceproject.repositories;

import com.example.accountserviceproject.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AccountRepository extends JpaRepository<Account,Long> {
    //find by email
    Account findByEmail(String email);

    //find by account name
    Account findByAccountName(String accountName);

    List<Account> findByRoleRoleId(Long roleRoleId);

    //find by role name
    List<Account> findByRoleRoleName(String roleName);

    List<Account> findByEmailContaining(String emailPattern);

    //check email
    boolean existsByEmail(String email);

    //find by roleName and email containing
    List<Account> findByRoleRoleNameAndEmailContaining(String roleName, String email);

    //find by account name containing
    List<Account> findByAccountNameContaining(String accountName);

    //Search email
    default List<Account> search(String emailPattern){
        return findByEmailContaining(emailPattern);
    }
}
