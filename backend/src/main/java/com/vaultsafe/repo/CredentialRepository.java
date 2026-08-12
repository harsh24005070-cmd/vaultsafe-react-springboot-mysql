package com.vaultsafe.repo;
import com.vaultsafe.model.Credential;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
public interface CredentialRepository extends JpaRepository<Credential,Long>{
  List<Credential> findByOwnerIdOrderByIdDesc(Long ownerId);
  Optional<Credential> findByIdAndOwnerId(Long id,Long ownerId);
}
