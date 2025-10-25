package Todo.list.controller;

import Todo.list.model.Activity;
import Todo.list.service.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class Controller {
    @Autowired
    private Service service;
    @GetMapping
    public List<Activity> getall(){
        return service.findAlltodo();
    }
    @PostMapping
    public Activity add(@RequestBody Activity activity){
        return service.addtodo(activity);
    }
    @PutMapping("/{id}")
    public Activity update(@PathVariable Long id,@RequestBody Activity activity){
        return service.updatetodo(id,activity);
    }
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        service.deletetodo(id);
    }
}
