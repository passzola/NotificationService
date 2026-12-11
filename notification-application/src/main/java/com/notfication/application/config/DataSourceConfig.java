package com.notfication.application.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;

import javax.sql.DataSource;

@Configuration
@PropertySource("classpath:datasoruce.properties")
public class DataSourceConfig {
    Logger log = LoggerFactory.getLogger(DataSourceConfig.class);
    private static final String DATA_PREFIX = "spring.datasource";
    private static final String DB_PASSWORD = "password";
    private static final String DB_USERNAME = "username";
    private static final String H2DB_DRIVER = "org.h2.Driver";
    private static final String H2_DATA_PREFIX = "db.h2.datasource";
    private static final String POSTGRES_DATA_PREFIX = "db.mysql.datasource";
    private static final String POSTGRES_DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String DB_URL = "url";
    
    private final Environment env;
    
    public DataSourceConfig(Environment env){
        this.env = env;
    }
    
    private DataSource getDataBase(String username, String password, String driver, String url){
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl(url);
        config.setUsername(username);
        config.setPassword(password);
        config.setDriverClassName(driver);
        return new HikariDataSource(config);
    }
    
    private String getMySqlProperty(String prop) {
        return env.getProperty(POSTGRES_DATA_PREFIX + prop);
    }
    
    private String getH2DBProperty(String prop) {
        return env.getProperty(H2_DATA_PREFIX + prop);
    }
    
    private String getProperty(String prop) {
        return env.getProperty(DATA_PREFIX + prop);
    }
    
    @Bean(name = "postgreDataSource")
    public DataSource postgreDataSource(){
        return getDataBase(
                getMySqlProperty(DB_USERNAME),
                getMySqlProperty(DB_PASSWORD),
                POSTGRES_DRIVER,
                getMySqlProperty(DB_URL)
        );
    }
    
    @Bean(name = "postgreDataSource")
    public DataSource h2PostgreDataSource(){
        log.info("Creating H2 datasource  (as Postgre, bean 'postgreDataSource') using org.h2.Driver for profiles DEFAULT");
        return getDataBase(
                getMySqlProperty(DB_USERNAME),
                getMySqlProperty(DB_PASSWORD),
                H2DB_DRIVER,
                getMySqlProperty(DB_URL)
        );
    }
}
