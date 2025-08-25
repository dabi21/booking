package com.dev.springBoot.mapper;

import org.apache.ibatis.annotations.Select;

public interface HelloMapper {
	@Select("select username from member where user_id=#{user_id}")
	String getMember(String user_id);
}
