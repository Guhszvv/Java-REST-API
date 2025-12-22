package dev.guhs.challenge.service;

import dev.guhs.challenge.model.AuthToken;
import dev.guhs.challenge.model.User;
import dev.guhs.challenge.repository.TokenRepository;
import dev.guhs.challenge.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final TokenRepository tokenRepository;
    private final Map<String, Long> tokens = new HashMap<>();

    public UserService(UserRepository userRepository, TokenRepository tokenRepository) {
        this.userRepository = userRepository;
        this.tokenRepository = tokenRepository;
    }

    public String getUserByToken() {
        return "";
    }

    public String login(String email, String password) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Usuário não encontrado"
                ));

        BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED, "Senha inválida"
            );
        }

        tokenRepository.deleteByUser(user);
        AuthToken newToken = new AuthToken(user);
        tokenRepository.save(newToken);

        return newToken.getToken();
    }

    public ResponseEntity<Object> createUser(User user) {
        if(this.userRepository.findUserByEmail(user.getEmail()) != null) return ResponseEntity.badRequest().build();

        String encryptPassword = new BCryptPasswordEncoder().encode(user.getPassword());
        User newUser = new User(user.getEmail(), encryptPassword, user.getRole());
        this.userRepository.save(newUser);
        return ResponseEntity.ok(newUser);
    }
}
