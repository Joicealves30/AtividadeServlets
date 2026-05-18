package servlets;

import java.io.IOException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/status")
public class StatusServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String code = req.getParameter("code");

        if ("200".equals(code)) {
            resp.setStatus(HttpServletResponse.SC_OK);
            resp.getWriter().println("200 OK - Resposta normal");
        } else if ("404".equals(code)) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Página não encontrada");
        } else if ("500".equals(code)) {
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Erro interno");
        } else {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Código inválido");
        }
    }
}
