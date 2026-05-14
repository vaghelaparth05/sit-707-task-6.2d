package sit707_tasks;

import java.util.ArrayList;
import java.util.List;

public class TaskSubmission {

    private String studentId;
    private String taskId;
    private String content;
    private TaskStatus status;
    private List<String> feedbackMessages;

    public TaskSubmission(String studentId, String taskId, String content) {
        this.studentId = studentId;
        this.taskId = taskId;
        this.content = content;
        this.status = TaskStatus.SUBMITTED;
        this.feedbackMessages = new ArrayList<String>();
    }

    public String getStudentId() {
        return studentId;
    }

    public String getTaskId() {
        return taskId;
    }

    public String getContent() {
        return content;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public List<String> getFeedbackMessages() {
        return feedbackMessages;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    public void addFeedback(String feedback) {
        feedbackMessages.add(feedback);
    }
}