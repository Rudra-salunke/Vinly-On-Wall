package servlet;

import DAO.AlbumDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Album;
import model.Track;
import util.TokenValidator;

import java.io.IOException;
import java.util.List;
import java.util.Locale;

@WebServlet("/wall")
public class WallServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        AlbumDAO albums = new AlbumDAO();
        String token = req.getParameter("token");
        if (token == null || token.isBlank()) {
            res.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        try {
            token = token.trim().toLowerCase(Locale.ROOT);
            if (!TokenValidator.isValid(token)) {
                res.sendError(HttpServletResponse.SC_NOT_FOUND, "Not found");
                return;
            }

            Album album = albums.getAlbumByToken(token);
            if (album == null) {
                res.sendError(HttpServletResponse.SC_NOT_FOUND, "Not found");
                return;
            }
            List<Track> tracks = albums.getTracks(album.getId());
            req.setAttribute("album", album);
            req.setAttribute("tracks", tracks);
            req.setAttribute("token", token);

            req.setAttribute("wall", true);
            req.getRequestDispatcher("/index.jsp").forward(req, res);

        } catch (Exception e) {
            res.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }
}
