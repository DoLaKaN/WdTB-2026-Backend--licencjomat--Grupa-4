package pl.wsb.licencjomat.notification.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.licencjomat.notification.entity.Notification;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
}
