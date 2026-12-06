package com.note.taking.services;

import com.note.taking.InvalidUsername;
import com.note.taking.dao.AuthDTO;
import com.note.taking.dao.SessionDTO;
import com.note.taking.models.Session;
import com.note.taking.models.Users;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.Duration;
import java.time.Instant;
import java.util.Base64;
import java.util.Optional;

@Service
public class AuthService {
    private final AuthDTO dto;
    private final SessionDTO sessionDTO;
    private final PasswordEncoder passwordEncoder;

    public AuthService(AuthDTO dto, SessionDTO sessionDTO, PasswordEncoder passwordEncoder) {
        this.dto = dto;
        this.sessionDTO = sessionDTO;
        this.passwordEncoder = passwordEncoder;
    }

    public String authenticate(String username, String password) {
        Optional<Users> u = dto.findByUsername(username);
        if (u.isPresent() && passwordEncoder.matches(password, u.get().password)) {
            String token = createToken();
            sessionDTO.saveAndFlush(new Session(u.get(), token, Instant.now().plus((Duration.ofHours(24)))));
            return token;

        } else {
            //TODO: return 404? Not auth
            return "FAILURE";
        }
    }

    public Users register(String username, String password) throws InvalidUsername {
        if (dto.existsByUsername(username)) {
            throw new InvalidUsername();
        }

        Users u = new Users(username, passwordEncoder.encode(password));
        return dto.saveAndFlush(u);
    }

    public String createToken() {
        byte[] rawToken = new byte[32];
        new SecureRandom().nextBytes(rawToken);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(rawToken);
    }
}
