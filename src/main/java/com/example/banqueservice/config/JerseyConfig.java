package com.example.banqueservice.config;

import com.example.banqueservice.rest.CompteRestJaxRSAPI;
import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.MediaType;
import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.server.ServerProperties;
import org.glassfish.jersey.jackson.JacksonFeature;
import org.glassfish.jersey.media.multipart.MultiPartFeature;
import org.glassfish.jersey.message.GZipEncoder;
import org.glassfish.jersey.server.filter.EncodingFilter;
import org.glassfish.jersey.server.validation.ValidationFeature;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;

@Component
@ApplicationPath("/api")
public class JerseyConfig extends ResourceConfig {
    public JerseyConfig() {
        // Enregistrement des contrôleurs
        register(CompteRestJaxRSAPI.class);
        
        // Activation des fonctionnalités
        property(ServerProperties.BV_SEND_ERROR_IN_RESPONSE, true);
        property(ServerProperties.BV_DISABLE_VALIDATE_ON_EXECUTABLE_OVERRIDE_CHECK, true);
        
        // Support JSON avec Jackson
        register(JacksonFeature.class);
        
        // Support XML avec JAXB
        register(org.glassfish.jersey.jaxb.internal.XmlCollectionJaxbProvider.App.class);
        register(org.glassfish.jersey.jaxb.internal.XmlJaxbElementProvider.App.class);
        register(org.glassfish.jersey.jaxb.internal.XmlRootElementJaxbProvider.App.class);
        register(org.glassfish.jersey.jaxb.internal.XmlListJaxbProvider.App.class);
        
        // Compression GZIP
        register(MultiPartFeature.class);
        EncodingFilter.enableFor(this, GZipEncoder.class);
        
        // Encodage UTF-8
        property(ServerProperties.DEFAULT_CHARSET_NAME, StandardCharsets.UTF_8.name());
    }
}
