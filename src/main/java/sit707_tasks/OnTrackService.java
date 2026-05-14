package sit707_tasks;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OnTrackService {

    private Map<String, TaskSubmission> submissions;

    public OnTrackService() {
        submissions = new HashMap<String, TaskSubmission>();
    }

    public boolean submitTask(String studentId, String taskId, String content) {
        validateText(studentId, "Student ID");
        validateText(taskId, "Task ID");
        validateText(content, "Submission content");

        if (submissions.containsKey(taskId)) {
            throw new IllegalArgumentException("Task already submitted");
        }

        TaskSubmission task = new TaskSubmission(studentId, taskId, content);
        submissions.put(taskId, task);
        return true;
    }

    public TaskSubmission viewTask(String taskId) {
        validateText(taskId, "Task ID");

        TaskSubmission task = submissions.get(taskId);

        if (task == null) {
            throw new IllegalArgumentException("Task not found");
        }

        return task;
    }

    public List<TaskSubmission> getStudentInbox(String studentId) {
        validateText(studentId, "Student ID");

        List<TaskSubmission> inbox = new ArrayList<TaskSubmission>();

        for (TaskSubmission task : submissions.values()) {
            if (task.getStudentId().equals(studentId)) {
                inbox.add(task);
            }
        }

        return inbox;
    }

    public boolean addTutorFeedback(String taskId, String feedback, TaskStatus newStatus) {
        validateText(taskId, "Task ID");
        validateText(feedback, "Feedback");

        if (newStatus == null) {
            throw new IllegalArgumentException("Status cannot be null");
        }

        TaskSubmission task = viewTask(taskId);
        task.addFeedback(feedback);
        task.setStatus(newStatus);

        return true;
    }

    public boolean updateTaskStatus(String taskId, TaskStatus status) {
        validateText(taskId, "Task ID");

        if (status == null) {
            throw new IllegalArgumentException("Status cannot be null");
        }

        TaskSubmission task = viewTask(taskId);
        task.setStatus(status);

        return true;
    }

    public int getTotalSubmissionCount() {
        return submissions.size();
    }

    private void validateText(String value, String fieldName) {
        if (value == null || value.trim().length() == 0) {
            throw new IllegalArgumentException(fieldName + " cannot be empty");
        }
    }
}