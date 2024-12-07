package br.com.skilslmanager.springapi.api.skills.controllers;

import br.com.skilslmanager.springapi.api.skills.assemblers.SkillAssembler;
import br.com.skilslmanager.springapi.api.skills.dtos.SkillRequest;
import br.com.skilslmanager.springapi.api.skills.dtos.SkillResponse;
import br.com.skilslmanager.springapi.api.skills.mappers.SkillMapper;
import br.com.skilslmanager.springapi.core.exceptions.SkillNotFoundException;
import br.com.skilslmanager.springapi.core.permissions.JobsPermissions;
import br.com.skilslmanager.springapi.core.repositories.SkillRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedResourcesAssembler;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController //@RestController é a soma das anotações @Controller e @ResponseBody
@RequiredArgsConstructor
@RequestMapping("/api/skills")
public class SkillRestController {
    private final SkillMapper skillMapper;
    private final SkillRepository skillRepository;
    private final SkillAssembler skillAssembler;
    private final PagedResourcesAssembler<SkillResponse> pagedResourcesAssembler;

    @GetMapping
    public CollectionModel<EntityModel<SkillResponse>> findAll(Pageable pageable) {
        var skills = skillRepository.findAll(pageable)
                .map(skillMapper::toSkillResponse);


        return pagedResourcesAssembler.toModel(skills, skillAssembler);
    }

    @GetMapping("/{id}")
    public EntityModel<SkillResponse> findById(@PathVariable Long id) {
        var skill = skillRepository.findById(id).map(skillMapper::toSkillResponse)
                .orElseThrow(SkillNotFoundException::new);

        return skillAssembler.toModel(skill);
    }

    @PostMapping
    @JobsPermissions.isCompany
    @ResponseStatus(HttpStatus.CREATED)
    public EntityModel<SkillResponse> save(@Valid @RequestBody SkillRequest skillRequest) {
        var skill = skillMapper.toSkill(skillRequest);
        skill = skillRepository.save(skill);
        var skillResponse = skillMapper.toSkillResponse(skill);
        return skillAssembler.toModel(skillResponse);
    }


    @PutMapping("/{id}")
    @JobsPermissions.isCompany
    public EntityModel<SkillResponse> update(@PathVariable Long id, @Valid @RequestBody SkillRequest skillRequest) {
        var skill = skillRepository.findById(id)
                .orElseThrow(SkillNotFoundException::new);
        BeanUtils.copyProperties(skillRequest, skill, "id");
        skill = skillRepository.save(skill);
        var skillResponse = skillMapper.toSkillResponse(skill);
        return skillAssembler.toModel(skillResponse);
    }


    @DeleteMapping("/{id}")
    @JobsPermissions.isCompany
    public ResponseEntity<?> delete(@PathVariable Long id) {
        var skill = skillRepository.findById(id)
                .orElseThrow(SkillNotFoundException::new);
        skillRepository.deleteById(skill.getId());

        return ResponseEntity.noContent().build();
    }

}
