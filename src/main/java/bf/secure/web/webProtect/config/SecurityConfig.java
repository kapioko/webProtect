package bf.secure.web.webProtect.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.csrf().disable() // désactive CSRF pour API REST
                .authorizeHttpRequests()
                // endpoints publics
                .requestMatchers("/api/public/**").permitAll()
                // endpoints admin nécessitent authentification
                .requestMatchers("/api/admin/**").authenticated()
                .and()
                .httpBasic(); // ⚠️ à remplacer plus tard par JWT
        return http.build();
    }
}
