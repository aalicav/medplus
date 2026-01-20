package com.medplus.medplus.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PatientController {
  @GetMapping("/hello")
  public String sayHello() {
    return "Hello";
  }
}
