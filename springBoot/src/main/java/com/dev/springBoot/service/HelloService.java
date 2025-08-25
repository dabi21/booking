package com.dev.springBoot.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dev.springBoot.mapper.HelloMapper;

@Service
public class HelloService {
	
	@Autowired
	HelloMapper mapper;
	
	/*
	 * 사용자의 아이디를 바ㅑㄷ아서 사용자의 이름을 반환하는 메서드
	 * @param user_id, @return
	 * */
	public String getMember(String user_id) {
		return mapper.getMember(user_id);
		
	}
}
