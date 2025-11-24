package kr.java.join.config;

import io.github.cdimascio.dotenv.Dotenv;
import org.apache.commons.dbcp2.BasicDataSource;
import org.apache.ibatis.logging.stdout.StdOutImpl;
import org.apache.ibatis.session.SqlSessionFactory;
import org.mybatis.spring.SqlSessionFactoryBean;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;

import javax.sql.DataSource;
import java.util.Properties;

@Configuration
@MapperScan("kr.java.join.model.mapper") // MapperInterface
public class MyBatisConfig {

    @Bean
    public DataSource dataSource() {
        System.out.println("데이터소스 & 커넥션 풀 시작");
        Dotenv dotenv = Dotenv.configure().ignoreIfMissing().load();
        BasicDataSource dataSource = new BasicDataSource();
        dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");
        dataSource.setUrl(dotenv.get("DB_URL"));
        dataSource.setUsername(dotenv.get("DB_USER"));
        dataSource.setPassword(dotenv.get("DB_PW"));

        // 커넥션 풀
        dataSource.setInitialSize(5);
        dataSource.setMaxTotal(20);
        System.out.println("데이터소스 & 커넥션 풀 완료");
        return dataSource;
    }

    // ** 주의사항 **
    /*
        1. .env에 보안정보 다 넣고 돌릴 것
        2. Spring JDBC 의존성으로 넣을 것
        3. ** mapper.xml, 인터페이스 등을 다 작업하고 나서 location 추가
    */
    @Bean
    public SqlSessionFactory sqlSessionFactory(DataSource dataSource) throws Exception {
        SqlSessionFactoryBean bean = new SqlSessionFactoryBean();
        bean.setDataSource(dataSource);

        // Query Logging 출력설정
        org.apache.ibatis.session.Configuration config = new org.apache.ibatis.session.Configuration();
        config.setLogImpl(StdOutImpl.class);   // 여기서 STDOUT 로깅 강제
        bean.setConfiguration(config);

        // Mapper XML
        bean.setMapperLocations(
                new PathMatchingResourcePatternResolver()
                        .getResources("classpath:mapper/*.xml")
        );

        return bean.getObject();
    }
}

