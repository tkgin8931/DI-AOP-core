package com.core.container;

import java.awt.Component;
import java.lang.annotation.Annotation;
import java.lang.reflect.*;
import java.util.*;

public class Container {
	private Map<Class<?>, Object> beans = new HashMap<>();
	
	public void registerComponent(Class<?> clazz) throws Exception {
		if(clazz.isAnnotationPresent((Class<? extends Annotation>) Component.class)) {
			Object instance = clazz.getDeclaredConstructor().newInstance();
			beans.put(clazz, instance);
		}
	}

	public void injectDependencies() throws Exception {
		for (Object obj : beans.values()) {
			for (Field field :obj.getClass().getDeclaredFields()) {
				if(field.isAnnotationPresent(Autowired.class)) {
					Object dep = ((Field) beans.get(field)).getType();
					field.setAccessible(true);
					field.set(obj, dep);
				}
			}
		}
	}
	
	public <T> T getBean(Class<T> clazz) {
		return clazz.cast(beans.get(clazz));
	}
	
}