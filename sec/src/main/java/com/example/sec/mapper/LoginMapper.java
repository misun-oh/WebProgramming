package com.example.sec.mapper;

import org.apache.ibatis.annotations.Select;

import com.example.sec.dto.UserDto;

public interface LoginMapper {
	@Select("select * from users where username = #{username}")
	UserDto findById(String username);

	@Select("select authority from authorities where username = #{username}")
	String[] findAuthoritiesByUsername(String username);
}
