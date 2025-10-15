package com.dukhan.bank.FetchAccountDetails.controller;


import com.dukhan.bank.FetchAccountDetails.dto.AccountDetailRequest;
import com.dukhan.bank.FetchAccountDetails.dto.AccountDetailResponse;
import com.dukhan.bank.FetchAccountDetails.dto.ApiResponse;
import com.dukhan.bank.FetchAccountDetails.dto.Status;
import com.dukhan.bank.FetchAccountDetails.service.DepositAccountDetailService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/account")
@RequiredArgsConstructor
public class DepositAccountDetailController {

    private final DepositAccountDetailService service;

    @PostMapping("/userDetails")
    public ResponseEntity<ApiResponse<AccountDetailResponse>> getAccountDetail(@RequestBody AccountDetailRequest request) {
        AccountDetailResponse data = service.getAccountDetailByAcctNumber(request.getAcctNumber());
        Status status = new Status("000000", "Success");
        return ResponseEntity.ok(new ApiResponse<>(status, data));
    }
}