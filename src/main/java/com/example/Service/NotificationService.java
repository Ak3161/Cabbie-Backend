package com.example.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.Entity.Notification;
import com.example.Repository.NotificationRepository;

@Service
public class NotificationService {

	private final NotificationRepository notificationRepository;

	public NotificationService(NotificationRepository notificationRepository) {
		this.notificationRepository = notificationRepository;
	}

	public Notification saveNotification(Notification notification) {
		return notificationRepository.save(notification);
	}

	public Notification getNotificationById(int id) {
		return notificationRepository.findById(id).orElse(null);
	}

	public List<Notification> getNotificationsByUserId(int userId) {
		return notificationRepository.findByUserId(userId);
	}

	public boolean deleteNotificationById(int id) {
		if (!notificationRepository.existsById(id)) {
			return false;
		}
		notificationRepository.deleteById(id);
		return true;
	}
}
