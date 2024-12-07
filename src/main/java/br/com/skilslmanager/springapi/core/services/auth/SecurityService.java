package br.com.skilslmanager.springapi.core.services.auth;

import br.com.skilslmanager.springapi.core.models.User;
import br.com.skilslmanager.springapi.core.repositories.JobRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.authentication.InsufficientAuthenticationException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class SecurityService {
    private final JobRepository jobRepository;

    public Authentication getAuthentication() {
        //fora do controller podemos pegar o Authentication pelo SecurityContextHolder
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        return authentication;
    }
    public boolean isAutenticated(){
        var authentication = getAuthentication();
        return authentication != null && !(authentication instanceof AnonymousAuthenticationToken)
                && authentication.isAuthenticated();
    }

    public User getCurrentUser(){
        if(!isAutenticated()){
            throw new InsufficientAuthenticationException("Unauthenticated");
        }
        var authentication = (AuthenticatedUser) getAuthentication().getPrincipal();
        return authentication.getUser();
    }

    public boolean isOwner(String companyEmail, Long jobId){
        return jobRepository.existsByCompanyEmailAndId(companyEmail, jobId);
    }
}
