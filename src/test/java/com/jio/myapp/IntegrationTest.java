package com.jio.myapp;

import com.jio.myapp.config.AsyncSyncConfiguration;
import com.jio.myapp.config.EmbeddedElasticsearch;
import com.jio.myapp.config.EmbeddedMongo;
import com.jio.myapp.config.JacksonConfiguration;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Base composite annotation for integration tests.
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@SpringBootTest(classes = { JioApplication30OctApp.class, JacksonConfiguration.class, AsyncSyncConfiguration.class })
@EmbeddedMongo
@EmbeddedElasticsearch
public @interface IntegrationTest {
}
