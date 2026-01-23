package org.hotea.proiectjava.trekit.Services;

import javafx.scene.web.WebView;
import org.hotea.proiectjava.trekit.Models.Location;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

public class GeocodingService {

    private final WebView mapView;

    private static final String NOMINATIM_URL =
            "https://nominatim.openstreetmap.org/search?format=json&q=";

    public GeocodingService(WebView mapView) {
        this.mapView = mapView;
    }

    public Location geocode(String location) {
        try {
            String encoded = URLEncoder.encode(location, StandardCharsets.UTF_8);
            String urlStr = NOMINATIM_URL + encoded + "&limit=1";

            URL url = new URL(urlStr);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestProperty("User-Agent", "Trekit/1.0 (contact: your-email@example.com)");

            BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream(), StandardCharsets.UTF_8));
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) response.append(line);
            reader.close();

            String json = response.toString();

            if (json.startsWith("[") && json.length() > 2) {
                int latIndex = json.indexOf("\"lat\":\"") + 7;
                int latEnd = json.indexOf("\"", latIndex);
                String lat = json.substring(latIndex, latEnd);

                int lonIndex = json.indexOf("\"lon\":\"") + 7;
                int lonEnd = json.indexOf("\"", lonIndex);
                String lon = json.substring(lonIndex, lonEnd);

                int nameIndex = json.indexOf("\"display_name\":\"") + 16;
                int nameEnd = json.indexOf("\"", nameIndex);
                String name = json.substring(nameIndex, nameEnd);

                // Ideal: păstrează numele în Location (adaugi câmp label)
                Location loc = new Location(Double.parseDouble(lat), Double.parseDouble(lon));
                loc.setName(name);
                loc.setRadius(3000);   // regiune default
                return loc;
            }

            return new Location(0, 0);

        } catch (Exception e) {
            e.printStackTrace();
            return new Location(0, 0);
        }
    }

    public void showLocationOnMap(Location result) {
        double lat = result.getLatitude();
        double lon = result.getLongitude();

        String label = result.getName() != null ? result.getName() : "Location";
        label = escapeForJsString(label);

        double radius = result.getRadius() > 0 ? result.getRadius() : 3000;

        String html = String.format("""
            <!DOCTYPE html>
            <html>
            <head>
                <meta charset="utf-8"/>
                <link rel="stylesheet" href="https://unpkg.com/leaflet@1.9.4/dist/leaflet.css"/>
                <script src="https://unpkg.com/leaflet@1.9.4/dist/leaflet.js"></script>
            </head>
            <body style="margin:0;padding:0;">
                <div id="map" style="width:100%%;height:100vh;"></div>
                <script>
                    var map = L.map('map').setView([%f, %f], 11);
                    L.tileLayer('https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png', { maxZoom: 19 }).addTo(map);

                    var marker = L.marker([%f, %f]).addTo(map)
                        .bindPopup('<b>%s</b>').openPopup();

                    var circle = L.circle([%f, %f], {
                        radius: %f,
                        fillOpacity: 0.15
                    }).addTo(map);

                    map.fitBounds(circle.getBounds(), {padding: [20, 20]});
                </script>
            </body>
            </html>
            """,
                lat, lon,
                lat, lon, label,
                lat, lon, radius
        );

        mapView.getEngine().loadContent(html);
    }

    private static String escapeForJsString(String s) {
        // minim ca să nu-ți strice popup-ul dacă apare ' sau \ sau newline
        return s.replace("\\", "\\\\")
                .replace("'", "\\'")
                .replace("\n", " ")
                .replace("\r", " ");
    }
}
