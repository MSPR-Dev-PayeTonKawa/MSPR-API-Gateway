package com.payetonkawa.apigateway.configuration;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseToken;
import org.springframework.security.authentication.ReactiveAuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.util.List;

@Component
public class FirebaseAuthenticationManager implements ReactiveAuthenticationManager {

    @Override
    public Mono<Authentication> authenticate(Authentication authentication) {
        String token = authentication.getCredentials().toString();

        return Mono.fromCallable(() -> {
            FirebaseToken decodedToken = FirebaseAuth.getInstance().verifyIdToken(token);
            return (Authentication) new UsernamePasswordAuthenticationToken(decodedToken.getUid(), token, List.of());
        }).onErrorResume(e -> Mono.empty());
    }
}
