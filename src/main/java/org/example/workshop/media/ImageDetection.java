package org.example.workshop.media;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.util.MimeTypeUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/detect")
public class ImageDetection {

    private final ChatClient chatClient;

    @Value("classpath:/images/sample-image.jpeg")
    Resource sampleImage;

    @Value("classpath:/images/handwritten-note.jpeg")
    Resource handwrittenImage;

    @Value("classpath:/images/sample-claim-image-in-pdf.jpeg")
    Resource samplePdf;

    public ImageDetection(@Qualifier("openAiChatClient") ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @GetMapping("/image-to-text")
    public String imageToText() {
        return chatClient.prompt()
                .user( u -> {
                    u.text("Can you please describe what you see in the following image?");
                    u.media(MimeTypeUtils.IMAGE_JPEG, sampleImage);
                })
                .call()
                .content();
    }

    @GetMapping("/handwritten-to-text")
    public String handwrittenToText() {
        return chatClient.prompt()
                .user( u -> {
                    u.text("Can you please convert this handwritten note to text?");
                    u.media(MimeTypeUtils.IMAGE_JPEG, handwrittenImage);
                })
                .system("This is a handwritten note")
                .call()
                .content();
    }

    @GetMapping("/pdf-to-text")
    public String pdfToText() {
        return chatClient.prompt()
                .user( u -> {
                    u.text("Can you please answer following questions" +
                            "1. Describe what you see in the following image? " +
                            //"2. Is this claim for an auto accident checked, Yes or No?" +
                            "2. Is this field 'b.AUTO ACCIDENT?' checkbox crossed? if so which is the closest text next to the crossed checkbox?. Tell me how are you choosing this value and on what basis?" +
                            "3. Is this field 'a.Employment?' checkbox crossed? if so which is the closest text next to the crossed checkbox?" +
                            "4. What is the relation of John Doe with other insured's name");
                    u.media(MimeTypeUtils.IMAGE_JPEG, samplePdf);
                })
                .system("Think and reevaluate before you answer. The information related to the kind of form is on the heading which is on top of the page." +
                        "Information related to 'auto accident' has two checkboxes, one with 'yes' and the other one is 'no'. " +
                        "The checkbox is in the left side of each text value either 'yes' or 'no'. Checkbox will have 'X' mark if selected." +
                        "You always get auto accident value wrong. Think again before answering.")
                .call()
                .content();
    }

}
