package com.dev.springBoot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.dev.springBoot.service.HelloService;

// 스프링 빈으로 등록
@Controller
public class HelloController {
	
	// 타입 변수명
	@Autowired
	HelloService service;
	
	// 요청을 받으면 hello.jsp를 반환
	// properties  파일에 jsp의 경로가 등록
	// WEB-INF/views/hello.jsp
	@GetMapping("/")
	private String hello(String user_id, Model model) {
		// 파라메터 수집
		System.out.println("user_id : " + user_id);
		String username = service.getMember(user_id);
		
		System.out.println("화면에서 사용할 이름 : " + username);
		model.addAttribute("username", username);
		return "hello";
	}
}
