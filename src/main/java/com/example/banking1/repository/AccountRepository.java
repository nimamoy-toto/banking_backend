
package com.example.banking1.repository;

import com.example.banking1.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account, Integer> {


    Optional<Account> findById(Integer id);


}
