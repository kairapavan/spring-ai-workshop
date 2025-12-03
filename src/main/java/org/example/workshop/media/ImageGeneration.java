package org.example.workshop.media;

import org.springframework.ai.image.ImageOptions;
import org.springframework.ai.image.ImagePrompt;
import org.springframework.ai.image.ImageResponse;
import org.springframework.ai.openai.OpenAiImageModel;
import org.springframework.ai.openai.OpenAiImageOptions;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/generate")
public class ImageGeneration {
    private final OpenAiImageModel imageModel;

    public ImageGeneration(OpenAiImageModel imageModel) {
        this.imageModel = imageModel;
    }

    @GetMapping("/text-to-image")
    public ResponseEntity<Map<String, String>> generateImage(@RequestParam(defaultValue = "Generate a two panel image of " +
            "taking smurf who is not happy and locked inside on-prem environment, and once moved to cloud he feels happy and joy. Image of smurf should be an exact look alike.") String prompt) {
        //public ResponseEntity<Map<String, String>> generateImage(@RequestParam(defaultValue = "A beautiful sunset over snow covered mountains") String prompt) {
        ImageOptions imageOptions = OpenAiImageOptions.builder()
                .model("dall-e-3")
                .width(1024)
                .height(1024)
                .quality("hd")
                .style("vivid") // natural
                .build();

        ImagePrompt imagePrompt = new ImagePrompt(prompt, imageOptions);
        ImageResponse imageResponse = imageModel.call(imagePrompt);
        String url = imageResponse.getResult().getOutput().getUrl();

        return ResponseEntity.ok(Map.of(
                "prompt", prompt,
                "imageUrl", url
        ));
    }
}
