package com.saint.benjamin.authentication.web.configuration;//package com.saint.benjamin.authentication.user.configuration;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.http.HttpMethod;
//import org.springframework.security.config.Customizer;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
//import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
//import org.springframework.security.config.http.SessionCreationPolicy;
//import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
//import org.springframework.security.web.SecurityFilterChain;
//
//@Configuration
//@EnableWebSecurity
////@EnableGlobalMethodSecurity(securedEnabled = true, prePostEnabled = true)
//public class AuthenticationServerConfiguration {
//
////    @Bean
////    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
////        return httpSecurity
////                .csrf(AbstractHttpConfigurer::disable)
////                .authorizeHttpRequests(registry -> {
////                    registry.requestMatchers("/home", "/register/**").permitAll();
////                    registry.requestMatchers("/admin/**").hasRole("ADMIN");
////                    registry.requestMatchers("/user/**").hasRole("USER");
////                    registry.anyRequest().authenticated();
////                })
////                .formLogin(httpSecurityFormLoginConfigurer -> {
////                    httpSecurityFormLoginConfigurer
////                            .loginPage("/login")
////                            //.successHandler(new AuthenticationSuccessHandler())
////                            .permitAll();
////                })
////                .build();
////    }
//
//    @Bean
//    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
//        http.csrf(AbstractHttpConfigurer::disable)
//                .authorizeHttpRequests(authorizationManagerRequestMatcherRegistry ->
//                        authorizationManagerRequestMatcherRegistry.requestMatchers(HttpMethod.DELETE).hasRole("ADMIN")
//                                .requestMatchers("/**").permitAll()
//                                .anyRequest().authenticated())
//                .httpBasic(Customizer.withDefaults())
//                .sessionManagement(httpSecuritySessionManagementConfigurer -> httpSecuritySessionManagementConfigurer
//                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS));
//
//        return http.build();
//    }
//
//    @Bean
//    public JwtGrantedAuthoritiesConverter jwtGrantedAuthoritiesConverter(){
//        return new JwtGrantedAuthoritiesConverter();
//    }
//}
