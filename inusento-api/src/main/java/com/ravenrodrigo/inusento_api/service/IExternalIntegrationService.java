package com.ravenrodrigo.inusento_api.service;


import com.ravenrodrigo.inusento_api.entity.EnrichedUser;

import java.util.List;

/**
 * @author Raven Rodrigo
 * @project inusento-api
 * @created April 10, 2026
 */
public interface IExternalIntegrationService {
    List<String> fetchExternal();
}
