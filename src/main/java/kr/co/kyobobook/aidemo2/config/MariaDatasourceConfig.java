package kr.co.kyobobook.aidemo2.config;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;

@Configuration
public class MariaDatasourceConfig {

    @Bean(name = "dkyoboDataSource")
    @ConfigurationProperties("spring.datasource.dkyobo")
    public DataSource dkyoboDataSource() {
        return DataSourceBuilder.create().build();
    }

    @Bean
    public JdbcTemplate dkyoboJdbcTemplate(
        @Qualifier("dkyoboDataSource") DataSource ds) {
        return new JdbcTemplate(ds);
    }
}
