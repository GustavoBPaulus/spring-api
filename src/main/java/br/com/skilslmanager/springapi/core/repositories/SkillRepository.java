package br.com.skilslmanager.springapi.core.repositories;

import br.com.skilslmanager.springapi.core.models.Skill;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SkillRepository extends JpaRepository<Skill, Long> {
    boolean existsByName(String value);

    boolean existsByNameAndIdNot(String name, Long aLong);
}
