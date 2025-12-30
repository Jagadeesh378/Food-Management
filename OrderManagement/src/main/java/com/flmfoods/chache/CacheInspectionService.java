package com.flmfoods.chache;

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
			
			System.out.println("cache is caught :");
			
			System.out.println(cache);
		}else {
			System.out.println("there is no cahce with the name :"+ cache);
		}
	}

}
