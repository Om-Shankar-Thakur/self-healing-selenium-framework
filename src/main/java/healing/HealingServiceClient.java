package healing;

import okhttp3.*;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class HealingServiceClient {

    private static final String HEAL_URL = "http://127.0.0.1:8000/heal";
    private static final OkHttpClient client = new OkHttpClient();
    private static final ObjectMapper mapper = new ObjectMapper();

    public static String requestHealing(String dom, String locatorValue) {

        try {
            Map<String, String> requestBody = new HashMap<>();
            requestBody.put("dom", dom);
            requestBody.put("locator_value", locatorValue);

            String json = mapper.writeValueAsString(requestBody);

            Request request = new Request.Builder()
                    .url(HEAL_URL)
                    .post(RequestBody.create(
                            json,
                            MediaType.parse("application/json")
                    ))
                    .build();

            Response response = client.newCall(request).execute();

            if (!response.isSuccessful()) {
                return null;
            }

            Map<String, String> responseMap =
                    mapper.readValue(response.body().string(), Map.class);

            return responseMap.get("new_locator");

        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
