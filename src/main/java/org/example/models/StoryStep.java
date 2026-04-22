package org.example.models;

public class StoryStep {
    private int id;
    private String storyText;
    private String optionText1;
    private int optionText1Id;
    private String optionText2;
    private int optionText2Id;

    public StoryStep(int id, String storyText, String optionText1, int optionText1Id, String optionText2, int optionText2Id) {
        this.id = id;
        this.storyText = storyText;
        this.optionText1 = optionText1;
        this.optionText1Id = optionText1Id;
        this.optionText2 = optionText2;
        this.optionText2Id = optionText2Id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getStoryText() {
        return storyText;
    }

    public void setStoryText(String storyText) {
        this.storyText = storyText;
    }

    public String getOptionText1() {
        return optionText1;
    }

    public void setOptionText1(String optionText1) {
        this.optionText1 = optionText1;
    }

    public int getOptionText1Id() {
        return optionText1Id;
    }

    public void setOptionText1Id(int optionText1Id) {
        this.optionText1Id = optionText1Id;
    }

    public String getOptionText2() {
        return optionText2;
    }

    public void setOptionText2(String optionText2) {
        this.optionText2 = optionText2;
    }

    public int getOptionText2Id() {
        return optionText2Id;
    }

    public void setOptionText2Id(int optionText2Id) {
        this.optionText2Id = optionText2Id;
    }
}
