package br.com.skilslmanager.springapi.core.validators;

import br.com.skilslmanager.springapi.core.repositories.SkillRepository;
import br.com.skilslmanager.springapi.core.services.http.HttpService;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SkillNameUniqueValidator implements ConstraintValidator<SkillNameUnique, String> {
    private final SkillRepository skillRepository;
    private final HttpService httpService;

    @Override
    public boolean isValid(String value, ConstraintValidatorContext constraintValidatorContext) {
      if(value == null)
        return true;
      var id = httpService.getPathVariable("id", Long.class);
      if(id.isEmpty()){
          return !skillRepository.existsByName(value);
      }
        return !skillRepository.existsByNameAndIdNot(value, id.get());
    }


}
