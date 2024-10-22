package br.com.skilslmanager.springapi.api.skills.dtos;

import br.com.skilslmanager.springapi.core.validators.SkillNameUnique;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SkillRequest {
    @NotEmpty
    @SkillNameUnique
    private String name;

}
