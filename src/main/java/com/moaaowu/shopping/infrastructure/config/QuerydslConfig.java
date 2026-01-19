package com.moaaowu.shopping.infrastructure.config;

import com.querydsl.sql.MySQLTemplates;
import com.querydsl.sql.SQLQueryFactory;
import com.querydsl.sql.SQLTemplates;
import com.querydsl.sql.spring.SpringConnectionProvider;
import com.querydsl.sql.spring.SpringExceptionTranslator;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

/**
 * QueryDSL SQL 配置類
 */
@Configuration
public class QuerydslConfig {

    @Bean
    public SQLTemplates sqlTemplates() {
        return MySQLTemplates.builder()
                .quote()
                .build();
    }

    @Bean
    public SpringConnectionProvider connectionProvider(DataSource dataSource) {
        return new SpringConnectionProvider(dataSource);
    }
    
    @Bean
    public SQLQueryFactory queryFactory(DataSource dataSource, SQLTemplates sqlTemplates) {
        com.querydsl.sql.Configuration configuration = new com.querydsl.sql.Configuration(sqlTemplates);
        configuration.setExceptionTranslator(new SpringExceptionTranslator());

        return new SQLQueryFactory(configuration, dataSource);
    }
}
