package com.kd;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TaskServiceTest {

    @Test
    void addTask_addTaskToList(){
        TaskService service=new TaskService();
        service.addTask("Study");

        assertEquals(1,service.getAllTasks().size());

    }

    @Test
    void addTask_emptyTitle_throwsException(){
        TaskService service=new TaskService();
        assertThrows(IllegalArgumentException.class, () -> service.addTask(""));

    }

    @Test
    void addTask_spacestitle_throwsException(){
        TaskService service=new TaskService();
        assertThrows(IllegalArgumentException.class, () -> service.addTask(" "));
    }

    @Test
    void markDone_validId_returnsTrue(){
        TaskService service=new TaskService();
        Task t=service.addTask("Study");
        boolean result=service.markDone(t.getId());
        assertTrue(result);
        assertEquals(Status.DONE,t.getStatus());

    }

    @Test
    void markDone_InvalId_returnFalse(){
        TaskService service=new TaskService();
        Task t=service.addTask("Study");
        boolean result=service.markDone(99);

        assertFalse(result);
        assertEquals(Status.TODO,t.getStatus());


    }

    @Test
    void deleteTask_ValidId_returnsTrueAndRemoveTask(){
        TaskService service=new TaskService();
        Task t= service.addTask("Study");

        boolean result=service.deleteTask(t.getId());
        assertTrue(result);
        assertEquals(0, service.getAllTasks().size());
    }




    @Test
    void deleteTask_InValidId_returnsTrueAndRemoveTaskAndGetAll(){
        TaskService service=new TaskService();
      service.addTask("Study");

        boolean result=service.deleteTask(99);
        assertFalse(result);
        assertEquals(1, service.getAllTasks().size());
    }

    @Test
    void getAllTasks_modifyingReturnedList_doesNotAffectService(){
        TaskService service=new TaskService();
        service.addTask("Study");
        service.getAllTasks().clear();

        assertEquals(1,service.getAllTasks().size());

    }

}
