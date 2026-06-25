package model;

public class UserReport {

    private String username;
    private int totalAttempts;
    private double avgPercentage;
    private double bestPercentage;
    private String lastAttempt;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public int getTotalAttempts() {
        return totalAttempts;
    }

    public void setTotalAttempts(int totalAttempts) {
        this.totalAttempts = totalAttempts;
    }

    public double getAvgPercentage() {
        return avgPercentage;
    }

    public void setAvgPercentage(double avgPercentage) {
        this.avgPercentage = avgPercentage;
    }

    public double getBestPercentage() {
        return bestPercentage;
    }

    public void setBestPercentage(double bestPercentage) {
        this.bestPercentage = bestPercentage;
    }

    public String getLastAttempt() {
        return lastAttempt;
    }

    public void setLastAttempt(String lastAttempt) {
        this.lastAttempt = lastAttempt;
    }
}