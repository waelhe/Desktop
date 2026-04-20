package com.marketplace.shared.cache;

import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Configuration;

/**
 * Cache configuration separated from the main application class,
 * as recommended by Spring Boot:
 * "Avoid placing @EnableCaching on the main application class
 * because it makes caching mandatory even in tests."
 *
 * @Cacheable is used in CatalogService, PricingService, and SearchService.
 */
@Configuration
@EnableCaching
public class CacheConfig {
}
