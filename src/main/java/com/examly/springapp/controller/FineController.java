package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/fine")
public class FineController {

    @RequestMapping("/calculate")
    public String calculateFine() {
        return "Fine calculated";
    }
}
