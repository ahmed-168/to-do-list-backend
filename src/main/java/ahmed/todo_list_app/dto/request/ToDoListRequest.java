package ahmed.todo_list_app.dto.request;

import constants.Priority;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

/**
 * @author Ahmed Subhani Shaik
 */

@Setter
@Getter
public class ToDoListRequest {

    private String taskName;

    private LocalDate dueDate;

    private Priority priority;

}
