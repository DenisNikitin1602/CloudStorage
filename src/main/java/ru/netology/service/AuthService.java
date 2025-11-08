package ru.netology.service;

import lombok.AllArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import ru.netology.dto.AuthRequest;
import ru.netology.dto.AuthResponseToken;
import ru.netology.jwt.JwtTokenProvider;
import ru.netology.entity.TokenEntity;
import ru.netology.repository.PersonRepository;
import ru.netology.repository.TokenRepository;

@Service
@AllArgsConstructor
public class AuthService {

    private PersonRepository registerRepository;
    private PasswordEncoder passwordEncoder;
    private JwtTokenProvider jwtTokenProvider;
    private AuthenticationManager authenticationManager;
    private TokenRepository tokenRepository;

    public AuthResponseToken authLogin(AuthRequest authRequest) {
        var authPerson = registerRepository.findByEmail(authRequest.getEmail()).orElseThrow();
        if (passwordEncoder.matches(authRequest.getPassword(), authPerson.getPassword())) {
            Authentication authentication = authenticationManager
                    .authenticate(new UsernamePasswordAuthenticationToken(authRequest.getEmail(), authRequest.getPassword()));
            SecurityContextHolder.getContext().setAuthentication(authentication);
            String token = jwtTokenProvider.generateToken(authentication);
            tokenRepository.save(new TokenEntity(authPerson.getEmail(), token));
            return new AuthResponseToken(token);
        } else {
            throw new RuntimeException("Неправильный пароль");
        }
    }

}
