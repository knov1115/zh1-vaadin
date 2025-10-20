package hu.pte.mik.zh1vaadin.config;

import com.vaadin.flow.component.login.LoginOverlay;
import com.vaadin.flow.spring.security.VaadinWebSecurity;
import hu.pte.mik.zh1vaadin.ui.view.LoginView;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.builders.WebSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@EnableWebSecurity
@Configuration
public class SecurityConfig extends VaadinWebSecurity {

    @Override
    protected void configure(HttpSecurity http) throws Exception {
        super.configure(http);
        setLoginView(http, LoginView.class);
    }

    @Bean
    public UserDetailsService users() {
        return new InMemoryUserDetailsManager(
                User.builder()
                    .username("cat")
                    .password("{noop}password")
                    .roles("REGISTER", "CAT")
                    .build(),
                User.builder()
                    .username("dog")
                    .password("{noop}password")
                    .roles("DOG")
                    .build(),
                User.builder()
                    .username("sharpsh00t3r42")
                    .password("{noop}password")
                    .roles("PARROT", "TURTLE", "FERRET")
                    .build(),
                User.builder()
                    .username("admin")
                    .password("{noop}password")
                    .roles("ADMIN", "REGISTER", "CAT", "DOG", "PARROT", "TURTLE", "FERRET")
                    .build());
    }
}
