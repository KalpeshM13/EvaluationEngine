package model;

public class Test {
    private int testId;
    private String title;
    private int durationMinutes;

    public Test(int testId, String title, int durationMinutes) {
        this.testId = testId;
        this.title = title;
        this.durationMinutes = durationMinutes;
    }

    public int getPackageId() { return testId; }
    public String getTitle() { return title; }
    public int getDurationMinutes() { return durationMinutes; }

    public void setPackageId(int testId) { this.testId = testId; }
    public void setTitle(String title) { this.title = title; }
    public void setDurationMinutes(int durationMinutes) { this.durationMinutes = durationMinutes; }
    
    @Override
    public String toString() {
        return title + " (" + durationMinutes + " mins)";
    }
}
