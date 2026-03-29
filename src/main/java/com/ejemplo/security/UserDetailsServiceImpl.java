package com.ejemplo.security;

import com.ejemplo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/**
 * Implementación de UserDetailsService extraída de SecurityConfig para romper
 * la dependencia circular:
 *   SecurityConfig -> JwtAuthFilter -> UserDetailsService (definido en SecurityConfig) -> CIRCULAR
 *
 * Con esta clase separada:
 *   UserDetailsServiceImpl (solo depende de UserRepository)
 *   JwtAuthFilter -> UserDetailsServiceImpl  ✅
 *   SecurityConfig -> JwtAuthFilter + UserDetailsServiceImpl  ✅
 */
@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + username));
    }
}
