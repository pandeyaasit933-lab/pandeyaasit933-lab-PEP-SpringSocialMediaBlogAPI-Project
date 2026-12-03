package com.example.service;

import com.example.entity.Message;
import com.example.repository.AccountRepository;
import com.example.repository.MessageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MessageService {

    private final MessageRepository messageRepository;
    private final AccountRepository accountRepository;

    @Autowired
    public MessageService(MessageRepository messageRepository, AccountRepository accountRepository) {
        this.messageRepository = messageRepository;
        this.accountRepository = accountRepository;
    }

    public Optional<Message> createMessage(Message message) {
        if (message == null
                || message.getMessageText() == null
                || message.getMessageText().isBlank()
                || message.getMessageText().length() > 255
                || message.getPostedBy() == null
                || !accountRepository.existsById(message.getPostedBy())) {
            return Optional.empty();
        }
        message.setMessageId(null);
        return Optional.of(messageRepository.save(message));
    }

    public List<Message> getAllMessages() {
        return messageRepository.findAll();
    }

    public Optional<Message> getMessageById(Integer messageId) {
        return messageRepository.findById(messageId);
    }

    public boolean deleteMessageById(Integer messageId) {
        if (messageRepository.existsById(messageId)) {
            messageRepository.deleteById(messageId);
            return true;
        }
        return false;
    }

    public boolean updateMessageText(Integer messageId, String newMessageText) {
        if (newMessageText == null || newMessageText.isBlank() || newMessageText.length() > 255) {
            return false;
        }
        Optional<Message> existingOpt = messageRepository.findById(messageId);
        if (existingOpt.isEmpty()) {
            return false;
        }
        Message existing = existingOpt.get();
        existing.setMessageText(newMessageText);
        messageRepository.save(existing);
        return true;
    }

    public List<Message> getMessagesByAccountId(Integer accountId) {
        return messageRepository.findByPostedBy(accountId);
    }
}