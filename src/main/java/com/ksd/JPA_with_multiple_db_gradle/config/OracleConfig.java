package com.ksd.JPA_with_multiple_db_gradle.config;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
//import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.PlatformTransactionManager;


import javax.sql.DataSource;
import java.util.HashMap;
import java.util.Map;

@Configuration
@EnableJpaRepositories(
        basePackages = "com.ksd.JPA_with_multiple_db_gradle.oracle.repo",
        entityManagerFactoryRef = "oracleEntityManager",
        transactionManagerRef = "oracleTransactionManager"
)
public class OracleConfig {

    @Bean
//    @ConfigurationProperties(prefix = "spring.datasource.oracle")
    public DataSource oracleDataSource() {
        return DataSourceBuilder.create().build();
    }

//    @Bean
//    @Qualifier("oracleEntityManager")
//    public LocalContainerEntityManagerFactoryBean oracleEntityManager(EntityManagerFactoryBuilder builder) {
//        Map<String, Object> props = new HashMap<>();
//        props.put("hibernate.hbm2ddl.auto", "update");
//        props.put("hibernate.dialect", "org.hibernate.dialect.Oracle12cDialect");
//        return builder
//                .dataSource(oracleDataSource())
//                .packages("com.ksd.JPA_with_multiple_db_gradle.oracle.entity")
//                .persistenceUnit("oracle")
//                .properties(props)
//                .build();
//    }

    @Bean(name = "oracleEntityManager")
    public LocalContainerEntityManagerFactoryBean oracleEntityManager() {
        LocalContainerEntityManagerFactoryBean emf = new LocalContainerEntityManagerFactoryBean();

        // Create the datasource manually
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        dataSource.setDriverClassName("oracle.jdbc.OracleDriver");
        dataSource.setUrl("jdbc:oracle:thin:@127.0.0.1:1521/XEPDB1");
        dataSource.setUsername("SPRINGUSER");
        dataSource.setPassword("SpringPass123!");

        emf.setDataSource(dataSource);
        emf.setPackagesToScan("com.ksd.JPA_with_multiple_db_gradle.oracle.entity"); // MySQL entity package
        emf.setPersistenceUnitName("oraclePU");
        emf.setJpaVendorAdapter(new HibernateJpaVendorAdapter());

        Map<String, Object> props = new HashMap<>();
        props.put("hibernate.hbm2ddl.auto", "update");
        props.put("hibernate.dialect", "org.hibernate.dialect.OracleDialect");
        emf.setJpaPropertyMap(props);

        return emf;
    }


    @Bean
    @Qualifier("oracleTransactionManager")
    public PlatformTransactionManager oracleTransactionManager(
            @Qualifier("oracleEntityManager") LocalContainerEntityManagerFactoryBean oracleEntityManager) {
        return new JpaTransactionManager(oracleEntityManager.getObject());
    }
}

