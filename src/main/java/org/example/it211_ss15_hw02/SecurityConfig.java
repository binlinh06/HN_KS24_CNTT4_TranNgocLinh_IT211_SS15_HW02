package org.example.it211_ss15_hw02;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http

                // Tắt CSRF cho REST API
                .csrf(csrf -> csrf.disable())

                // Không sử dụng Session
                .sessionManagement(session ->
                        session.sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS))

                .authorizeHttpRequests(auth -> auth

                        // API công khai
                        .requestMatchers(
                                "/api/auth/login",
                                "/api/auth/register"
                        ).permitAll()

                        // Các API khác phải xác thực
                        .requestMatchers("/api/**")
                        .authenticated()

                        .anyRequest().permitAll()
                )

                // Tắt form login mặc định
                .formLogin(form -> form.disable())

                // Tắt logout mặc định
                .logout(logout -> logout.disable())

                // Dùng HTTP Basic để test (có thể thay bằng JWT Filter)
                .httpBasic(Customizer.withDefaults());

        return http.build();
    }
}