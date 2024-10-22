package br.com.skilslmanager.springapi.api.jobs.mappers;

import br.com.skilslmanager.springapi.api.jobs.dtos.JobRequest;
import br.com.skilslmanager.springapi.api.jobs.dtos.JobResponse;
import br.com.skilslmanager.springapi.core.models.Job;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ModelMapperJobMapper implements JobMapper {
    private final ModelMapper modelMapper;

    @Override
    public JobResponse toJobResponse(Job job) {
        return modelMapper.map(job, JobResponse.class);
    }

    @Override
    public Job toJob(JobRequest jobRequest) {
        return modelMapper.map(jobRequest, Job.class);
    }


}
