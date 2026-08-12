package com.vaultsafe.controller;
import com.vaultsafe.model.Credential;
import com.vaultsafe.repo.*;
import com.vaultsafe.security.CryptoService;
import org.springframework.http.*;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController @RequestMapping("/api/credentials")
public class CredentialController {
  private final CredentialRepository creds; private final UserRepository users; private final CryptoService crypto;
  public CredentialController(CredentialRepository c,UserRepository u,CryptoService x){creds=c;users=u;crypto=x;}
  private Long uid(Authentication a){return (Long)((org.springframework.security.authentication.UsernamePasswordAuthenticationToken)a).getDetails();}
  record Req(String website,String username,String password){}
  record Res(Long id,String website,String username,String password){}
  private Res out(Credential c)throws Exception{return new Res(c.getId(),c.getWebsite(),c.getUsername(),crypto.decrypt(c.getEncryptedPassword()));}
  @GetMapping public List<Res> all(Authentication a)throws Exception{
    return creds.findByOwnerIdOrderByIdDesc(uid(a)).stream().map(c->{try{return out(c);}catch(Exception e){throw new RuntimeException(e);}}).toList();
  }
  @PostMapping public Res add(Authentication a,@RequestBody Req r)throws Exception{
    Credential c=new Credential(); c.setWebsite(r.website());c.setUsername(r.username());c.setEncryptedPassword(crypto.encrypt(r.password()));c.setOwner(users.findById(uid(a)).orElseThrow());return out(creds.save(c));
  }
  @PutMapping("/{id}") public ResponseEntity<?> edit(Authentication a,@PathVariable Long id,@RequestBody Req r)throws Exception{
    var c=creds.findByIdAndOwnerId(id,uid(a)).orElse(null); if(c==null)return ResponseEntity.notFound().build();
    c.setWebsite(r.website());c.setUsername(r.username());c.setEncryptedPassword(crypto.encrypt(r.password()));return ResponseEntity.ok(out(creds.save(c)));
  }
  @DeleteMapping("/{id}") public ResponseEntity<?> delete(Authentication a,@PathVariable Long id){
    var c=creds.findByIdAndOwnerId(id,uid(a)).orElse(null); if(c==null)return ResponseEntity.notFound().build(); creds.delete(c); return ResponseEntity.noContent().build();
  }
}
