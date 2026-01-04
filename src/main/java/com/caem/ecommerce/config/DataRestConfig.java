package com.caem.ecommerce.config;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;
import org.springframework.data.rest.webmvc.config.RepositoryRestConfigurer;
import org.springframework.http.HttpMethod;
import org.springframework.web.servlet.config.annotation.CorsRegistry;

import com.caem.ecommerce.entity.Country;
import com.caem.ecommerce.entity.Product;
import com.caem.ecommerce.entity.ProductCategory;
import com.caem.ecommerce.entity.State;

import jakarta.persistence.EntityManager;
import jakarta.persistence.metamodel.EntityType;

@Configuration
public class DataRestConfig implements RepositoryRestConfigurer {

	private EntityManager entityManager;

	public DataRestConfig(EntityManager entityManager) {
		super();
		this.entityManager = entityManager;
	}

	@Override
	public void configureRepositoryRestConfiguration(RepositoryRestConfiguration config, CorsRegistry cors) {
		RepositoryRestConfigurer.super.configureRepositoryRestConfiguration(config, cors);
		HttpMethod[] unsupportedActions = { HttpMethod.POST, HttpMethod.PUT, HttpMethod.DELETE };

		List<Class<?>> entityClasses = Arrays.asList(Product.class, ProductCategory.class, Country.class, State.class);
		entityClasses.forEach(classType -> disableHttpMethods(classType, config, unsupportedActions));

		// call internal helper method
		exposeIds(config);
	}

	private void disableHttpMethods(Class classType, RepositoryRestConfiguration config,
			HttpMethod[] unsupportedActions) {
		config.getExposureConfiguration().forDomainType(classType)
				.withItemExposure((metdata, httpMethods) -> httpMethods.disable(unsupportedActions))
				.withCollectionExposure((metdata, httpMethods) -> httpMethods.disable(unsupportedActions));
	}

	private void exposeIds(RepositoryRestConfiguration config) {
		Set<EntityType<?>> entities = entityManager.getMetamodel().getEntities();
		List<Class> entityClasses = new ArrayList<>();

		for (EntityType entity : entities) {
			entityClasses.add(entity.getJavaType());
		}

		Class[] domainTypes = entityClasses.toArray(new Class[0]);
		config.exposeIdsFor(domainTypes);
	}

}
