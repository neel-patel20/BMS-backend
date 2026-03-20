package com.neel.opl.springadminserver;

import com.netflix.discovery.EurekaNamespace;
import de.codecentric.boot.admin.server.config.EnableAdminServer;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableAdminServer
@EnableDiscoveryClient
public class SpringAdminManager {

	public static void main(String[] args) {
		SpringApplication.run(SpringAdminManager.class, args);
	}

}
