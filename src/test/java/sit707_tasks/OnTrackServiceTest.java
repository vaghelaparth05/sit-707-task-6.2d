package sit707_tasks;

import static org.junit.Assert.*;

import java.util.List;

import org.junit.Test;

public class OnTrackServiceTest {

    @Test
    public void testSubmitTaskWithValidDetails() {
        System.out.println("\nRunning testSubmitTaskWithValidDetails");

        OnTrackService service = new OnTrackService();

        boolean result = service.submitTask("s123", "task1", "My first submission");

        System.out.println("Submitted task for student: s123");
        System.out.println("Task ID: task1");
        System.out.println("Total submissions: " + service.getTotalSubmissionCount());

        assertTrue(result);
        assertEquals(1, service.getTotalSubmissionCount());

        System.out.println("Result: Passed");
    }

    @Test
    public void testViewSubmittedTask() {
        System.out.println("\nRunning testViewSubmittedTask");

        OnTrackService service = new OnTrackService();

        service.submitTask("s123", "task1", "My submitted work");
        TaskSubmission task = service.viewTask("task1");

        System.out.println("Student ID: " + task.getStudentId());
        System.out.println("Task ID: " + task.getTaskId());
        System.out.println("Content: " + task.getContent());
        System.out.println("Status: " + task.getStatus());

        assertEquals("s123", task.getStudentId());
        assertEquals("task1", task.getTaskId());
        assertEquals("My submitted work", task.getContent());
        assertEquals(TaskStatus.SUBMITTED, task.getStatus());

        System.out.println("Result: Passed");
    }

    @Test
    public void testStudentInboxReturnsOnlyStudentTasks() {
        System.out.println("\nRunning testStudentInboxReturnsOnlyStudentTasks");

        OnTrackService service = new OnTrackService();

        service.submitTask("s123", "task1", "Submission 1");
        service.submitTask("s123", "task2", "Submission 2");
        service.submitTask("s999", "task3", "Other student submission");

        List<TaskSubmission> inbox = service.getStudentInbox("s123");

        System.out.println("Student ID searched: s123");
        System.out.println("Inbox task count: " + inbox.size());

        for (TaskSubmission task : inbox) {
            System.out.println("Task found: " + task.getTaskId() + " - " + task.getContent());
        }

        assertEquals(2, inbox.size());

        System.out.println("Result: Passed");
    }

    @Test
    public void testAddTutorFeedbackUpdatesTask() {
        System.out.println("\nRunning testAddTutorFeedbackUpdatesTask");

        OnTrackService service = new OnTrackService();

        service.submitTask("s123", "task1", "Submission");
        boolean result = service.addTutorFeedback("task1", "Good work", TaskStatus.COMPLETED);

        TaskSubmission task = service.viewTask("task1");

        System.out.println("Feedback added: " + task.getFeedbackMessages().get(0));
        System.out.println("Updated status: " + task.getStatus());

        assertTrue(result);
        assertEquals(1, task.getFeedbackMessages().size());
        assertEquals("Good work", task.getFeedbackMessages().get(0));
        assertEquals(TaskStatus.COMPLETED, task.getStatus());

        System.out.println("Result: Passed");
    }

    @Test
    public void testUpdateTaskStatus() {
        System.out.println("\nRunning testUpdateTaskStatus");

        OnTrackService service = new OnTrackService();

        service.submitTask("s123", "task1", "Submission");
        service.updateTaskStatus("task1", TaskStatus.NEEDS_RESUBMISSION);

        TaskSubmission task = service.viewTask("task1");

        System.out.println("Task ID: " + task.getTaskId());
        System.out.println("Updated status: " + task.getStatus());

        assertEquals(TaskStatus.NEEDS_RESUBMISSION, task.getStatus());

        System.out.println("Result: Passed");
    }

