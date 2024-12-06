package br.com.skilslmanager.springapi.api.jobs.controllers;

import br.com.skilslmanager.springapi.api.skills.dtos.SkillResponse;
import br.com.skilslmanager.springapi.core.exceptions.JobNotFoundException;
import br.com.skilslmanager.springapi.core.exceptions.SkillNotFoundException;
import br.com.skilslmanager.springapi.core.repositories.JobRepository;
import br.com.skilslmanager.springapi.core.services.auth.AuthenticatedUser;
import lombok.RequiredArgsConstructor;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/jobs/{id}")
public class CandidateRestController {
    private final JobRepository jobRepository;

    @PostMapping("/apply")
    @PreAuthorize("hasAuthority('CANDIDATE')")
    public ResponseEntity<?> apply(@PathVariable Long id, Authentication authentication) {
        var job = jobRepository.findById(id).orElseThrow(JobNotFoundException :: new);
        var authenticatedUser = (AuthenticatedUser) authentication.getPrincipal();
        job.getCandidates().add(authenticatedUser.getUser());
        jobRepository.save(job);
        return ResponseEntity.noContent().build();
    }

}
