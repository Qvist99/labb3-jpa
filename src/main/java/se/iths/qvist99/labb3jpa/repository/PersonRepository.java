package se.iths.qvist99.labb3jpa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import se.iths.qvist99.labb3jpa.entity.Person;

import java.util.Optional;

public interface PersonRepository extends JpaRepository<Person, Integer> {
    @Query("""
                    SELECT p FROM Person p
                    LEFT JOIN FETCH p.tasks
                    WHERE p.personId = :personId
            """)
    Optional<Person> findByIdWithTasks(@Param("personId") Integer id);
}
