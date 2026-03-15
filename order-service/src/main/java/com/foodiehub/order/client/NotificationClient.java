package com.foodiehub.order.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@FeignClient(name = "notification-service")
public interface NotificationClient {
	@PostMapping("/notifications/send")
	Map<String, String> sendNotification(@RequestBody Map<String, Object> payload);
}
