package edu.icet.spring_auth.service;

import edu.icet.spring_auth.model.User;
import edu.icet.spring_auth.model.UserPriciple;
import edu.icet.spring_auth.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailService implements UserDetailsService {

    @Autowired
    private UserRepository repository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        User byUsername = repository.findByUsername(username);

        if (byUsername == null) {
            throw new UsernameNotFoundException("User Not Found: "+byUsername.getUsername());
        }

        return new UserPriciple(byUsername);
    }
}