    @Test
    public void testBoundaryWithLongFeedbackMessage() {
        System.out.println("\nRunning testBoundaryWithLongFeedbackMessage");

        OnTrackService service = new OnTrackService();

        service.submitTask("s123", "task1", "Submission");

        String longFeedback = "This is a detailed feedback message that explains the strengths and weaknesses of the submitted task in more detail.";

        service.addTutorFeedback("task1", longFeedback, TaskStatus.REVIEWED);

        TaskSubmission task = service.viewTask("task1");

        System.out.println("Long feedback message: " + task.getFeedbackMessages().get(0));
        System.out.println("Feedback length: " + task.getFeedbackMessages().get(0).length());
        System.out.println("Updated status: " + task.getStatus());

        assertEquals(longFeedback, task.getFeedbackMessages().get(0));
        assertEquals(TaskStatus.REVIEWED, task.getStatus());

        System.out.println("Result: Passed");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testSubmitTaskWithEmptyStudentIdThrowsError() {
        System.out.println("\nRunning testSubmitTaskWithEmptyStudentIdThrowsError");

        OnTrackService service = new OnTrackService();

        System.out.println("Trying to submit task with empty student ID");
        service.submitTask("", "task1", "Submission");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testSubmitTaskWithEmptyTaskIdThrowsError() {
        System.out.println("\nRunning testSubmitTaskWithEmptyTaskIdThrowsError");

        OnTrackService service = new OnTrackService();

        System.out.println("Trying to submit task with empty task ID");
        service.submitTask("s123", "", "Submission");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testSubmitTaskWithEmptyContentThrowsError() {
        System.out.println("\nRunning testSubmitTaskWithEmptyContentThrowsError");

        OnTrackService service = new OnTrackService();

        System.out.println("Trying to submit task with empty content");
        service.submitTask("s123", "task1", "");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testDuplicateTaskIdThrowsError() {
        System.out.println("\nRunning testDuplicateTaskIdThrowsError");

        OnTrackService service = new OnTrackService();

        service.submitTask("s123", "task1", "First submission");

        System.out.println("First task submitted");
        System.out.println("Trying to submit another task with same task ID");

        service.submitTask("s123", "task1", "Second submission");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testViewTaskThatDoesNotExistThrowsError() {
        System.out.println("\nRunning testViewTaskThatDoesNotExistThrowsError");

        OnTrackService service = new OnTrackService();

        System.out.println("Trying to view a missing task");
        service.viewTask("missingTask");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAddFeedbackToMissingTaskThrowsError() {
        System.out.println("\nRunning testAddFeedbackToMissingTaskThrowsError");

        OnTrackService service = new OnTrackService();

        System.out.println("Trying to add feedback to a missing task");
        service.addTutorFeedback("missingTask", "Feedback", TaskStatus.REVIEWED);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAddEmptyFeedbackThrowsError() {
        System.out.println("\nRunning testAddEmptyFeedbackThrowsError");

        OnTrackService service = new OnTrackService();

        service.submitTask("s123", "task1", "Submission");

        System.out.println("Trying to add empty feedback");
        service.addTutorFeedback("task1", "", TaskStatus.REVIEWED);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testNullStatusThrowsError() {
        System.out.println("\nRunning testNullStatusThrowsError");

        OnTrackService service = new OnTrackService();

        service.submitTask("s123", "task1", "Submission");

        System.out.println("Trying to add feedback with null status");
        service.addTutorFeedback("task1", "Feedback", null);
    }

    @Test
    public void testInverseRelationshipBetweenFeedbackAndViewTask() {
        System.out.println("\nRunning testInverseRelationshipBetweenFeedbackAndViewTask");

        OnTrackService service = new OnTrackService();

        service.submitTask("s123", "task1", "Submission");
        service.addTutorFeedback("task1", "Please improve explanation", TaskStatus.NEEDS_RESUBMISSION);

        TaskSubmission task = service.viewTask("task1");

        System.out.println("Feedback after viewing task: " + task.getFeedbackMessages());
        System.out.println("Status after viewing task: " + task.getStatus());

        assertTrue(task.getFeedbackMessages().contains("Please improve explanation"));
        assertEquals(TaskStatus.NEEDS_RESUBMISSION, task.getStatus());

        System.out.println("Result: Passed");
    }

    @Test
    public void testCrossCheckTotalCountWithInboxCount() {
        System.out.println("\nRunning testCrossCheckTotalCountWithInboxCount");

        OnTrackService service = new OnTrackService();

        service.submitTask("s123", "task1", "Submission 1");
        service.submitTask("s123", "task2", "Submission 2");

        int totalCount = service.getTotalSubmissionCount();
        int inboxCount = service.getStudentInbox("s123").size();

        System.out.println("Total submission count: " + totalCount);
        System.out.println("Student inbox count: " + inboxCount);

        assertEquals(2, totalCount);
        assertEquals(totalCount, inboxCount);

        System.out.println("Result: Passed");
    }

    @Test
    public void testPerformanceWithManySubmissions() {
        System.out.println("\nRunning testPerformanceWithManySubmissions");

        OnTrackService service = new OnTrackService();

        long startTime = System.currentTimeMillis();

        for (int i = 1; i <= 1000; i++) {
            service.submitTask("s123", "task" + i, "Submission " + i);
        }

        long endTime = System.currentTimeMillis();
        long timeTaken = endTime - startTime;

        System.out.println("Total tasks submitted: " + service.getTotalSubmissionCount());
        System.out.println("Time taken: " + timeTaken + " ms");

        assertEquals(1000, service.getTotalSubmissionCount());
        assertTrue(timeTaken < 2000);

        System.out.println("Result: Passed");
    }
}