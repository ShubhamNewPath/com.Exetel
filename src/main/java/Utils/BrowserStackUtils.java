package Utils;

import org.json.JSONObject;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;

public class BrowserStackUtils {

    /**
     * Uploads an APK to BrowserStack and returns the bs:// URL.
     *
     * @param username BrowserStack username
     * @param accessKey BrowserStack access key
     * @param filePath  Local path of the APK
     * @return The bs://<app-id> URL
     * @throws IOException if the file is missing or upload fails
     */
    public static String uploadApp(String username, String accessKey, String filePath) throws IOException {
        String uploadUrl = "https://api-cloud.browserstack.com/app-automate/upload";
        File apkFile = new File(filePath);

        if (!apkFile.exists()) {
            throw new FileNotFoundException("APK not found at: " + filePath);
        }

        String boundary = "----WebKitFormBoundary" + System.currentTimeMillis();
        HttpURLConnection connection = (HttpURLConnection) new URL(uploadUrl).openConnection();
        connection.setDoOutput(true);
        connection.setRequestMethod("POST");

        String auth = username + ":" + accessKey;
        String encodedAuth = java.util.Base64.getEncoder().encodeToString(auth.getBytes());
        connection.setRequestProperty("Authorization", "Basic " + encodedAuth);
        connection.setRequestProperty("Content-Type", "multipart/form-data; boundary=" + boundary);

        try (DataOutputStream out = new DataOutputStream(connection.getOutputStream())) {
            out.writeBytes("--" + boundary + "\r\n");
            out.writeBytes("Content-Disposition: form-data; name=\"file\"; filename=\"" + apkFile.getName() + "\"\r\n");
            out.writeBytes("Content-Type: application/octet-stream\r\n\r\n");

            try (FileInputStream fis = new FileInputStream(apkFile)) {
                byte[] buffer = new byte[4096];
                int bytesRead;
                while ((bytesRead = fis.read(buffer)) != -1) {
                    out.write(buffer, 0, bytesRead);
                }
            }

            out.writeBytes("\r\n--" + boundary + "--\r\n");
        }

        BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
        StringBuilder response = new StringBuilder();
        String line;
        while ((line = in.readLine()) != null) {
            response.append(line);
        }
        in.close();

        JSONObject json = new JSONObject(response.toString());
        return json.getString("app_url"); // returns bs://<app-id>
    }
}
