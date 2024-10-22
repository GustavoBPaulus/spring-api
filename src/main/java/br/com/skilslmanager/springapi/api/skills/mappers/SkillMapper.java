package br.com.skilslmanager.springapi.api.skills.mappers;

import br.com.skilslmanager.springapi.api.skills.dtos.SkillRequest;
import br.com.skilslmanager.springapi.api.skills.dtos.SkillResponse;
import br.com.skilslmanager.springapi.core.models.Skill;

public interface SkillMapper {
    Skill toSkill(SkillRequest skillRequest);

    SkillResponse toSkillResponse(Skill skill);

}
