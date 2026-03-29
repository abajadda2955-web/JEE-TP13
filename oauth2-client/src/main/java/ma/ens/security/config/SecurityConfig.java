package ma.ens.security.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // Règles d'accès aux URLs
                .authorizeHttpRequests(auth -> auth
                        // La page d'accueil et la page de login sont accessibles à tous
                        .requestMatchers("/", "/login**", "/css/**").permitAll()
                        // Tout le reste nécessite d'être authentifié
                        .anyRequest().authenticated()
                )
                // Activation du login OAuth2 (Google s'occupe de tout)
                .oauth2Login(oauth2 -> oauth2
                        .loginPage("/login")                    // Page de login personnalisée (optionnel)
                        .defaultSuccessUrl("/profile", true)    // Redirection après connexion réussie
                )
                // Configuration de la déconnexion
                .logout(logout -> logout
                        .logoutSuccessUrl("/")                  // Retour à l'accueil après déconnexion
                        .invalidateHttpSession(true)            // Supprime la session
                        .clearAuthentication(true)              // Efface l'authentification
                        .deleteCookies("JSESSIONID")            // Supprime le cookie de session
                );

        return http.build();
    }
}