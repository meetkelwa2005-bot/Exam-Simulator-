
package spr.hib.soft;

public class Question {
    private int serialNo;
    private String techId;
    private String technology;
    private String question;
    private String choice1;
    private String choice2;
    private String choice3;
    private String choice4;
    private String correctChoice;

    public Question() {
    }

    public Question(String techId, String technology, String question, String choice1, String choice2, String choice3, String choice4, String correctChoice) {
       // this.serialNo = serialNo;
        this.techId = techId;
        this.technology = technology;
        this.question = question;
        this.choice1 = choice1;
        this.choice2 = choice2;
        this.choice3 = choice3;
        this.choice4 = choice4;
        this.correctChoice = correctChoice;
    }

    /**
     * @return the serialNo
     */
    public int getSerialNo() {
        return serialNo;
    }

    /**
     * @param serialNo the serialNo to set
     */
    public void setSerialNo(int serialNo) {
        this.serialNo = serialNo;
    }

    /**
     * @return the techId
     */
    public String getTechId() {
        return techId;
    }

    /**
     * @param techId the techId to set
     */
    public void setTechId(String techId) {
        this.techId = techId;
    }

    /**
     * @return the technology
     */
    public String getTechnology() {
        return technology;
    }

    /**
     * @param technology the technology to set
     */
    public void setTechnology(String technology) {
        this.technology = technology;
    }

    /**
     * @return the question
     */
    public String getQuestion() {
        return question;
    }

    /**
     * @param question the question to set
     */
    public void setQuestion(String question) {
        this.question = question;
    }

    /**
     * @return the choice1
     */
    public String getChoice1() {
        return choice1;
    }

    /**
     * @param choice1 the choice1 to set
     */
    public void setChoice1(String choice1) {
        this.choice1 = choice1;
    }

    /**
     * @return the choice2
     */
    public String getChoice2() {
        return choice2;
    }

    /**
     * @param choice2 the choice2 to set
     */
    public void setChoice2(String choice2) {
        this.choice2 = choice2;
    }

    /**
     * @return the choice3
     */
    public String getChoice3() {
        return choice3;
    }

    /**
     * @param choice3 the choice3 to set
     */
    public void setChoice3(String choice3) {
        this.choice3 = choice3;
    }

    /**
     * @return the choice4
     */
    public String getChoice4() {
        return choice4;
    }

    /**
     * @param choice4 the choice4 to set
     */
    public void setChoice4(String choice4) {
        this.choice4 = choice4;
    }

    /**
     * @return the correctChoice
     */
    public String getCorrectChoice() {
        return correctChoice;
    }

    /**
     * @param correctChoice the correctChoice to set
     */
    public void setCorrectChoice(String correctChoice) {
        this.correctChoice = correctChoice;
    }
    
}
