package com.ravenrodrigo.inusento_api.controller;

import com.ravenrodrigo.inusento_api.service.implementation.ExternalIntegrationImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author Raven Rodrigo
 * @project inusento-api
 * @created April 10, 2026
 */
@RestController
@RequestMapping("/api")
public class ExternalIntegrationController {

    @Autowired
    private final ExternalIntegrationImpl externalIntegration;

    public ExternalIntegrationController(ExternalIntegrationImpl externalIntegration) {
        this.externalIntegration = externalIntegration;
    }

    /**
     * Triggers the fetch from external API
     * @return users
     */
    @GetMapping("/fetch-external")
    public List<String> getExternal() {
        return externalIntegration.fetchExternal();
    }
}
