package a.b.c.servlet;

import java.io.IOException;

import a.b.c.model.UUIDModel;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class MainServlet extends HttpServlet{
@Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	UUIDModel.makeUUID(req);
	req.getRequestDispatcher("/WEB-INF/view/uuid.jsp").forward(req, resp);
	
}
}
