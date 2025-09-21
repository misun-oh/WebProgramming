package com.example.sec.security;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.sec.dto.UserDto;
import com.example.sec.mapper.LoginMapper;


@Service
public class CustomUserDetailsService implements UserDetailsService {
	@Autowired
	LoginMapper lm;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		UserDto user = lm.findById(username);
		String[] authorities = lm.findAuthoritiesByUsername(username);
		System.out.println(username + "/" + Arrays.toString(authorities));
		// 로그인 사용자의 정보를 담고있는 객체를 생성하여 반환
		return User.builder()
				.username(username)
				.password(user.getPassword())
				.authorities(authorities)
				.build();
	}
}
