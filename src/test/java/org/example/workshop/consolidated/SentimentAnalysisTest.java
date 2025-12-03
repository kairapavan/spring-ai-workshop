package org.example.workshop.consolidated;

import org.example.workshop.evals.ReviewService;
import org.example.workshop.evals.Sentiment;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
public class SentimentAnalysisTest {

    @Autowired
    ReviewService reviewService;

    @Test
    void testPositiveSentiment() {
        String positiveReview = "I absolutely love this product! It's fantastic, and I highly recommend it to everyone.";
        String result = reviewService.classifySentiment(positiveReview);
        Assertions.assertEquals(Sentiment.POSITIVE.label, result, "The sentiment should be classified as positive.");
    }

    @Test
    void testNegativeSentiment() {
        String negativeReview = "This is the worst experience I've ever had. The product is terrible and broke immediately.";
        String result = reviewService.classifySentiment(negativeReview);
        assertEquals(Sentiment.NEGATIVE.label, result, "The sentiment should be classified as NEGATIVE.");
    }

    @Test
    void testNeutralSentiment() {
        String neutralReview = "The product is okay. It does what it says but nothing more.";
        String result = reviewService.classifySentiment(neutralReview);
        assertEquals(Sentiment.NEUTRAL.label, result, "The sentiment should be classified as NEUTRAL.");
    }
}
