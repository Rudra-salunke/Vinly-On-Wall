package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import util.TokenValidator;
import util.WallState;

import java.io.IOException;
import java.util.Locale;

@WebServlet("/wall/poll")
public class WallPollServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        // TODO 1: read the "token" parameter (the wall's own token).
        //         If it is null or blank, send the same 404 as WallServlet and return.
        String wallToken = req.getParameter("token");
        if (wallToken == null || wallToken.isBlank()) {
            res.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }


        // TODO 2: trim + lowercase it (Locale.ROOT), then check TokenValidator.isValid(...).
        //         On failure, send 404 and return. Wrap in try/catch like WallServlet.
        wallToken = wallToken.trim().toLowerCase(Locale.ROOT);
        if (!TokenValidator.isValid(wallToken)) {
            res.sendError(HttpServletResponse.SC_NOT_FOUND, "Not found");
            return;
        }
        // TODO 3: tell the server the wall is online
        WallState.getInstance().markPolled();

        // TODO 4: take the pending scan (null if nothing is waiting)
        String pending = WallState.getInstance().takePending();
        // TODO 5: response headers
        res.setContentType("application/json");
        res.setCharacterEncoding("UTF-8");
        res.setHeader("Cache-Control", "no-store");

        // TODO 6: write the JSON
        String json = (pending == null)
                ? "{\"token\":null}"
                : "{\"token\":\"" + pending + "\"}";

        res.getWriter().write(json);
    }
}