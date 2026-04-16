package com.ravenrodrigo.inusento_api.service.implementation;


import com.ravenrodrigo.inusento_api.dto.UserDTO;
import com.ravenrodrigo.inusento_api.entity.EnrichedUser;
import com.ravenrodrigo.inusento_api.service.IExternalIntegrationService;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import tools.jackson.databind.JavaType;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.Map;


/**
 * @author Raven Rodrigo
 * @project inusento-api
 * @created April 10, 2026
 */
@Service
public class ExternalIntegrationImpl implements IExternalIntegrationService {

    ObjectMapper objectMapper = new ObjectMapper();

    /**
     *  Fetch users from external API
     * @return users
     */
    public List<String> fetchExternal() {
        // Deserialize the HTTP request
        String usersJson = WebClient.create().get().uri("https://jsonplaceholder.typicode.com/users")
                .retrieve().bodyToMono(String.class).block();

        // Handle types when deserializing json
        JavaType type = objectMapper.getTypeFactory().constructCollectionType(List.class, UserDTO.class);

        // Return the id, name, email
        return objectMapper.readValue(usersJson, type);
    }

}
