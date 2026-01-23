import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.Assert;

import com.example.testit.model.Task;
import com.example.testit.model.User;
import com.example.testit.repository.TaskRepository;
import com.example.testit.repository.UserRepository;

@SpringBootTest
public class TaskRepositoryIT {

    @Autowired
    TaskRepository taskRepository;
    UserRepository userRepository;
    @Test
    public void testUser(){
        var user_test = new User();
        var manager_test = new User();
        var task_test = new Task();
        var task_delete = new Task();
        var requester_test = new User();
    
        user_test.setUsername("Adrien");
        user_test.setId(6);
        user_test.setManager(manager_test);
        user_test.setTasks(task_test);
        user_test = userRepository.save(user_test);

        manager_test.setUsername("Leon");
        requester_test.setUsername("Laurent");

        task_test.setTitle("titre");
        task_test.setDescription("description");
        task_test.setAssignedUser(user_test);
        task_test.setRequester(requester_test);
        task_test = taskRepository.save(task_test);

        task_delete.setId(11);
        task_delete.deleteTask(11);
        

        Assertion.assertThat(user_test.getId()).isEqualTo(6);
        Assertion.assertThat(user_test.getUsername()).isEqualTo("Adrien");
        Assertion.assertThat(user_test.getManager()).isEqualTo(manager_test);
        Assertion.assertThat(user_test.getTasks()).isEqualTo(task_test);


        Assertion.assertThat(task_test.getTitle()).isEqualTo("titre");
        Assertion.assertThat(task_test.getDescription()).isEqualTo("description");
        Assertion.assertThat(task_test.getAssignedUser()).isEqualTo(user_test);
        Assertion.assertThat(task_test.getRequester()).isEqualTo(requester_test);

        Assertion.assertThat(task_delete.getId()).isEqualTo(Null);
        
    }

}   
