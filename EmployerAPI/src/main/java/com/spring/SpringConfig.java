package com.spring;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;
import org.springframework.data.rest.webmvc.config.RepositoryRestConfigurer;
import org.springframework.http.HttpMethod;
import org.springframework.web.servlet.config.annotation.CorsRegistry;

import com.spring.model.Employer;

@Configuration
public class SpringConfig implements RepositoryRestConfigurer {

	@Override
	public void configureRepositoryRestConfiguration(RepositoryRestConfiguration config, CorsRegistry cors) {
		HttpMethod[] preventMethod = { HttpMethod.GET, HttpMethod.POST, HttpMethod.DELETE, HttpMethod.PUT };
	
		config.getExposureConfiguration().forDomainType(Employer.class)
		.withItemExposure((metadata,httpMethods)-> httpMethods.disable(preventMethod))
						
		.withCollectionExposure((metadata,httpMethods)->httpMethods.disable(preventMethod));
	}


}
