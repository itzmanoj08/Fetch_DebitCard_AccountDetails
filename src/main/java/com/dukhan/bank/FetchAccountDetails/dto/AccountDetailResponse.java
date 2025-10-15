package com.dukhan.bank.FetchAccountDetails.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;

@Data
@Builder
public class AccountDetailResponse {
    private String referenceNum;
    private String acctNumber;
    private BigDecimal availableBalance;
    private BigDecimal currentBalance;
    private String currencyCode;
    private String acctStatus;
    private String tenor;
    private BigDecimal availLocalCurrencyBalance;
    private BigDecimal currentBalanceBegin;
    private BigDecimal lastDepositAmount;
    private LocalDate lastDepositDate;
    private BigDecimal lastWithdrawalAmount;
    private LocalDate lastWithdrawalDate;
    private String customerType;
    private String passBookFlag;
    private BigDecimal passBookBalance;
    private BigDecimal passBookCredits;
    private BigDecimal passBookDebits;
    private Integer passBookLastItemPrinted;
    private LocalDate passBookDiscrepancyDate;
    private String relationshipUserName;
    private Integer relationshipUserId;
    private BigDecimal memoNet;
    private BigDecimal ucfAmount;
    private BigDecimal interestYearToDate;
    private BigDecimal interestPaidLastYear;
    private Integer custPermId;
    private Integer branchId;
    private BigDecimal holdBal;
    private Integer noSignaturesFlag;
    private BigDecimal memoFlat;
    private String classCode;
    private String classDesc;
    private String requestTime;
}

