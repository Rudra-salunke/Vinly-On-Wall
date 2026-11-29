package util;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.EnumMap;
import java.util.Locale;
import java.util.Map;

public class QrGenerator {

    // ===== EDIT THESE =====
    // The laptop's fixed IP (DHCP reservation). No trailing slash.
    private static final String BASE_URL   = "http://10.239.221.125:8080/vinly-on-wall";
    // Outside the project, so the images (which contain tokens) never reach Git.
    private static final String OUT_FOLDER = "C:\\vinyl-media\\qr";
    private static final int    SIZE_PX    = 1000;

    public static void main(String[] args) throws Exception {
        Path outDir = Paths.get(OUT_FOLDER);
        Files.createDirectories(outDir);

        Map<EncodeHintType, Object> hints = new EnumMap<>(EncodeHintType.class);
        hints.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.M);
        hints.put(EncodeHintType.MARGIN, 4);
        hints.put(EncodeHintType.CHARACTER_SET, "UTF-8");

        QRCodeWriter writer = new QRCodeWriter();
        int count = 0;

        String sql = "SELECT id, title, token FROM albums ORDER BY id";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String title = rs.getString("title");
                String token = rs.getString("token");

                if (token == null || token.isBlank()) {
                    System.out.println("SKIPPED album " + id + " (" + title + "): no token");
                    continue;
                }

                String url = BASE_URL + "/scan?token=" + token;
                BitMatrix matrix = writer.encode(url, BarcodeFormat.QR_CODE, SIZE_PX, SIZE_PX, hints);

                Path file = outDir.resolve(id + "-" + slug(title) + ".png");
                MatrixToImageWriter.writeToPath(matrix, "PNG", file);

                System.out.println("QR written for \"" + title + "\": " + file);
                count++;
            }
        }
        System.out.println("Done. " + count + " QR code(s) in " + OUT_FOLDER);
    }

    // "Dark Side of the Moon" -> "dark-side-of-the-moon"
    private static String slug(String title) {
        String s = title == null ? "album" : title.toLowerCase(Locale.ROOT)
                .replaceAll("[^a-z0-9]+", "-")
                .replaceAll("^-+|-+$", "");
        return s.isEmpty() ? "album" : s;
    }
}
