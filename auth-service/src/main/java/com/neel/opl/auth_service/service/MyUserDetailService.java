package com.neel.opl.auth_service.service;


import com.neel.opl.auth_service.entity.Users;
import com.neel.opl.auth_service.repository.UsersRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
public class MyUserDetailService implements UserDetailsService {

    @Autowired
    private UsersRepo userRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<Users>byUsername = userRepo.findByEmail(username);
        if(byUsername.isPresent())
        {
            Users user = byUsername.get();

            Set<GrantedAuthority> authorities = Arrays.stream(user.getRoles().split(","))
                    .map(String::trim) // optional: remove whitespace
                    .map(SimpleGrantedAuthority::new)
                    .collect(Collectors.toSet());

            return User.builder()
                    .username(user.getEmail())
                    .password(user.getPassword())
                    .authorities(authorities)
                    .build();
        }
        throw  new UsernameNotFoundException("User not found for given username");
    }
}
