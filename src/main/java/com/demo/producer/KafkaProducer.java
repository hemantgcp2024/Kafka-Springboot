package com.demo.producer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class KafkaProducer {



    private final KafkaTemplate<String ,RiderLocation> kafkaTemplate;
    //private final KafkaTemplate<String ,String> kafkaTemplate;

    public KafkaProducer(KafkaTemplate<String,RiderLocation> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @PostMapping("/send")
    public String sendMessage(@RequestParam String message)
    {
        RiderLocation location =new RiderLocation("UerRider999",29.32,77.34);
        kafkaTemplate.send("Hemant-topic", location);
       // kafkaTemplate.send("my-topic", message);
        //System.out.println("Message test sent:"+message);
        System.out.println("Message sent:"+location.getRiderId());
        return "Message sent: "+location.getRiderId();

    }

}
