package com.ravenrodrigo.inusento_api.service.implementation;


import com.ravenrodrigo.inusento_api.service.IExternalIntegrationService;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;


/**
 * @author Raven Rodrigo
 * @project inusento-api
 * @created April 10, 2026
 */
@Service
public class ExternalIntegrationImpl implements IExternalIntegrationService {

    /**
     *  Fetch users from external API
     * @return users
     */
    public String fetchExternal() {
        return WebClient.create().get().uri("https://jsonplaceholder.typicode.com/users")
                .retrieve().bodyToMono(String.class).block();
    }
}
