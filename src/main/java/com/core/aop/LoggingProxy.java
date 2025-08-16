package com.core.aop;
import java.lang.reflect.*;

public class LoggingProxy implements InvocationHandler {
	private final Object target;
	
	public LoggingProxy(Object target) {
		this.target = target;
	}
	
	@Override
	public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
		if(method.isAnnotationPresent(Around.class)) {
			System.out.println("AOP:"+method.getName()+"ready");
		}
		
		Object result = method.invoke(target, args);
		
		if(method.isAnnotationPresent(Around.class)) {
			System.out.println("AOP"+method.getName()+"done");
		}
		
		return result;
	}
	
	public static <T> T createProxy(Class<T> intf, T instance) {
		return (T) Proxy.newProxyInstance(intf.getClassLoader(), new Class<?>[] {intf}, new LoggingProxy(instance));
	}
}