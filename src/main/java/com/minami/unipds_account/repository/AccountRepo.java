package com.minami.unipds_account.repository;

import com.minami.unipds_account.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepo extends JpaRepository<Account, Integer> {
}
