package tn.educanet.evenement.config;

import java.time.Instant;
import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import tn.educanet.evenement.model.ParentNotificationDto;
import tn.educanet.evenement.parent.ParentNotificationReadTracker;
import tn.educanet.evenement.service.PlateformeApiService;

@ControllerAdvice
public class ParentPortalModelAdvice {

	private final ParentPortalProperties parentPortalProperties;
	private final PlateformeApiService plateformeApiService;

	public ParentPortalModelAdvice(ParentPortalProperties parentPortalProperties,
			PlateformeApiService plateformeApiService) {
		this.parentPortalProperties = parentPortalProperties;
		this.plateformeApiService = plateformeApiService;
	}

	@ModelAttribute
	public void addParentPortalGlobals(Model model, HttpServletRequest request, HttpSession session,
			Authentication authentication) {
		String uri = request.getRequestURI();
		String ctx = request.getContextPath() == null ? "" : request.getContextPath();
		String prefix = ctx + "/parent";
		if (uri == null || !uri.startsWith(prefix)) {
			return;
		}
		model.addAttribute("parentSchoolName", parentPortalProperties.getSchoolName());
		model.addAttribute("parentLogoUrl", parentPortalProperties.getLogoUrl());

		int unread = 0;
		if (authentication != null && authentication.isAuthenticated()
				&& StringUtils.hasText(authentication.getName())) {
			String phone = authentication.getName().replaceAll("\\s+", "").trim();
			List<ParentNotificationDto> list = plateformeApiService.listParentNotifications(phone);
			Instant lastSeen = (Instant) session.getAttribute(ParentNotificationReadTracker.SESSION_LAST_SEEN_AT);
			unread = ParentNotificationReadTracker.countUnread(list, lastSeen);
		}
		if (isParentNotificationsListPage(uri, ctx)) {
			model.addAttribute("parentNotificationUnreadCount", 0);
		} else {
			model.addAttribute("parentNotificationUnreadCount", unread);
		}
	}

	private static boolean isParentNotificationsListPage(String uri, String ctx) {
		String p = ctx + "/parent/notifications";
		return uri.equals(p) || uri.startsWith(p + "?");
	}
}
