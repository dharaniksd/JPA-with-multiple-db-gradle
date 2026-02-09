package com.ksd.JPA_with_multiple_db_gradle.config;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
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
        basePackages = "com.ksd.JPA_with_multiple_db_gradle.mysql.repo",
        entityManagerFactoryRef = "mysqlEntityManager",
        transactionManagerRef = "mysqlTransactionManager"
)
public class MySQLConfig {

    @Bean
//    @ConfigurationProperties(prefix = "spring.datasource.mysql")
    public DataSource mysqlDataSource() {
        return DataSourceBuilder.create().build();
    }


//    @Bean(name = "mysqlEntityManager")
//    public LocalContainerEntityManagerFactoryBean mysqlEntityManager(EntityManagerFactoryBuilder builder) {
//        Map<String, Object> props = new HashMap<>();
//        props.put("hibernate.hbm2ddl.auto", "update");
//        props.put("hibernate.dialect", "org.hibernate.dialect.MySQL8Dialect");
//
//        return builder
//                .dataSource(mysqlDataSource())
//                .packages("com.ksd.JPA_with_multiple_db_gradle.mysql.entity") // your MySQL entity package
//                .persistenceUnit("mysql")
//                .properties(props)
//                .build();
//    }

//    @Bean(name = "mysqlEntityManager")
//    public LocalContainerEntityManagerFactoryBean mysqlEntityManager(@Qualifier("mysqlDataSource") DataSource mysqlDataSource) {
//        LocalContainerEntityManagerFactoryBean emf = new LocalContainerEntityManagerFactoryBean();
//        emf.setDataSource(mysqlDataSource);
//        emf.setPackagesToScan("com.ksd.JPA_with_multiple_db_gradle.mysql.entity"); // your entities
//        emf.setPersistenceUnitName("mysqlPU");
//        emf.setJpaVendorAdapter(new HibernateJpaVendorAdapter());
//
//        Map<String, Object> props = new HashMap<>();
//        props.put("hibernate.dialect", "org.hibernate.dialect.MySQL8Dialect");
//        props.put("hibernate.hbm2ddl.auto", "update");
//        emf.setJpaPropertyMap(props);
//
//        return emf;
//    }

    @Bean(name = "mysqlEntityManager")
    public LocalContainerEntityManagerFactoryBean mysqlEntityManager() {
        LocalContainerEntityManagerFactoryBean emf = new LocalContainerEntityManagerFactoryBean();

        // Create the datasource manually
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");
        dataSource.setUrl("jdbc:mysql://127.0.0.1:3307/mydb?useSSL=false&serverTimezone=UTC");
        dataSource.setUsername("dev");
        dataSource.setPassword("DevPassword123!");

        emf.setDataSource(dataSource);
        emf.setPackagesToScan("com.ksd.JPA_with_multiple_db_gradle.mysql.entity"); // MySQL entity package
        emf.setPersistenceUnitName("mysqlPU");
        emf.setJpaVendorAdapter(new HibernateJpaVendorAdapter());

        Map<String, Object> props = new HashMap<>();
        props.put("hibernate.hbm2ddl.auto", "update");
        props.put("hibernate.dialect", "org.hibernate.dialect.MySQL8Dialect");
        emf.setJpaPropertyMap(props);

        return emf;
    }

    @Bean
    @Qualifier("mysqlTransactionManager")
    public PlatformTransactionManager mysqlTransactionManager(
            @Qualifier("mysqlEntityManager") LocalContainerEntityManagerFactoryBean mysqlEntityManager) {
        return new JpaTransactionManager(mysqlEntityManager.getObject());
    }
}
