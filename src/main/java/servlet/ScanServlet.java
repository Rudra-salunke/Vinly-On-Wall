package servlet;

import DAO.AlbumDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Album;
import util.TokenValidator;
import util.WallState;

import java.io.IOException;
import java.util.Locale;

@WebServlet("/scan")
public class ScanServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        // TODO 1: read "token". If null or blank -> 404 and return.
        AlbumDAO albums = new AlbumDAO();
        String token = req.getParameter("token");
        if (token == null || token.isBlank()) {
            res.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }
        try {
            // TODO 2: trim + lowercase (Locale.ROOT), then TokenValidator.isValid.
            //         On failure -> 404 and return.
            token = token.trim().toLowerCase(Locale.ROOT);
            if (!TokenValidator.isValid(token)) {
                res.sendError(HttpServletResponse.SC_NOT_FOUND, "Not found");
                return;
            }
            // TODO 3: load the album with getAlbumByToken(token).
            //         If null -> 404 and return.
            Album album =albums.getAlbumByToken(token);
            if (album == null) {
                res.sendError(HttpServletResponse.SC_NOT_FOUND, "Not found");
                return;
            }

            res.setHeader("Cache-Control", "no-store");

            if(WallState.getInstance().isOnline()){
                WallState.getInstance().setPending(token);
                req.setAttribute("album", album);
                req.getRequestDispatcher("/scanned.jsp").forward(req,res);

            }else{
                res.sendRedirect("player?token=" + token);
            }

        } catch (Exception e) {
            res.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }
}