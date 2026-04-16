package com.ravenrodrigo.inusento_api.service;

import com.ravenrodrigo.inusento_api.dto.UserDTO;
import com.ravenrodrigo.inusento_api.repository.InternalRepository;
import com.ravenrodrigo.inusento_api.service.implementation.ExternalIntegrationImpl;
import org.h2.engine.User;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.json.JsonParseException;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.autoconfigure.WebMvcProperties;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.DeserializationFeature;
import tools.jackson.databind.MappingIterator;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.ObjectReader;
import tools.jackson.databind.json.JsonMapper;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * @author Raven Rodrigo
 * @project inusento-api
 * @created April 16, 2026
 */
@SpringBootTest
public class ExternalIntegrationServiceUnitTest {

    @InjectMocks
    ExternalIntegrationImpl externalIntegration;

    @Mock
    InternalRepository internalRepository;

    @Test
    @DisplayName("Return users from external api")
    void shouldReturnUsersFromExternalApi() throws Exception {

        // Arrange
        final List<UserDTO> expectedUsersList = Arrays.asList(
                new UserDTO(4L , "John Doe", "johndoe@example.com"),
                new UserDTO(2L, "Juan Dela Cruz", "juandelacruz@example.com"));

        final String usersJsonTest = "[" +
                "{" +
                    "\"id\":\"4\"," +
                    "\"name\":\"John Doe\"," +
                    "\"email\":\"johndoe@example.com\"" +
                "}," +
                "{" +
                    "\"id\":\"2\"," +
                    "\"name\":\"Juan Dela Cruz\"," +
                    "\"email\":\"juandelacruz@example.com\"" +
                "}]";

        // Act
        final ObjectMapper objectMapper = new ObjectMapper();
        List<UserDTO> externalUsersList = objectMapper.readValue(usersJsonTest, new TypeReference<>() {});

        // Assert
        assertThat(expectedUsersList).usingRecursiveComparison()
                .isEqualTo(externalUsersList);
    }
}
