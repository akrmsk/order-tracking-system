package com.akram.ordertracking.user;
import com.akram.ordertracking.dtos.LoginResponseDto;
import com.akram.ordertracking.jwt.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


@Service
public class UserService {
    @Autowired
    private UserRepository repository;
    @Autowired
    private PasswordEncoder encoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtService jwtService;

    public Users register(Users user) {
        if(repository.findByEmail(user.getEmail()).isPresent()){
            throw new ResponseStatusException(HttpStatus.CONFLICT,"User already exists with email: "+user.getEmail());
        }
        user.setPassword(encoder.encode(user.getPassword()));
        return repository.save(user);
    }


    public LoginResponseDto login(String email, String password) {
        Authentication authentication=authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(email,password)
        );

        MyCustomUserDetails userDetails = (MyCustomUserDetails) authentication.getPrincipal();
        String token = jwtService.generateToken(email, userDetails.getUser().getRole().name());

        return new LoginResponseDto(token);
    }
}
