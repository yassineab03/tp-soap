package com.acme.cxf;

import com.acme.cxf.impl.HelloServiceImpl;
import com.acme.cxf.security.UTPasswordCallback;
import java.util.Map;
import org.apache.cxf.jaxws.JaxWsServerFactoryBean;
import org.apache.cxf.ws.security.wss4j.WSS4JInInterceptor;

public class SecureServer {
    public static void main(String[] args) {
        String address = "http://localhost:8080/services/hello-secure";
        Map<String, Object> properties = Map.of(
            "action", "UsernameToken",
            "passwordType", "PasswordText",
            "passwordCallbackRef", new UTPasswordCallback(Map.of("student", "secret123"))
        );

        JaxWsServerFactoryBean factory = new JaxWsServerFactoryBean();
        factory.setServiceClass(HelloServiceImpl.class);
        factory.setServiceBean(new HelloServiceImpl());
        factory.setAddress(address);
        factory.getInInterceptors().add(new WSS4JInInterceptor(properties));
        factory.create();
        System.out.println("Secure WSDL: " + address + "?wsdl");
    }
}
