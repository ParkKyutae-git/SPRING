package a.b.c.model;

import java.util.UUID;

import jakarta.servlet.http.HttpServletRequest;

public class UUIDModel {
	public static void makeUUID(HttpServletRequest req) {
		req.setAttribute("uuid", UUID.randomUUID().toString());
	}
}
