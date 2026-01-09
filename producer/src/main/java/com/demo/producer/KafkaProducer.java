package com.demo.producer;

//* commenting out all the code cause by using spring cloud stream we don't need any broker related
//*code in our application files."new file named kafkaProducerStream" is the updated file without
//*any broker related code.
//
//import org.springframework.kafka.core.KafkaTemplate;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.web.bind.annotation.RestController;
//
//@RestController
//@RequestMapping("/api")
//public class KafkaProducer {
//
//    private final KafkaTemplate<String,RiderLocation> kafkaTemplate;
//
//    public KafkaProducer(KafkaTemplate<String,RiderLocation> kafkaTemplate) {
//        this.kafkaTemplate = kafkaTemplate;
//    }
//
//    @PostMapping("/send")
//    public String sendMessage(@RequestParam String message) {
//        RiderLocation location= new RiderLocation("rider123",26.41,45.71); //instance
//        kafkaTemplate.send("my-topic-new", location);
//        return "Message sent: " + location.getRiderId();
//    }
//}

