package se.iths.qvist99.labb3jpa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import se.iths.qvist99.labb3jpa.entity.Task;

public interface TaskRepository extends JpaRepository<Task, Integer> {
}
