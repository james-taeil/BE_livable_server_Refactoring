package com.livable.server.support;

import com.livable.server.core.config.QueryDslConfig;
import com.livable.server.entity.Building;
import com.livable.server.review.repository.ReviewProjectionRepository;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.MySQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import javax.persistence.EntityManager;
import java.time.LocalTime;

import static org.assertj.core.api.Assertions.assertThat;

@Tag("mysql")
@DataJpaTest
@ActiveProfiles("test")
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Import({QueryDslConfig.class, ReviewProjectionRepository.class})
@Testcontainers
class MySqlPersistenceTest {

    // Match the MySQL version documented by the project, with default strict SQL modes.
    @Container
    static final MySQLContainer<?> MYSQL = new MySQLContainer<>("mysql:8.0.34")
            .withDatabaseName("livable_test")
            .withUsername("test")
            .withPassword("test");

    @DynamicPropertySource
    static void mysqlProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", MYSQL::getJdbcUrl);
        registry.add("spring.datasource.username", MYSQL::getUsername);
        registry.add("spring.datasource.password", MYSQL::getPassword);
        registry.add("spring.datasource.driver-class-name", MYSQL::getDriverClassName);
    }

    @Autowired
    EntityManager entityManager;

    @Autowired
    ReviewProjectionRepository reviewProjectionRepository;

    @Test
    void persistsEntityAndReadsAuditedDateWithMysqlFunction() {
        Building building = Building.builder()
                .hasCafeteria(false)
                .name("Test building")
                .address("Test address")
                .startTime(LocalTime.of(9, 0))
                .endTime(LocalTime.of(18, 0))
                .scale("1 floor")
                .longitude("127.0")
                .latitude("37.0")
                .representativeImageUrl("test.jpg")
                .parkingCostInformation("Free")
                .build();
        entityManager.persist(building);
        entityManager.flush();
        entityManager.clear();

        Building reloaded = entityManager.find(Building.class, building.getId());
        assertThat(reloaded.getName()).isEqualTo("Test building");
        assertThat(reloaded.getCreatedAt()).isNotNull();
        Object date = entityManager.createNativeQuery(
                        "select date_format(created_at, '%Y-%m-%d') from building where id = :id")
                .setParameter("id", building.getId())
                .getSingleResult();
        assertThat(date).isEqualTo(reloaded.getCreatedAt().toLocalDate().toString());
    }

    @Test
    void executesExistingCalendarQueryAgainstMysql() {
        assertThat(reviewProjectionRepository.findCalendarListByYearAndMonth("2026", "11"))
                .isEmpty();
    }
}
