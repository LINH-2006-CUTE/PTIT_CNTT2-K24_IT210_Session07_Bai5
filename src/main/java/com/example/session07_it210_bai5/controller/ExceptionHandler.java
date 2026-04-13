package com.example.session07_it210_bai5.controller;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@ControllerAdvice
public class ExceptionHandler {
    @ExceptionHandler(Exception.class)
    public String handleException(Exception ex, RedirectAttributes rd) {
        if (ex.getMessage().contains("exceeds maximum size")) {
            rd.addFlashAttribute("error", "Lỗi: File quá nặng Vượt quá 10MB");
        }
        return "redirect:/food/add-combo";
    }
}