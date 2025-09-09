package com.arquitetura.arquiteturaspring;

import org.springframework.boot.Banner;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.env.ConfigurableEnvironment;

@SpringBootApplication
@EnableConfigurationProperties
public class Application {

	public static void main(String[] args) {

        //SpringApplication.run(ArquiteturaspringApplication.class, args);

        SpringApplicationBuilder builder =
                new SpringApplicationBuilder(Application.class);

        //Desligar o banner
        builder.bannerMode(Banner.Mode.OFF);

        //lazy
        //builder.lazyInitialization(true);

        //perfil de produção
        builder.profiles("prudocao", "homologacao");

        //Start
        builder.run(args);


        //injeção de dependências contento da aplicação já iniciada
        ConfigurableApplicationContext applicationContext = builder.context();
        //var produtoRepository = applicationContext.getBean("produtodRepository");


        //acessar uma propriedade
        //ConfigurableEnvironment environment = applicationContext.getEnvironment();
        //String applicationName = environment.getProperty("spring.application.name");
        //System.out.println("Nome da aplicação: " + applicationName);


        //caso precise para de bug de algo
        //builder.properties("spring.datasource.url=jdbc://");

        ExemploValue value = applicationContext.getBean(ExemploValue.class);
        value.imprimirVariavel();

        AppProperties properties = applicationContext.getBean(AppProperties.class);
        System.out.println(properties.getValor1());


    }

}
