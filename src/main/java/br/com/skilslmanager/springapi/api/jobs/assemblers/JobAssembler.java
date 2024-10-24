package br.com.skilslmanager.springapi.api.jobs.assemblers;

import br.com.skilslmanager.springapi.api.jobs.dtos.JobResponse;
import br.com.skilslmanager.springapi.api.skills.controllers.SkillRestController;
import br.com.skilslmanager.springapi.api.skills.dtos.SkillResponse;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.SimpleRepresentationModelAssembler;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.stereotype.Component;

@Component
public class JobAssembler implements SimpleRepresentationModelAssembler<JobResponse> {

    @Override
    public void addLinks(EntityModel<JobResponse> resource) {
        var id = resource.getContent().getId();
        var selfLink = WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(SkillRestController.class).findById(id))
                .withSelfRel().withType("GET");

        var updateLink = WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(SkillRestController.class).update(id, null))
                .withRel("update").withType("PUT");

        var deleteLink = WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(SkillRestController.class).delete(id))
                .withRel("delete").withType("DELETE");

        resource.add(selfLink, updateLink, deleteLink);

    }

    @Override
    public void addLinks(CollectionModel<EntityModel<JobResponse>> resources) {
        var selfLink = WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(SkillRestController.class).findAll(null))
                .withSelfRel()
                .withType("GET");

        var createLink = WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(SkillRestController.class).save(null))
                .withRel("create")
                .withType("POST");
        resources.add(selfLink, createLink);
    }
}
