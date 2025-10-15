package com.dukhan.bank.FetchAccountDetails.service;

import com.dukhan.bank.FetchAccountDetails.dto.AccountDetailResponse;
import com.dukhan.bank.FetchAccountDetails.entity.DepositAccountDetail;
import com.dukhan.bank.FetchAccountDetails.exceptionHandler.ResourceNotFoundException;
import com.dukhan.bank.FetchAccountDetails.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DepositAccountDetailService implements AccountService{

    private final AccountRepository repository;

    public AccountDetailResponse getAccountDetailByAcctNumber(String acctNumber) {
        DepositAccountDetail entity = repository.findByAcctNumber(acctNumber)
                .orElseThrow(() -> new ResourceNotFoundException("No Data Found"));

        return AccountDetailResponse.builder()
                .referenceNum(entity.getReferenceNum())
                .acctNumber(entity.getAcctNumber())
                .availableBalance(entity.getAvailableBalance())
                .currentBalance(entity.getCurrentBalance())
                .currencyCode(entity.getCurrencyCode())
                .acctStatus(entity.getAcctStatus() != null ? entity.getAcctStatus().trim() : null)
                .tenor(entity.getTenor())
                .availLocalCurrencyBalance(entity.getAvailLocalCurrencyBalance())
                .currentBalanceBegin(entity.getCurrentBalanceBegin())
                .lastDepositAmount(entity.getLastDepositAmount())
                .lastDepositDate(entity.getLastDepositDate())
                .lastWithdrawalAmount(entity.getLastWithdrawalAmount())
                .lastWithdrawalDate(entity.getLastWithdrawalDate())
                .customerType(entity.getCustomerType())
                .passBookFlag(entity.getPassBookFlag())
                .passBookBalance(entity.getPassBookBalance())
                .passBookCredits(entity.getPassBookCredits())
                .passBookDebits(entity.getPassBookDebits())
                .passBookLastItemPrinted(entity.getPassBookLastItemPrinted())
                .passBookDiscrepancyDate(entity.getPassBookDiscrepancyDate())
                .relationshipUserName(entity.getRelationshipUserName())
                .relationshipUserId(entity.getRelationshipUserId())
                .memoNet(entity.getMemoNet())
                .ucfAmount(entity.getUcfAmount())
                .interestYearToDate(entity.getInterestYearToDate())
                .interestPaidLastYear(entity.getInterestPaidLastYear())
                .custPermId(entity.getCustPermId())
                .branchId(entity.getBranchId())
                .holdBal(entity.getHoldBal())
                .noSignaturesFlag(entity.getNoSignaturesFlag())
                .memoFlat(entity.getMemoFlat())
                .classCode(entity.getClassCode())
                .classDesc(entity.getClassDesc())
                .requestTime(entity.getRequestTime())
                .build();
    }
}