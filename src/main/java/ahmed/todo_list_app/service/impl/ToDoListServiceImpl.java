package ahmed.todo_list_app.service.impl;

import ahmed.todo_list_app.dao.ToDoListDao;
import ahmed.todo_list_app.dao.model.ToDoList;
import ahmed.todo_list_app.dto.request.ToDoListRequest;
import ahmed.todo_list_app.service.ToDoListService;
import constants.Status;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author Ahmed Subhani Shaik
 */

@Service
@RequiredArgsConstructor
@Slf4j
public class ToDoListServiceImpl implements ToDoListService {

    private final ToDoListDao toDoListDao;

    @Override
    public void create(ToDoListRequest toDoListRequest) {
        ToDoList toDoList = ToDoList.builder()
                .dueDate(toDoListRequest.getDueDate())
                .priority(toDoListRequest.getPriority())
                .status(Status.PENDING)
                .taskName(toDoListRequest.getTaskName())
                .build();

        toDoListDao.save(toDoList);

    }

    @Override
    public List<ToDoList> getAll() {
        return toDoListDao.findAllByOrderByCreatedAtDesc();
    }

    @Override
    public void delete(Long toDoListId) {
        toDoListDao.deleteById(toDoListId);
    }
}
