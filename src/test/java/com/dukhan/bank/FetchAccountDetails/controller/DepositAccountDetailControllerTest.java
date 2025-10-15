package com.dukhan.bank.FetchAccountDetails.controller;

import com.dukhan.bank.FetchAccountDetails.dto.*;
import com.dukhan.bank.FetchAccountDetails.service.DepositAccountDetailService;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.http.ResponseEntity;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DepositAccountDetailControllerTest {

    @Mock
    private DepositAccountDetailService service;

    @InjectMocks
    private DepositAccountDetailController controller;

    @Test
    void getAccountDetail_success() {
        AccountDetailRequest request = new AccountDetailRequest();
        request.setAcctNumber("acct123");

        AccountDetailResponse response = AccountDetailResponse.builder()
                .acctNumber("acct123")
                .availableBalance(BigDecimal.valueOf(100))
                .referenceNum("ref123")
                .acctStatus("Active")
                .build();

        when(service.getAccountDetailByAcctNumber("acct123")).thenReturn(response);

        ResponseEntity<ApiResponse<AccountDetailResponse>> entity = controller.getAccountDetail(request);

        assertEquals(200, entity.getStatusCodeValue());
        assertNotNull(entity.getBody());
        assertEquals("000000", entity.getBody().getStatus().getCode());
        assertEquals("Success", entity.getBody().getStatus().getDescription());
        assertEquals("acct123", entity.getBody().getData().getAcctNumber());
    }
}