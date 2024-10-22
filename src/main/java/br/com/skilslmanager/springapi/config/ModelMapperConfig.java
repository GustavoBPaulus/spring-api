package br.com.skilslmanager.springapi.config;

import br.com.skilslmanager.springapi.api.jobs.dtos.JobRequest;
import br.com.skilslmanager.springapi.core.models.Job;
import br.com.skilslmanager.springapi.core.models.Skill;
import br.com.skilslmanager.springapi.core.repositories.SkillRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.Converter;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeMap;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;
@Configuration
@RequiredArgsConstructor
public class ModelMapperConfig {
    private final SkillRepository skillRepository;

    @Bean
    ModelMapper modelMapper(){
        var modelMapper = new ModelMapper();
        TypeMap<JobRequest, Job> typeMapJobRequestToJob = modelMapper.createTypeMap(JobRequest.class, Job.class);
        typeMapJobRequestToJob.addMappings(
                mapper ->{
                    mapper
                            .using(converterFromLongListToSKillList())
                            .map(JobRequest :: getSkills, Job::setSkills);
                }

        );

        return modelMapper;
    }
    private Converter<List<Long>, List<Skill>> converterFromLongListToSKillList(){
        return context -> skillRepository.findAllById(context.getSource());
    }

}
