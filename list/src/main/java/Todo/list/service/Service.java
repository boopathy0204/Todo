package Todo.list.service;

import Todo.list.model.Activity;
import Todo.list.repository.TodoRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@org.springframework.stereotype.Service
public class Service {
    @Autowired
    private TodoRepository repo;
    public List<Activity> findAlltodo(){
        return repo.findAll();
    }
    public Activity addtodo(Activity activity){
        return repo.save(activity);
    }
    public void deletetodo(Long id){
        repo.deleteById(id);
    }
    public Activity updatetodo(Long id,Activity update){
        Activity activity = repo.findById(id).orElseThrow();
        activity.setTask(update.getTask());
        activity.setResult(update.isResult());
        return repo.save(activity);
    }
}
