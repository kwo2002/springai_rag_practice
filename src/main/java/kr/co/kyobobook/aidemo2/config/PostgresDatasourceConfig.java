package kr.co.kyobobook.aidemo2.config;

import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.vectorstore.pgvector.PgVectorStore;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;

@Configuration
public class PostgresDatasourceConfig {
    @Primary
    @Bean
    @ConfigurationProperties(prefix = "spring.datasource")
    public DataSource postgresDatasource() {
        return DataSourceBuilder.create().build();
    }

    @Bean
    public JdbcTemplate postgresJdbcTemplate(
        @Qualifier("postgresDatasource") DataSource ds) {
        return new JdbcTemplate(ds);
    }

    @Bean
    public PgVectorStore vectorStore(@Qualifier("postgresJdbcTemplate") JdbcTemplate postgresJdbcTemplate, EmbeddingModel embeddingModel) {
        return PgVectorStore.builder(postgresJdbcTemplate, embeddingModel).initializeSchema(true).build();
    }
}
