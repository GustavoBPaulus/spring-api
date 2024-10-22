package br.com.skilslmanager.springapi.api.skills.mappers;

import br.com.skilslmanager.springapi.api.skills.dtos.SkillRequest;
import br.com.skilslmanager.springapi.api.skills.dtos.SkillResponse;
import br.com.skilslmanager.springapi.core.models.Skill;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class ModelMapperSkillMapper implements SkillMapper {
    ModelMapper modelMapper;


    @Override
    public Skill toSkill(SkillRequest skillRequest) {
        return modelMapper.map(skillRequest, Skill.class);
    }

    @Override
    public SkillResponse toSkillResponse(Skill skill) {
        return modelMapper.map(skill, SkillResponse.class);
    }
}
