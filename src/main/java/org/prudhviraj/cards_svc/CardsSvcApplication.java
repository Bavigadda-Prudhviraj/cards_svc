package org.prudhviraj.cards_svc;

import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.annotations.servers.Server;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.prudhviraj.cards_svc.dto.CardsContactInfoDto;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
@EnableFeignClients
@EnableJpaAuditing(auditorAwareRef = "auditAwareImpl")
@EnableConfigurationProperties(CardsContactInfoDto.class)
@OpenAPIDefinition(
        info = @Info(
                title = "Cards Service API",
                description = "API for managing customer cards, including creation, updates, and retrieval.",
                version = "v1",
                contact = @Contact(
                        name = "Bavigadda Prudhviraj",
                        email = "prudhviraj729@gmail.com",
                        url = "https://www.linkedin.com/in/bavigadda-prudhviraj-822568210/"
                ),
                license = @License(
                        name = "Apache 2.0",
                        url = "https://www.apache.org/licenses/LICENSE-2.0"
                )
        ),
        servers = {
                @Server(url = "http://localhost:9000", description = "Local Development Server"),
                @Server(url = "https://cards-svc.example.com", description = "Production Server")
        },
        tags = {
                @Tag(name = "Cards", description = "Operations related to customer cards")
        },
        externalDocs = @ExternalDocumentation(
                description = "GitHub Repository",
                url = "https://github.com/Bavigadda-Prudhviraj"
        )
)
public class CardsSvcApplication {

    public static void main(String[] args) {
        SpringApplication.run(CardsSvcApplication.class, args);
    }

}
