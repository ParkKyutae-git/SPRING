package com.example.demo;

import org.springframework.stereotype.Service;

@Service
public class HiService {
	public Hi makeHi() {
		return new Hi("root", 20);
	}
}
