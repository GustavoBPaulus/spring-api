package br.com.skilslmanager.springapi.api.skills.dtos;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper=false)
//caso fosse retornar o Hatteos direto na classe de retorno, teria que extender SkillResponse aqui extends RepresentationModel<SkillResponse>
public class SkillResponse  {
    private Long id;
    private String name;
}
