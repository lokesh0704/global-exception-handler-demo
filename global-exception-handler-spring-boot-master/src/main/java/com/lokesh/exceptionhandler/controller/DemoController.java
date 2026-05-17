package com.lokesh.exceptionhandler.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lokesh.exceptionhandler.exception.CustomException;

@RestController
public class DemoController {

    @GetMapping("/throw-exception")
    public ResponseEntity throwException(){
        throw new CustomException("My Exception");
    }
}
