package br.com.skilslmanager.springapi.core.exceptions;

public class SkillNotFoundException extends ModelNotFoundException {

    public SkillNotFoundException() {
        super("Skill not found");
    }

    public SkillNotFoundException(String message) {
        super(message);
    }
}
