package com.foodiehub.notification.controller;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/notifications")
public class NotificationController {
	@PostMapping("/send")
	public Map<String, String> sendNotification(@RequestBody Map<String, Object> payload) {
		return Map.of("message", "Notification sent successfully", "details", payload.toString());
	}
}
