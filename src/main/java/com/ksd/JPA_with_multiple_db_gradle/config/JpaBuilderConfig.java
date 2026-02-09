//package com.ksd.JPA_with_multiple_db_gradle.config;
//
//import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
//
//import java.util.HashMap;
//
//@Configuration
//public class JpaBuilderConfig {
//
//    @Bean
//    public EntityManagerFactoryBuilder entityManagerFactoryBuilder() {
//        return new EntityManagerFactoryBuilder(
//                new HibernateJpaVendorAdapter(),
//                new HashMap<>(),  // JPA properties, can be empty
//                null               // persistence unit manager, optional
//        );
//    }
//}
//
