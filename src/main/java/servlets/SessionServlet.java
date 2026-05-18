package servlets;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/session")
public class SessionServlet extends HttpServlet {
    
	private static final long serialVersionUID = 1L;

	@Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        Cookie[] cookies = req.getCookies();
        boolean found = false;

        if (cookies != null) {
            for (Cookie c : cookies) {
                if ("usuario".equals(c.getName())) {
                    out.println("<h2>Bem-vindo de volta, usuário " + c.getValue() + "</h2>");
                    found = true;
                }
            }
        }

        if (!found) {
            Cookie cookie = new Cookie("usuario", "X");
            cookie.setMaxAge(60 * 60 * 24); // 1 dia
            resp.addCookie(cookie);
            out.println("<h2>Cookie criado para usuário X</h2>");
        }
    }
}
