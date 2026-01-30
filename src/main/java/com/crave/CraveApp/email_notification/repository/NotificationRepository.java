package com.crave.CraveApp.email_notification.repository;

import com.crave.CraveApp.email_notification.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
}
