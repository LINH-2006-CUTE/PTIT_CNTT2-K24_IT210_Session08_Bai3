package com.example.session08_it210_bai3.controller;


import com.example.session08_it210_bai3.model.dto.ValidatorWithdrawDTO;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/bank")
public class WithdrawController {
    @GetMapping("/withdraw")
    public String showForm(Model model) {
        model.addAttribute("withdrawDto", new ValidatorWithdrawDTO());
        return "withdraw";
    }
    @PostMapping("/withdraw")
    public String processWithdraw(@Valid @ModelAttribute("withdrawDto") ValidatorWithdrawDTO withdrawDto,
                                  BindingResult result, Model model) {

        if (result.hasErrors()) {
            return "withdraw";
        }

        return "withdraw-success";
    }
}