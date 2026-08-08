package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@RestController
public class HiController {
	
	HiService hiService;
	
	@GetMapping(value="/hi")
	public Hi makeHi() {
		return hiService.makeHi();
	}
}
