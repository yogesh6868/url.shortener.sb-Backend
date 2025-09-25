package com.url.url.shortner.sb.service;

import com.url.url.shortner.sb.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.core.userdetails.User;
import com.url.url.shortner.sb.models.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserDetailServiceImpl implements UserDetailsService {

    @Autowired
    UserRepository userRepository;

    @Override
    @Transactional
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
      User user = userRepository.findByUsername(username)
        //gpt below
       // User user = userRepository.findFirstByUsername(username)
      //  List<User> users = userRepository.findAllByUsername(username);
                .orElseThrow(()->new UsernameNotFoundException("User not found with username:"+ username));
        return UserDetailsImpl.build(user);
    }
}
