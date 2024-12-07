package br.com.skilslmanager.springapi.api.jobs.controllers;

import br.com.skilslmanager.springapi.api.jobs.assemblers.JobAssembler;
import br.com.skilslmanager.springapi.api.jobs.dtos.JobRequest;
import br.com.skilslmanager.springapi.api.jobs.dtos.JobResponse;
import br.com.skilslmanager.springapi.api.jobs.mappers.JobMapper;
import br.com.skilslmanager.springapi.core.exceptions.JobNotFoundException;
import br.com.skilslmanager.springapi.core.permissions.JobsPermissions;
import br.com.skilslmanager.springapi.core.repositories.JobRepository;
import br.com.skilslmanager.springapi.core.services.auth.SecurityService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedResourcesAssembler;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/jobs")
@RequiredArgsConstructor
public class JobRestController {
    private final JobRepository jobRepository;
    private final JobMapper jobMapper;
    private final JobAssembler jobAssembler;
    private final PagedResourcesAssembler<JobResponse> pagedResourcesAssembler;
    private final SecurityService securityService;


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
    @JobsPermissions.isCompany
    @ResponseStatus(code = HttpStatus.CREATED)
    public EntityModel<JobResponse> save(@RequestBody @Valid JobRequest jobRequest) {
        var job = jobMapper.toJob(jobRequest);
        job.setCompany(securityService.getCurrentUser());
        job = jobRepository.save(job);
        var jobResponse =  jobMapper.toJobResponse(job);
        return jobAssembler.toModel(jobResponse);
    }

    @PutMapping("/{id}")
   @JobsPermissions.isOwner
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
    @JobsPermissions.isOwner
    public ResponseEntity<?> delete(@PathVariable Long id){
        var job = jobRepository.findById(id)
                .orElseThrow(JobNotFoundException :: new);

        jobRepository.delete(job);
        return ResponseEntity.noContent().build();
           }

}
