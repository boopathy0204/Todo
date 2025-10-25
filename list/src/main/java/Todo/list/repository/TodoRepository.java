package Todo.list.repository;

import Todo.list.model.Activity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TodoRepository extends JpaRepository<Activity,Long> {
}
