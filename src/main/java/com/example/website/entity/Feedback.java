package com.example.website.entity;

public class Feedback {
    private String userAccount;
    private String managerAccount;
    private String feedback_content;
    private String feedback_respond;
    private int code;

    public String getUserAccount() {
        return userAccount;
    }

    public void setUserAccount(String userAccount) {
        this.userAccount = userAccount;
    }

    public String getManagerAccount() {
        return managerAccount;
    }

    public void setManagerAccount(String managerAccount) {
        this.managerAccount = managerAccount;
    }

    public String getFeedback_content() {
        return feedback_content;
    }

    public void setFeedback_content(String feedback_content) {
        this.feedback_content = feedback_content;
    }

    public String getFeedback_respond() {
        return feedback_respond;
    }

    public void setFeedback_respond(String feedback_respond) {
        this.feedback_respond = feedback_respond;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }
}
