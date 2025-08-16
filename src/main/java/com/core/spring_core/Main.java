package com.core.spring_core;

import com.core.container.Container;
import com.core.service.*;


public class Main {
    public static void main( String[] args ) throws Exception {
    	Container serviceContainer = new Container();
    	
    	serviceContainer.registerComponent(HelloService.class);
    	serviceContainer.registerComponent(Greeter.class);
    	
    	serviceContainer.injectDependencies();
    	
    	Greeter g = serviceContainer.getBean(Greeter.class);
    	g.greet();
    }
}
