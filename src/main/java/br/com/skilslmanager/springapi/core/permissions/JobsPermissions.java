package br.com.skilslmanager.springapi.core.permissions;

import org.springframework.security.access.prepost.PreAuthorize;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

public @interface JobsPermissions {
    @Target(ElementType.METHOD)
    @Retention(RetentionPolicy.RUNTIME)
    @PreAuthorize("""
        hasAuthority('COMPANY')
         and @securityService.isOwner(principal.username,#id)
""")
    public @interface isOwner{}

    @PreAuthorize("hasAuthority('COMPANY')")
    public @interface isCompany{}

    @PreAuthorize("hasAuthority('CANDIDATE')")
    public @interface isCandidate{}
}
