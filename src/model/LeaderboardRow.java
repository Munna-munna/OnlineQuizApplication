package model;

public class LeaderboardRow {

    private String username;
    private int totalScore;
    private double avgPercentage;

    public LeaderboardRow() {}

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public int getTotalScore() {
        return totalScore;
    }

    public void setTotalScore(int totalScore) {
        this.totalScore = totalScore;
    }

    public double getAvgPercentage() {
        return avgPercentage;
    }

    public void setAvgPercentage(double avgPercentage) {
        this.avgPercentage = avgPercentage;
    }
}
