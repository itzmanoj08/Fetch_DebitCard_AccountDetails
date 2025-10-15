package com.dukhan.bank.FetchAccountDetails.service;

import com.dukhan.bank.FetchAccountDetails.dto.AccountDetailResponse;
import com.dukhan.bank.FetchAccountDetails.entity.DepositAccountDetail;
import com.dukhan.bank.FetchAccountDetails.exceptionHandler.ResourceNotFoundException;
import com.dukhan.bank.FetchAccountDetails.repository.AccountRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DepositAccountDetailServiceTest {

    @Mock
    private AccountRepository repository;

    @InjectMocks
    private DepositAccountDetailService service;

    @Test
    void getAccountDetailByAcctNumber_found() {
        DepositAccountDetail entity = DepositAccountDetail.builder()
                .referenceNum("ref123")
                .acctNumber("acct123")
                .availableBalance(BigDecimal.valueOf(100))
                .currentBalance(BigDecimal.valueOf(200))
                .currencyCode("USD")
                .acctStatus("Active")
                .tenor("12M")
                .availLocalCurrencyBalance(BigDecimal.valueOf(50))
                .currentBalanceBegin(BigDecimal.valueOf(150))
                .lastDepositAmount(BigDecimal.valueOf(75))
                .lastDepositDate(LocalDate.now().minusDays(1))
                .lastWithdrawalAmount(BigDecimal.valueOf(25))
                .lastWithdrawalDate(LocalDate.now().minusDays(2))
                .customerType("C")
                .passBookFlag("Y")
                .passBookBalance(BigDecimal.valueOf(300))
                .passBookCredits(BigDecimal.valueOf(100))
                .passBookDebits(BigDecimal.valueOf(50))
                .passBookLastItemPrinted(5)
                .passBookDiscrepancyDate(LocalDate.now().minusDays(10))
                .relationshipUserName("John Doe")
                .relationshipUserId(10)
                .memoNet(BigDecimal.valueOf(20))
                .ucfAmount(BigDecimal.valueOf(10))
                .interestYearToDate(BigDecimal.valueOf(15))
                .interestPaidLastYear(BigDecimal.valueOf(30))
                .custPermId(100)
                .branchId(1)
                .holdBal(BigDecimal.valueOf(5))
                .noSignaturesFlag(0)
                .memoFlat(BigDecimal.valueOf(1))
                .classCode("A")
                .classDesc("Class A")
                .requestTime("20251011")
                .build();

        when(repository.findByAcctNumber("acct123")).thenReturn(Optional.of(entity));

        AccountDetailResponse response = service.getAccountDetailByAcctNumber("acct123");

        assertNotNull(response);
        assertEquals("ref123", response.getReferenceNum());
        assertEquals("acct123", response.getAcctNumber());
        assertEquals(BigDecimal.valueOf(100), response.getAvailableBalance());
        assertEquals("Active", response.getAcctStatus());
    }

    @Test
    void getAccountDetailByAcctNumber_notFound_throwsException() {
        when(repository.findByAcctNumber("nonexistent")).thenReturn(Optional.empty());

        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class, () ->
                service.getAccountDetailByAcctNumber("nonexistent"));

        assertEquals("No Data Found", exception.getMessage());
    }

    @Test
    void getAccountDetailByAcctNumber_acctStatusIsNull() {
        DepositAccountDetail entity = DepositAccountDetail.builder()
                .referenceNum("ref456")
                .acctNumber("acct456")
                .acctStatus(null)  // Important: null acctStatus to test branch
                .build();

        when(repository.findByAcctNumber("acct456")).thenReturn(Optional.of(entity));

        AccountDetailResponse response = service.getAccountDetailByAcctNumber("acct456");

        assertNotNull(response);
        assertNull(response.getAcctStatus());  // Should be null since input was null
    }

}