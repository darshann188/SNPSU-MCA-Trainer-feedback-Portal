package com.snpsu.MCA_Trainer_Feedback.model;

public class Feedback {

    private String trainerName;
    private String submittedBy;

    private int topics;
    private int concepts;
    private int interaction;
    private int delivery;

    private float overallRating;

    public Feedback() {
    }

    public Feedback(int topics, int concepts, int interaction,
                    int delivery, String trainerName,
                    String submittedBy) {

        this.topics = topics;
        this.concepts = concepts;
        this.interaction = interaction;
        this.delivery = delivery;
        this.trainerName = trainerName;
        this.submittedBy = submittedBy;

        calculateOverallRating();
    }

    private void calculateOverallRating() {
        this.overallRating =
                (topics + concepts + interaction + delivery) / 4.0f;
    }

    public String getTrainerName() {
        return trainerName;
    }

    public void setTrainerName(String trainerName) {
        this.trainerName = trainerName;
    }

    public String getSubmittedBy() {
        return submittedBy;
    }

    public void setSubmittedBy(String submittedBy) {
        this.submittedBy = submittedBy;
    }

    public int getTopics() {
        return topics;
    }

    public void setTopics(int topics) {
        this.topics = topics;
        calculateOverallRating();
    }

    public int getConcepts() {
        return concepts;
    }

    public void setConcepts(int concepts) {
        this.concepts = concepts;
        calculateOverallRating();
    }

    public int getInteraction() {
        return interaction;
    }

    public void setInteraction(int interaction) {
        this.interaction = interaction;
        calculateOverallRating();
    }

    public int getDelivery() {
        return delivery;
    }

    public void setDelivery(int delivery) {
        this.delivery = delivery;
        calculateOverallRating();
    }

    public float getOverallRating() {
        return overallRating;
    }
}