package com.dukhan.bank.FetchAccountDetails.service;


import com.dukhan.bank.FetchAccountDetails.dto.AccountDetailResponse;

public interface AccountService {
    AccountDetailResponse getAccountDetailByAcctNumber(String acctNumber);
}
