package com.vaultsafe.model;
import jakarta.persistence.*;
@Entity
@Table(name="credentials")
public class Credential {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  @Column(nullable=false) private String website;
  @Column(nullable=false) private String username;
  @Column(nullable=false, length=2000) private String encryptedPassword;
  @ManyToOne(fetch=FetchType.LAZY, optional=false) private AppUser owner;
  public Credential(){}
  public Long getId(){return id;} public String getWebsite(){return website;} public String getUsername(){return username;}
  public String getEncryptedPassword(){return encryptedPassword;} public AppUser getOwner(){return owner;}
  public void setWebsite(String v){website=v;} public void setUsername(String v){username=v;}
  public void setEncryptedPassword(String v){encryptedPassword=v;} public void setOwner(AppUser v){owner=v;}
}
