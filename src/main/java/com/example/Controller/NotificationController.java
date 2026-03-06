package com.example.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Entity.Notification;
import com.example.Service.NotificationService;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

	private final NotificationService notificationService;

	public NotificationController(NotificationService notificationService) {
		this.notificationService = notificationService;
	}

	// Send a Notification
	@PostMapping
	public ResponseEntity<Notification> sendNotification(@RequestBody Notification notification) {
		Notification saved = notificationService.saveNotification(notification);
		return ResponseEntity.status(HttpStatus.CREATED).body(saved);
	}

	// Get Notification by ID
	// BUG FIX: PathVariable name was "{id}" but method param was "notificationId" —
	// Spring could NOT bind the value; notificationId would always be 0.
	@GetMapping("/{notificationId}")
	public ResponseEntity<Notification> getNotificationById(@PathVariable int notificationId) {
		Notification notification = notificationService.getNotificationById(notificationId);
		if (notification == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		return ResponseEntity.ok(notification);
	}

	// Get All Notifications for a User
	@GetMapping("/user/{userId}")
	public ResponseEntity<List<Notification>> getNotificationsByUserId(@PathVariable int userId) {
		return ResponseEntity.ok(notificationService.getNotificationsByUserId(userId));
	}

	// Delete Notification
	// BUG FIX: Same PathVariable mismatch as GET endpoint.
	@DeleteMapping("/{notificationId}")
	public ResponseEntity<String> removeNotification(@PathVariable int notificationId) {
		boolean deleted = notificationService.deleteNotificationById(notificationId);
		if (!deleted) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Notification Not Found");
		}
		return ResponseEntity.ok("Notification Deleted Successfully");
	}
}
