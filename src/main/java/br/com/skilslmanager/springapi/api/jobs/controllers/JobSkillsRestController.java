package br.com.skilslmanager.springapi.api.jobs.controllers;

import br.com.skilslmanager.springapi.api.skills.dtos.SkillResponse;
import br.com.skilslmanager.springapi.api.skills.mappers.SkillMapper;
import br.com.skilslmanager.springapi.core.exceptions.JobNotFoundException;
import br.com.skilslmanager.springapi.core.repositories.JobRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/jobs/{id}/skills")
@RequiredArgsConstructor
public class JobSkillsRestController {
    private final SkillMapper skillMapper;
    private final JobRepository jobRepository;

    @GetMapping
    public List<SkillResponse> findSkillsByJobId(@PathVariable Long id) {
        var job = jobRepository.findById(id)
                .orElseThrow(JobNotFoundException:: new);
        var skillsResposeList = job.getSkills().stream()
                .map(skillMapper :: toSkillResponse)
                .toList();
        return skillsResposeList;
    }
}
