package com.taskforge.backend;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class TaskTest {

    // Object creation tests
    @Test
    public void shouldCreateTaskWithValidArguments() {
        // Test case for task creation
        Task task = new Task("Test Task", TaskPriority.MEDIUM);
        assertNotNull(task.getId());
        assertEquals("Test Task", task.getName());
        assertEquals(TaskStatus.TODO, task.getStatus());
        assertEquals(TaskPriority.MEDIUM, task.getPriority());
        assertTrue(task.getComments().isEmpty());
        assertTrue(task.getAssignedUsers().isEmpty());
    }

    @Test
    void shouldGenerateUniqueIds() {
        // Arrange
        Task task1 = new Task("Task 1", TaskPriority.LOW);
        Task task2 = new Task("Task 2", TaskPriority.HIGH);

        // Assert
        assertNotEquals(task1.getId(), task2.getId());
    }

    @Test
    void shouldThrowExceptionWhenNameIsTooShort() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Task("Test", TaskPriority.HIGH));
    }

    @Test
    void shouldThrowExceptionWhenNameIsNull() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Task(null, TaskPriority.HIGH));
    }

    @Test
    void shouldThrowExceptionWhenPriorityIsNull() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Task("Test Task", null));
    }

    // test equals and hashcode methods
    @Test
    void testEqualsCode() {
        Task task1 = new Task("Task 1", TaskPriority.LOW);
        Task task2 = new Task("Task 1", TaskPriority.LOW);
        Task task3 = new Task("Task 2", TaskPriority.HIGH);

        // Test equality
        assertTrue(task1.equals(task1)); // same object
        assertFalse(task1.equals(null)); // null object
        assertFalse(task1.equals("Some String")); // different class
        assertFalse(task1.equals(task2)); // different objects with same name and priority
        assertFalse(task1.equals(task3)); // different objects with different name and priority

    }

    @Test
    void testHashCode() {
        Task task1 = new Task("Task 1", TaskPriority.LOW);
        Task task2 = new Task("Task 1", TaskPriority.LOW);

        // Test hashCode
        assertEquals(task1.hashCode(), task1.hashCode()); // same object
    }

    // comment management methods
    @Test
    void shouldAddComment() {
        User user1 = new User("Clair", "claire@example.com", Role.DEVELOPER);
        Task task = new Task("Test Task", TaskPriority.MEDIUM);
        Comment comment = new Comment("Test Comment", user1);
        task.addComment(comment);
        assertEquals(1, task.getComments().size());
        assertEquals(comment, task.getComments().get(0));
    }

    @Test
    void shouldThrowExceptionWhenCommentIsNull() {
        Task task = new Task("Test Task", TaskPriority.MEDIUM);
        assertThrows(
                IllegalArgumentException.class,
                () -> task.addComment(null));
    }

    @Test
    void shouldRemoveComment() {
        User user1 = new User("Clair", "claire@example.com", Role.DEVELOPER);
        Task task = new Task("Test Task", TaskPriority.MEDIUM);
        Comment comment = new Comment("Test Comment", user1);
        task.addComment(comment);
        task.removeComment(comment);
        assertEquals(0, task.getComments().size());
    }

    @Test
    void shouldReturnUnmodifiableListOfComments() {
        User user1 = new User("Clair", "claire@example.com", Role.DEVELOPER);
        Task task = new Task("Test Task", TaskPriority.MEDIUM);
        Comment comment = new Comment("Test Comment", user1);
        task.addComment(comment);
    assertThrows(
        UnsupportedOperationException.class,
        () -> task.getComments().clear()
    );
    }
// test user management methods
    @Test
    void shouldAssignUser() {
        User user1 = new User("Clair", "claire@example.com", Role.DEVELOPER);
        Task task = new Task("Test Task", TaskPriority.MEDIUM);
        task.assignUser(user1);
        assertEquals(1, task.getAssignedUsers().size());
    }


    @Test
    void shouldUnassignUser() {
        User user1 = new User("Clair", "claire@example.com", Role.DEVELOPER);
        Task task = new Task("Test Task", TaskPriority.MEDIUM);
        task.assignUser(user1);
        task.unassignUser(user1);
        assertEquals(0, task.getAssignedUsers().size());
    }


    @Test
    void shouldReturnUnmodifiableListOfUsers() {
        User user1 = new User("Clair", "claire@example.com", Role.DEVELOPER);
        Task task = new Task("Test Task", TaskPriority.MEDIUM);
        task.assignUser(user1);
        assertThrows(
            UnsupportedOperationException.class,
            () -> task.getAssignedUsers().clear()
        );
    }

    // test status management methods
    // test markInProgress method

    @Test
    void shouldMarkTaskAsInProgress() {
        Task task = new Task("Test Task", TaskPriority.MEDIUM);
        task.markInProgress();
        assertEquals(TaskStatus.IN_PROGRESS, task.getStatus());
    }

    @Test
    void shouldthrowExceptionWhenTaskIsNotTodo() {
        Task task = new Task("Test Task", TaskPriority.MEDIUM);
        task.markInProgress();
        assertThrows(
                IllegalStateException.class,
                () -> task.markInProgress());
    }

    // test markDone method
    @Test
    void shouldMarkTaskAsDone() {
        Task task = new Task("Test Task", TaskPriority.MEDIUM);
        task.markInProgress();
        task.markDone();
        assertEquals(TaskStatus.DONE, task.getStatus());
    }

    @Test
    void shouldthrowExceptionWhenStatusIsNotInProgress() {
        Task task = new Task("Test Task", TaskPriority.MEDIUM);
        assertThrows(
                IllegalStateException.class,
                () -> task.markDone());

    }

    // test markCancelled method

    @Test
    void shouldMarkTaskAsCancelled() {
        Task task = new Task("Test Task", TaskPriority.MEDIUM);
        task.markCancelled();
        assertEquals(TaskStatus.CANCELLED, task.getStatus());
    }

    @Test
    void shouldthrowExceptionWhenTaskIsDone() {
        Task task = new Task("Test Task", TaskPriority.MEDIUM);
        task.markInProgress();
        task.markDone();
        assertThrows(
                IllegalStateException.class,
                () -> task.markCancelled());

    }

    @Test
    void shouldthrowExceptionWhenTaskIsCancelled() {
        Task task = new Task("Test Task", TaskPriority.MEDIUM);
        task.markCancelled();
        assertThrows(
                IllegalStateException.class,
                () -> task.markCancelled());

    }

}
