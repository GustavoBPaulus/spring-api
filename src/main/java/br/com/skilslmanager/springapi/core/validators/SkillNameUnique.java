package br.com.skilslmanager.springapi.core.validators;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;


@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = {SkillNameUniqueValidator.class})
public @interface SkillNameUnique {

    String message() default "this ${validatedValue} skill name is already in use";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};


}
