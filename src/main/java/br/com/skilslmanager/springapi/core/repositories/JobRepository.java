package br.com.skilslmanager.springapi.core.repositories;

import br.com.skilslmanager.springapi.core.models.Job;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobRepository extends JpaRepository<Job, Long> {

    boolean existsByCompanyEmailAndId(String companyEmail, Long id);

}
