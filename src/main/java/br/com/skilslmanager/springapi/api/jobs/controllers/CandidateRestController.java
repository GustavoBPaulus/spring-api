package br.com.skilslmanager.springapi.api.jobs.controllers;

import br.com.skilslmanager.springapi.core.exceptions.JobNotFoundException;
import br.com.skilslmanager.springapi.core.permissions.JobsPermissions;
import br.com.skilslmanager.springapi.core.repositories.JobRepository;
import br.com.skilslmanager.springapi.core.services.auth.SecurityService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/jobs/{id}")
public class CandidateRestController {
    private final JobRepository jobRepository;
    private final SecurityService securityService;

    @PostMapping("/apply")
    @JobsPermissions.isCandidate
    public ResponseEntity<?> apply(@PathVariable Long id) {
        var job = jobRepository.findById(id).orElseThrow(JobNotFoundException :: new);
        job.getCandidates().add(securityService.getCurrentUser());
        jobRepository.save(job);
        return ResponseEntity.noContent().build();
    }

}
