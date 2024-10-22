package br.com.skilslmanager.springapi.api.jobs.controllers;

import br.com.skilslmanager.springapi.api.jobs.dtos.JobRequest;
import br.com.skilslmanager.springapi.api.jobs.dtos.JobResponse;
import br.com.skilslmanager.springapi.api.jobs.mappers.JobMapper;
import br.com.skilslmanager.springapi.core.exceptions.JobNotFoundException;
import br.com.skilslmanager.springapi.core.repositories.JobRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
@RequiredArgsConstructor
public class JobRestController {
    private final JobRepository jobRepository;
    private final JobMapper jobMapper;


    @GetMapping
    public List<JobResponse> getAll() {

        return jobRepository.findAll()
                .stream().map(jobMapper :: toJobResponse)
                .toList();
    }
    @GetMapping("/{id}")
    public JobResponse findById(@PathVariable Long id) {
        var job = jobRepository.findById(id)
                .orElseThrow(JobNotFoundException :: new);

        return jobMapper.toJobResponse(job);
    }

    @PostMapping
    @ResponseStatus(code = HttpStatus.CREATED)
    public JobResponse save(@RequestBody @Valid JobRequest jobRequest) {
        var job = jobMapper.toJob(jobRequest);
        job = jobRepository.save(job);

        return jobMapper.toJobResponse(job);
    }

    @PutMapping("/{id}")
    public JobResponse update(@RequestBody @Valid JobRequest jobRequest, @PathVariable Long id) {
        var job = jobRepository.findById(id)
                .orElseThrow(JobNotFoundException :: new);
        var jobData = jobMapper.toJob(jobRequest);
        BeanUtils.copyProperties(jobData, job, "id");
       job =   jobRepository.save(job);

        return jobMapper.toJobResponse(job);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(code = HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        var job = jobRepository.findById(id)
                .orElseThrow(JobNotFoundException :: new);

        jobRepository.delete(job);
           }

}
