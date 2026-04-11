package model;

public class Question {
    private int qId;
    private int testId;
    private String questionText;
    private String optA;
    private String optB;
    private String optC;
    private String optD;
    private String correctOption;

    public Question(int qId, int testId, String questionText, String optA, String optB, String optC, String optD, String correctOption) {
        this.qId = qId;
        this.testId = testId;
        this.questionText = questionText;
        this.optA = optA;
        this.optB = optB;
        this.optC = optC;
        this.optD = optD;
        this.correctOption = correctOption;
    }

    public int getqId() { return qId; }
    public int getPackageId() { return testId; }
    public String getQuestionText() { return questionText; }
    public String getOptA() { return optA; }
    public String getOptB() { return optB; }
    public String getOptC() { return optC; }
    public String getOptD() { return optD; }
    public String getCorrectOption() { return correctOption; }

    public void setqId(int qId) { this.qId = qId; }
    public void setPackageId(int testId) { this.testId = testId; }
    public void setQuestionText(String questionText) { this.questionText = questionText; }
    public void setOptA(String optA) { this.optA = optA; }
    public void setOptB(String optB) { this.optB = optB; }
    public void setOptC(String optC) { this.optC = optC; }
    public void setOptD(String optD) { this.optD = optD; }
    public void setCorrectOption(String correctOption) { this.correctOption = correctOption; }
}
