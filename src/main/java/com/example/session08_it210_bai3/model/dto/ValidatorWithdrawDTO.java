package com.example.session08_it210_bai3.model.dto;

import com.example.session08_it210_bai3.custom_validate.Annotation;
import jakarta.validation.constraints.NotNull;

public class ValidatorWithdrawDTO {
    @NotNull(message = "Số tiền không được để trống")
    @Annotation
    private Long withdrawAmount;
    public ValidatorWithdrawDTO() {
    }

    public Long getWithdrawAmount() {
        return withdrawAmount;
    }

    public void setWithdrawAmount(Long withdrawAmount) {
        this.withdrawAmount = withdrawAmount;
    }
}