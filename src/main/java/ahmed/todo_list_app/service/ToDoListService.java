package ahmed.todo_list_app.service;

import ahmed.todo_list_app.dao.model.ToDoList;
import ahmed.todo_list_app.dto.request.ToDoListRequest;

import java.util.List;

/**
 * @author Ahmed Subhani Shaik
 */
public interface ToDoListService {

    void create(ToDoListRequest toDoListRequest);

    List<ToDoList> getAll();

    void delete(Long toDoListId);

}
