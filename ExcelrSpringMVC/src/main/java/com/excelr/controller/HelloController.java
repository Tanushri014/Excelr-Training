package com.excelr.controller;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.RequestMapping;
@ControllerAdvice
public class HelloController {
	@RequestMapping("/test")
public String test() {
	return "apple";
}
}
