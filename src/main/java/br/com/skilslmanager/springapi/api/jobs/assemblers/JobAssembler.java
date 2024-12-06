package br.com.skilslmanager.springapi.api.jobs.assemblers;

import br.com.skilslmanager.springapi.api.jobs.controllers.JobRestController;
import br.com.skilslmanager.springapi.api.jobs.controllers.JobSkillsRestController;
import br.com.skilslmanager.springapi.api.jobs.dtos.JobResponse;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.SimpleRepresentationModelAssembler;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;


@Component
public class JobAssembler implements SimpleRepresentationModelAssembler<JobResponse> {

    @Override
    public void addLinks(EntityModel<JobResponse> resource) {
        var id = resource.getContent().getId();

        var selfLink = linkTo(methodOn(JobRestController.class).findById(id))
                .withSelfRel()
                .withType("GET");

        var updateLink = linkTo(methodOn(JobRestController.class).update(null, id))
                .withRel("update")
                .withType("PUT");

        var deleteLink = WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(JobRestController.class).delete(id))
                .withRel("delete")
                .withType("DELETE");

        var skillsLink = linkTo(methodOn(JobSkillsRestController.class).findSkillsByJobId(id))
                .withRel("skills")
                .withType("GET");

        resource.add(selfLink, updateLink, deleteLink, skillsLink);
    }



    @Override
    public void addLinks(CollectionModel<EntityModel<JobResponse>> resources) {
        var selfLink = linkTo(methodOn(JobRestController.class).getAll(null))
                .withSelfRel()
                .withType("GET");

        var createLink = linkTo(methodOn(JobRestController.class).save(null, null))
                .withRel("create")
                .withType("POST");

        resources.add(selfLink, createLink);
    }

}