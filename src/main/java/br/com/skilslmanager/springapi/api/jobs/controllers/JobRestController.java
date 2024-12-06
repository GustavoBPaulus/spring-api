package br.com.skilslmanager.springapi.api.jobs.controllers;

import br.com.skilslmanager.springapi.api.jobs.assemblers.JobAssembler;
import br.com.skilslmanager.springapi.api.jobs.dtos.JobRequest;
import br.com.skilslmanager.springapi.api.jobs.dtos.JobResponse;
import br.com.skilslmanager.springapi.api.jobs.mappers.JobMapper;
import br.com.skilslmanager.springapi.api.skills.assemblers.SkillAssembler;
import br.com.skilslmanager.springapi.api.skills.dtos.SkillResponse;
import br.com.skilslmanager.springapi.core.exceptions.JobNotFoundException;
import br.com.skilslmanager.springapi.core.repositories.JobRepository;
import br.com.skilslmanager.springapi.core.services.auth.AuthenticatedUser;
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
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
@RequiredArgsConstructor
public class JobRestController {
    private final JobRepository jobRepository;
    private final JobMapper jobMapper;
    private final JobAssembler jobAssembler;
    private final PagedResourcesAssembler<JobResponse> pagedResourcesAssembler;



    @GetMapping
    public CollectionModel<EntityModel<JobResponse>> getAll(Pageable pageable) {

        var jobs = jobRepository.findAll(pageable)
                .map(jobMapper :: toJobResponse);

        return pagedResourcesAssembler.toModel(jobs, jobAssembler);
    }
    @GetMapping("/{id}")
    public EntityModel<JobResponse> findById(@PathVariable Long id) {
        var job = jobRepository.findById(id)
                .orElseThrow(JobNotFoundException :: new);
        var jobResponse = jobMapper.toJobResponse(job);

        return jobAssembler.toModel(jobResponse);
    }

    @PostMapping
    @PreAuthorize("hasAuthority('COMPANY')")
    @ResponseStatus(code = HttpStatus.CREATED)
    public EntityModel<JobResponse> save(@RequestBody @Valid JobRequest jobRequest, Authentication authentication) {
        var job = jobMapper.toJob(jobRequest);
        var authenticatedUser = (AuthenticatedUser)authentication.getPrincipal();
        job.setCompany(authenticatedUser.getUser());
        job = jobRepository.save(job);
        var jobResponse =  jobMapper.toJobResponse(job);
        return jobAssembler.toModel(jobResponse);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('COMPANY')")
    public EntityModel<JobResponse> update(@RequestBody @Valid JobRequest jobRequest, @PathVariable Long id) {
        var job = jobRepository.findById(id)
                .orElseThrow(JobNotFoundException :: new);
        var jobData = jobMapper.toJob(jobRequest);
        BeanUtils.copyProperties(jobData, job, "id", "company", "candidates");
       job =   jobRepository.save(job);
       var jobResponse = jobMapper.toJobResponse(job);
        return jobAssembler.toModel(jobResponse);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('COMPANY')")
    public ResponseEntity<?> delete(@PathVariable Long id){
        var job = jobRepository.findById(id)
                .orElseThrow(JobNotFoundException :: new);

        jobRepository.delete(job);
        return ResponseEntity.noContent().build();
           }

}
