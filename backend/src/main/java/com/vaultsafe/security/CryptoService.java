package com.vaultsafe.security;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.Base64;
@Service
public class CryptoService {
  private final byte[] key;
  public CryptoService(@Value("${app.encryption.key}") String value){
    key=Base64.getDecoder().decode(value);
    if(key.length!=32) throw new IllegalArgumentException("app.encryption.key must decode to 32 bytes");
  }
  public String encrypt(String plain)throws Exception{
    byte[] iv=new byte[12]; new SecureRandom().nextBytes(iv);
    Cipher c=Cipher.getInstance("AES/GCM/NoPadding"); c.init(Cipher.ENCRYPT_MODE,new SecretKeySpec(key,"AES"),new GCMParameterSpec(128,iv));
    byte[] out=c.doFinal(plain.getBytes(StandardCharsets.UTF_8));
    byte[] all=new byte[iv.length+out.length]; System.arraycopy(iv,0,all,0,iv.length); System.arraycopy(out,0,all,iv.length,out.length);
    return Base64.getEncoder().encodeToString(all);
  }
  public String decrypt(String value)throws Exception{
    byte[] all=Base64.getDecoder().decode(value); byte[] iv=new byte[12]; byte[] ct=new byte[all.length-12];
    System.arraycopy(all,0,iv,0,12); System.arraycopy(all,12,ct,0,ct.length);
    Cipher c=Cipher.getInstance("AES/GCM/NoPadding"); c.init(Cipher.DECRYPT_MODE,new SecretKeySpec(key,"AES"),new GCMParameterSpec(128,iv));
    return new String(c.doFinal(ct),StandardCharsets.UTF_8);
  }
}
