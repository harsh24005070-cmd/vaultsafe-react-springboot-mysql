package com.vaultsafe.controller;
import com.vaultsafe.model.AppUser;
import com.vaultsafe.repo.UserRepository;
import com.vaultsafe.security.JwtService;
import jakarta.validation.constraints.*;
import org.springframework.http.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestController @RequestMapping("/api/auth")
public class AuthController {
  private final UserRepository users; private final PasswordEncoder encoder; private final JwtService jwt;
  public AuthController(UserRepository u,PasswordEncoder e,JwtService j){users=u;encoder=e;jwt=j;}
  record AuthRequest(@Email @NotBlank String email,@Size(min=8) String password){}
  @PostMapping("/register") public ResponseEntity<?> register(@RequestBody AuthRequest r){
    if(users.findByEmail(r.email()).isPresent()) return ResponseEntity.status(409).body(Map.of("message","Email already registered"));
    AppUser u=users.save(new AppUser(r.email().toLowerCase(),encoder.encode(r.password())));
    return ResponseEntity.ok(Map.of("token",jwt.create(u.getId(),u.getEmail()),"email",u.getEmail()));
  }
  @PostMapping("/login") public ResponseEntity<?> login(@RequestBody AuthRequest r){
    var u=users.findByEmail(r.email().toLowerCase()).orElse(null);
    if(u==null || !encoder.matches(r.password(),u.getPasswordHash())) return ResponseEntity.status(401).body(Map.of("message","Invalid credentials"));
    return ResponseEntity.ok(Map.of("token",jwt.create(u.getId(),u.getEmail()),"email",u.getEmail()));
  }
}
