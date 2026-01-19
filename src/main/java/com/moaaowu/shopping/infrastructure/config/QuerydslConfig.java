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

    /**
     * 配置 SQL 模板（MySQL）
     */
    @Bean
    public SQLTemplates sqlTemplates() {
        return MySQLTemplates.builder()
                .printSchema()
                .quote()
                .build();
    }

    /**
     * 配置 QueryDSL 的連接提供者
     */
    @Bean
    public SpringConnectionProvider connectionProvider(DataSource dataSource) {
        return new SpringConnectionProvider(dataSource);
    }

    /**
     * 配置 SQLQueryFactory（用於執行查詢）
     */
    @Bean
    public SQLQueryFactory queryFactory(DataSource dataSource, SQLTemplates sqlTemplates) {
        com.querydsl.sql.Configuration configuration = new com.querydsl.sql.Configuration(sqlTemplates);
        configuration.setExceptionTranslator(new SpringExceptionTranslator());

        return new SQLQueryFactory(configuration, dataSource);
    }
}
