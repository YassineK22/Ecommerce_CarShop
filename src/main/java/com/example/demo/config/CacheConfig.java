package com.example.demo.config;

import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.concurrent.ConcurrentMapCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Cache local en mémoire pour les annonces.
 * Aucune dépendance supplémentaire, aucun serveur : Spring fournit
 * ConcurrentMapCacheManager (une simple ConcurrentHashMap par cache).
 *
 * Deux caches :
 * - "annonces" : la liste paginée et filtrée des annonces ;
 * - "annonce"  : le détail d'une annonce, indexé par son identifiant.
 */
@Configuration
@EnableCaching
public class CacheConfig {

	public static final String ANNONCES = "annonces";

	public static final String ANNONCE = "annonce";

	@Bean
	public CacheManager cacheManager() {
		return new ConcurrentMapCacheManager(ANNONCES, ANNONCE);
	}
}
