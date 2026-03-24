package or.edu.escuelaing.daniel.Controller;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class Proxy {
    private static final String USER_AGENT = "Mozilla/5.0";
    private static final String GET_URL = "http://ec2-98-93-230-159.compute-1.amazonaws.com:36000/compreflex";

    public static String proxy(String path) throws IOException {
        StringBuilder url = new StringBuilder();
        url.append(GET_URL).append("?comando=").append(path.trim());
        System.out.println(url.toString());

        URL obj = new URL(url.toString());
        HttpURLConnection con = (HttpURLConnection) obj.openConnection();
        con.setRequestMethod("GET");
        con.setRequestProperty("User-Agent", USER_AGENT);

        int responseCode = con.getResponseCode();
        System.out.println("GET Response Code :: " + responseCode);
        if (responseCode == HttpURLConnection.HTTP_OK) {
            BufferedReader in = new BufferedReader(new InputStreamReader(
                    con.getInputStream()));
            String inputLine;
            StringBuffer response = new StringBuffer();
            while ((inputLine = in.readLine()) != null) {
                response.append(inputLine);
            }
            in.close();

            return response.toString();
        } else {
            return "GET request not worked";
        }
    }
}
