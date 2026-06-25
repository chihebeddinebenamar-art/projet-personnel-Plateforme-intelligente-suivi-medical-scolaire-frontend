package tn.educanet.evenement.parent;

import java.time.Instant;
import java.time.ZoneId;
import java.util.List;

import tn.educanet.evenement.model.ParentNotificationDto;

/**
 * Marque-page de lecture des notifications parent (session HTTP).
 */
public final class ParentNotificationReadTracker {

	public static final String SESSION_LAST_SEEN_AT = "parentPortalNotifLastSeenAt";

	private ParentNotificationReadTracker() {
	}

	public static int countUnread(List<ParentNotificationDto> notifications, Instant lastSeenAt) {
		if (notifications == null || notifications.isEmpty()) {
			return 0;
		}
		if (lastSeenAt == null) {
			return notifications.size();
		}
		ZoneId z = ZoneId.systemDefault();
		int c = 0;
		for (ParentNotificationDto n : notifications) {
			if (n.getCreatedAt() == null) {
				continue;
			}
			Instant t = n.getCreatedAt().atZone(z).toInstant();
			if (t.isAfter(lastSeenAt)) {
				c++;
			}
		}
		return c;
	}
}
