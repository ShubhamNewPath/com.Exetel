package Utils;

import java.io.BufferedReader;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Base64;

public class BrowserStackLogDownloader {

    public static void downloadLogs(String username, String accessKey,
                                    String sessionId, String type, String fileName) throws Exception {

        // 1. Get session details
        String sessionUrl = "https://api.browserstack.com/app-automate/sessions/" + sessionId + ".json";
        String json = get(sessionUrl, username, accessKey);

        // 2. Extract correct log URL
        String logUrl = extractLogUrl(json, type);
        if (logUrl == null) {
            System.out.println("❌ No " + type + " logs found for session: " + sessionId);
            return;
        }

        // 3. Download and save locally
        saveFile(logUrl, fileName, username, accessKey);
    }

    private static String get(String urlStr, String username, String accessKey) throws Exception {
        URL url = new URL(urlStr);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        String auth = username + ":" + accessKey;
        String encodedAuth = Base64.getEncoder().encodeToString(auth.getBytes());
        conn.setRequestProperty("Authorization", "Basic " + encodedAuth);

        BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        StringBuilder response = new StringBuilder();
        String line;
        while ((line = in.readLine()) != null) response.append(line);
        in.close();
        return response.toString();
    }

    private static void saveFile(String fileUrl, String fileName,
                                 String username, String accessKey) throws Exception {
        URL url = new URL(fileUrl);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        String auth = username + ":" + accessKey;
        String encodedAuth = Base64.getEncoder().encodeToString(auth.getBytes());
        conn.setRequestProperty("Authorization", "Basic " + encodedAuth);

        try (InputStream in = conn.getInputStream();
             FileOutputStream out = new FileOutputStream(fileName)) {
            byte[] buffer = new byte[1024];
            int len;
            while ((len = in.read(buffer)) != -1) out.write(buffer, 0, len);
        }
    }

    private static String extractLogUrl(String json, String type) {
        return switch (type) {
            case "appium" ->
                    json.contains("appium_logs_url") ? json.split("\"appium_logs_url\":\"")[1].split("\"")[0] : null;
            case "device" ->
                    json.contains("device_logs_url") ? json.split("\"device_logs_url\":\"")[1].split("\"")[0] : null;
            case "network" ->
                    json.contains("network_logs_url") ? json.split("\"network_logs_url\":\"")[1].split("\"")[0] : null;
            default -> null;
        };
    }
}

