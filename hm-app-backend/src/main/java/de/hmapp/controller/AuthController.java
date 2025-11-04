package de.hmapp.controller;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import de.hmapp.repo.AppUserRepo;
import de.hmapp.model.AppUser;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import java.util.Map;

@RestController @RequestMapping("/api/auth") @RequiredArgsConstructor
public class AuthController {
  private final AppUserRepo users;
  private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

  @PostMapping("/register")
  public Object register(@RequestBody Map<String,String> dto){
    String email=dto.get("email"), pwd=dto.get("password"), name=dto.get("name");
    if(users.findByEmail(email).isPresent()) return Map.of("ok",false,"msg","exists");
    AppUser u=new AppUser(); u.setEmail(email); u.setName(name); u.setPassword(encoder.encode(pwd)); u.setRole("hausverwaltung"); users.save(u);
    return u;
  }

  @PostMapping("/login")
  public Object login(@RequestBody Map<String,String> dto){
    var opt = users.findByEmail(dto.get("email")); if(opt.isEmpty()) return Map.of("ok",false);
    AppUser u = opt.get(); if(!encoder.matches(dto.get("password"), u.getPassword())) return Map.of("ok",false);
    return Map.of("ok",true,"user",u);
  }
}
