package com.github.judson.paiva.arquitecturaspring;

import org.apache.catalina.core.ApplicationContext;
import org.springframework.boot.Banner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class ArquitecturaspringApplication {

	public static void main(String[] args) {
        //SpringApplication.run(ArquitecturaspringApplication.class, args);

        SpringApplicationBuilder builder = new SpringApplicationBuilder(ArquitecturaspringApplication.class);

        builder.bannerMode(Banner.Mode.OFF);
        ConfigurableApplicationContext applicationContext = builder.context();

        builder.run(args);

	}

}
