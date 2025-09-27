package com.example.demo.adapters.consumers;

import com.example.demo.dtos.Mail;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

@Component
public class MailConsumer {

    @Value("${spring.mail.friendly.name}")
    private String friendlyName;

    @Value("${spring.mail.username}")
    private String mailFrom;

    private final JavaMailSender mailSender;

    public MailConsumer(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendEmail(Mail dto) throws MessagingException {
        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, false, "utf-8");
        helper.setFrom(String.format("%s <%s>", friendlyName, mailFrom));
        helper.setTo(dto.mailTo());
        helper.setSubject(dto.subject());
        helper.setText(dto.text(), true);
        mailSender.send(message);
    }

    @RabbitListener(queues = "${broker.queue.email.name}")
    public void activationQueueListenner(@Payload Mail dto) throws MessagingException {
        try {
            sendEmail(dto);
        } catch (MessagingException exception) {
            System.out.println(exception.getMessage());
        }
    }

}