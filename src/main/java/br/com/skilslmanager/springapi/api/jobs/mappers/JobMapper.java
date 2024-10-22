package br.com.skilslmanager.springapi.api.jobs.mappers;

import br.com.skilslmanager.springapi.api.jobs.dtos.JobRequest;
import br.com.skilslmanager.springapi.api.jobs.dtos.JobResponse;
import br.com.skilslmanager.springapi.core.models.Job;

public interface JobMapper {
    JobResponse toJobResponse(Job job);

    Job toJob(JobRequest jobRequest);
}
