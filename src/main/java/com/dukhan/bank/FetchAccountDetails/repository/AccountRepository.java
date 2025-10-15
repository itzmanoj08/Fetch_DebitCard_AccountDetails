package com.dukhan.bank.FetchAccountDetails.repository;

import com.dukhan.bank.FetchAccountDetails.entity.DepositAccountDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AccountRepository extends JpaRepository<DepositAccountDetail, String> {
    Optional<DepositAccountDetail> findByAcctNumber(String acctNumber);
}
