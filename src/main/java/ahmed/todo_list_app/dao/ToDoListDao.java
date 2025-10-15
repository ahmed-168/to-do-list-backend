package ahmed.todo_list_app.dao;

import ahmed.todo_list_app.dao.model.ToDoList;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * @author Ahmed Subhani Shaik
 */
public interface ToDoListDao extends JpaRepository<ToDoList, Long> {

    List<ToDoList> findAllByOrderByCreatedAtDesc();

}
