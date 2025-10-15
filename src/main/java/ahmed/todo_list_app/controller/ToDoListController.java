package ahmed.todo_list_app.controller;

import ahmed.todo_list_app.dao.model.ToDoList;
import ahmed.todo_list_app.dto.request.ToDoListRequest;
import ahmed.todo_list_app.service.ToDoListService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author Ahmed Subhani Shaik
 */

@RestController
@RequiredArgsConstructor
@RequestMapping("/toDoList")
@CrossOrigin
public class ToDoListController {

    private final ToDoListService toDoListService;

    @PostMapping
    public ResponseEntity<Void> create(@RequestBody ToDoListRequest toDoListRequest) {
        toDoListService.create(toDoListRequest);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<ToDoList>> getAll() {
        List<ToDoList> toDoLists = toDoListService.getAll();
        return new ResponseEntity<>(toDoLists, HttpStatus.OK);
    }

    @DeleteMapping("/{toDoListId}")
    public ResponseEntity<Void> delete(@PathVariable Long toDoListId) {
        toDoListService.delete(toDoListId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
