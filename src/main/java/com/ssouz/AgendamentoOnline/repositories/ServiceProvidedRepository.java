package com.ssouz.AgendamentoOnline.repositories;

import com.ssouz.AgendamentoOnline.models.ServiceProvided;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface ServiceProvidedRepository extends JpaRepository<ServiceProvided, UUID> {
}
