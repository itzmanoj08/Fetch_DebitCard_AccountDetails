package com.dukhan.bank.FetchAccountDetails.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class ApiResponse<T> {
    private Status status;
    private T data;
}