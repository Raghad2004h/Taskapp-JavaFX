package modle;

import java.time.LocalDate;

/**
 *
 * @author raghad haniya 220221528
 */
public class Task {

    private int id;
    private String title;
    private String status;
    private String user;
    private LocalDate date;

    public Task(int id, String title, String status, String user, LocalDate date) {
        this.id = id;
        this.title = title;
        this.status = status;
        this.user = user;
        this.date = date;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getStatus() {
        return status;
    }

    public String getUser() {
        return user;
    }

    public LocalDate getDate() {
        return date;
    }

    @Override
    public String toString() {
        return "Task{" + "id=" + id + ", title=" + title + ", status=" + status + ", user=" + user + ", date=" + date + '}';
    }

}
