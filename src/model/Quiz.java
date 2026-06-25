package model;

public class Quiz {

    private int quizId;
    private String title;
    private String topic;
    private String difficulty;

    public Quiz() {
    }

    public Quiz(String title, String topic, String difficulty) {
        this.title = title;
        this.topic = topic;
        this.difficulty = difficulty;
    }

    // Getters
    public int getQuizId() {
        return quizId;
    }

    public String getTitle() {
        return title;
    }

    public String getTopic() {
        return topic;
    }

    public String getDifficulty() {
        return difficulty;
    }

    // Setters
    public void setQuizId(int quizId) {
        this.quizId = quizId;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setTopic(String topic) {
        this.topic = topic;
    }

    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }

    // Used in JComboBox to display quiz names
    @Override
    public String toString() {
        return quizId + " - " + title;
    }
}