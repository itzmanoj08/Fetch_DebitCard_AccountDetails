package com.dukhan.bank.FetchAccountDetails.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "deposit_account_detail")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DepositAccountDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "reference_num", nullable = false, length = 24)
    private String referenceNum;

    @Column(name = "acct_number", nullable = false, unique = true, length = 35)
    private String acctNumber;

    @Column(name = "available_balance")
    private BigDecimal availableBalance;

    @Column(name = "current_balance")
    private BigDecimal currentBalance;

    @Column(name = "currency_code", length = 3)
    private String currencyCode;

    @Column(name = "acct_status", length = 20)
    private String acctStatus;

    @Column(name = "tenor", length = 50)
    private String tenor;

    @Column(name = "avail_local_currency_balance")
    private BigDecimal availLocalCurrencyBalance;

    @Column(name = "current_balance_begin")
    private BigDecimal currentBalanceBegin;

    @Column(name = "last_deposit_amount")
    private BigDecimal lastDepositAmount;

    @Column(name = "last_deposit_date")
    private LocalDate lastDepositDate;

    @Column(name = "last_withdrawal_amount")
    private BigDecimal lastWithdrawalAmount;

    @Column(name = "last_withdrawal_date")
    private LocalDate lastWithdrawalDate;

    @Column(name = "customer_type", length = 1)
    private String customerType;

    @Column(name = "passbook_flag", length = 1)
    private String passBookFlag;

    @Column(name = "passbook_balance")
    private BigDecimal passBookBalance;

    @Column(name = "passbook_credits")
    private BigDecimal passBookCredits;

    @Column(name = "passbook_debits")
    private BigDecimal passBookDebits;

    @Column(name = "passbook_last_item_printed")
    private Integer passBookLastItemPrinted;

    @Column(name = "passbook_discrepancy_date")
    private LocalDate passBookDiscrepancyDate;

    @Column(name = "relationship_user_name", length = 50)
    private String relationshipUserName;

    @Column(name = "relationship_user_id")
    private Integer relationshipUserId;

    @Column(name = "memo_net")
    private BigDecimal memoNet;

    @Column(name = "ucf_amount")
    private BigDecimal ucfAmount;

    @Column(name = "interest_year_to_date")
    private BigDecimal interestYearToDate;

    @Column(name = "interest_paid_last_year")
    private BigDecimal interestPaidLastYear;

    @Column(name = "cust_perm_id")
    private Integer custPermId;

    @Column(name = "branch_id")
    private Integer branchId;

    @Column(name = "hold_bal")
    private BigDecimal holdBal;

    @Column(name = "no_signatures_flag")
    private Integer noSignaturesFlag;

    @Column(name = "memo_flat")
    private BigDecimal memoFlat;

    @Column(name = "class_code", length = 10)
    private String classCode;

    @Column(name = "class_desc", length = 100)
    private String classDesc;

    @Column(name = "request_time", nullable = false, length = 17)
    private String requestTime;
}