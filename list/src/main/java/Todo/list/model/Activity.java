package Todo.list.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Activity {
    @Id
    @GeneratedValue
    private Long id;
    private String task;
    private boolean result=false;
}
