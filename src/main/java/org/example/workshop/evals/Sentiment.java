package org.example.workshop.evals;

public enum Sentiment {
    POSITIVE("POSITIVE"), NEGATIVE("NEGATIVE"), NEUTRAL("NEUTRAL");

    public final String label;

    Sentiment(String label) {
        this.label = label;
    }
}