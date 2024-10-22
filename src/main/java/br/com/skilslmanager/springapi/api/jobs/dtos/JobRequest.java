package br.com.skilslmanager.springapi.api.jobs.dtos;

import br.com.skilslmanager.springapi.core.enums.JobLevel;
import br.com.skilslmanager.springapi.core.enums.JobType;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JobRequest {
    @NotEmpty
    @Size(min = 1, max = 100)
    private String title;

    @NotEmpty
    @Size(min = 10, max = 255)
    private String description;

    @NotEmpty
    @Size(min = 1, max = 100)
    private String company;

    @NotEmpty
    @Size(min = 3, max = 100)
    private String location;

    @NotNull
    private JobType jobType;

    @NotNull
    private JobLevel jobLevel;

    @NotNull
    @Positive
    private BigDecimal salary;

    @NotEmpty
    private List<Long> skills;
}
