package com.flmfoods.chache;

import java.util.Objects;

import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.stereotype.Service;

@Service
public class CacheInspectionService {
	
	
	private final CacheManager cacheManager;
	
	public CacheInspectionService(CacheManager cacheManager) {
		
		this.cacheManager = cacheManager;
	}
	
	public void handleCache(String cacheName) {
		
		Cache cache = cacheManager.getCache(cacheName);
		
		if(cache!=null) {
			
			System.out.println("cache content :");
			
			System.out.println(Objects.requireNonNull(cache.getNativeCache()).toString());
		}else {
			System.out.println("there is no cahce with the name :"+ cacheName);
		}
	}

}
