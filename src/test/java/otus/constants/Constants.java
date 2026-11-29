package otus.constants;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

public class Constants {

    public static final String BASE_URL = "https://pim-pimento-3888-os1c-vega-stage-01.apps.lmru.tech";
    public static final String CHANNEL = "5f72785c-f32e-474a-801d-9db6da6f294a";
    //    public static final String BEARER_TOKEN = "eyJhbGciOiJSUzI1NiIsInR5cCIgOiAiSldUIiwia2lkIiA6ICJXTVJxd3RyMG5XOUxrbWc3VzVZbW1hc3Utc21HWXg1MURzMC1sTUNRaDVNIn0.eyJleHAiOjE3OTU0NzQ2MzQsImlhdCI6MTc5NTQ0NTgzNCwianRpIjoib25ydHJvOmU4MTgwNDY0LTVhYTItZDVkNS0xMDBmLThiNTEwNmQ2YWJjYiIsImlzcyI6Imh0dHBzOi8vaW50ZXJuYWwtZW1wbG95ZWUtc3RhZ2UuYXV0aC5sbXJ1LnRlY2gvcmVhbG1zL2VtcGxveWVlIiwic3ViIjoiNjAxMzU1ODYiLCJ0eXAiOiJCZWFyZXIiLCJhenAiOiJwaW1lbnRvLXRlc3QiLCJzaWQiOiJEdjNCNlJNZVl5dFRKTy1TeXdhRy04WjgiLCJzY29wZSI6Im9wZW5pZCBwcm9maWxlLWFwaSIsInN0b3JlX2lkIjoiMCIsImZpcnN0bmFtZSI6ItCd0LDRgtCw0LvRjNGPINCi0LXRgdGCIiwiZnVsbF9uYW1lIjoi0J3QsNGC0LDQu9GM0Y8g0KLQtdGB0YIg0JfQsNCz0YDQtdGG0LrQsNGPIiwidXNlcl9kbiI6IkNOPdCd0LDRgtCw0LvRjNGPINCi0LXRgdGCINCX0LDQs9GA0LXRhtC60LDRjyxPVT1TZXJ2aWNlQWNjb3VudHMsT1U9UDA0NjYsT1U9UHJvZHVjdHMsT1U9TGVyb3kgTWVybGluIFZvc3RvayxEQz1ocSxEQz1ydSxEQz1jb3JwLERDPWxlcm95bWVybGluLERDPWNvbSIsInN1cm5hbWUiOiLQl9Cw0LPRgNC10YbQutCw0Y8iLCJkZXBhcnRtZW50X25hbWUiOiLQmtCw0YLQtdCz0L7RgNC40Y8g0KHRgtGA0L7QudC60LAiLCJuYW1lIjoiNjAxMzU1ODYiLCJzdG9yZV9uYW1lIjoi0KbQtdC90YLRgNCw0LvRjNC90YvQuSDQvtGE0LjRgSIsInByZWZlcnJlZF91c2VybmFtZSI6IjYwMTM1NTg2IiwiZGlzcGxheU5hbWVQcmludGFibGUiOiJOYXRhbHlhIFRlc3QgWmFncmV0c2theWEiLCJ0aXRsZSI6ItGA0YPQutC-0LLQvtC00LjRgtC10LvRjCDQv9C-INGN0YTRhNC10LrRgtC40LLQvdC-0YHRgtC4INCx0LjQt9C90LXRgdCwINC-0YLQtNC10LvQsCJ9.swL1k59Xu4J4bUfI0PBZZC0lkcsg9EkdymHXh6xgpLRdqVlv3kvmxiGPmUV-zRyoiVCJ4qVNBmXHIwE2uXrKBq5wOiejwiMygOaUPcFoThbTwYv6MU0mJFke62j_wK79enSJNubtdluHgik4gIZNZWbJ-IRRVokkb81HkpiZxCtjKp8Rm4cTmhflicsezbW1UssYMRDM9oFEPIuKG7cirDwPst9uZScAKh-p3Jk4BmDCFMPxtVaOoiTsCyTh8_YJDlNWa8aatY3RCNhMaMqFAO0mrdhPt9-7mMKQw-SCF1cP8UG6YQ0X1ksx8ScAvi9PbRqWfcpZ4YL_9N9PurXB5Q";
    public static String BEARER_TOKEN;

    static {
        try {
            BEARER_TOKEN = fetchAccessToken();
            System.out.println("DEBUG: token = " + BEARER_TOKEN.substring(0, 50) + "...");
        } catch (Exception e) {
            throw new RuntimeException("Не удалось получить токен", e);
        }
    }

    public static String fetchAccessToken() throws Exception {
        String body = "client_id=pimento-test" +
                "&client_secret=imydMf9ADUF7ZyHbmXj4HyEOTFdCQ6Tt" +
                "&grant_type=password" +
                "&username=60135586" +
                "&password=" + URLEncoder.encode("olg1l8fX6pphf8sa8+Q{", StandardCharsets.UTF_8) +
                "&scope=profile-api";

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://internal-employee-stage.auth.lmru.tech/realms/employee/protocol/openid-connect/token"))
                .header("Content-Type", "application/x-www-form-urlencoded")
                .POST(HttpRequest.BodyPublishers.ofString(body))
                .build();

        HttpResponse<String> response = HttpClient.newHttpClient()
                .send(request, HttpResponse.BodyHandlers.ofString());

        // Простой парсинг без библиотек (или используйте Jackson/Gson)
        String json = response.body();
        int start = json.indexOf("\"access_token\":\"") + 16;
        int end = json.indexOf("\"", start);
        return json.substring(start, end);
    }

}


//mvn gatling:test -Dgatling.simulationClass=otus.simulations.Debug
//mvn gatling:test -Dgatling.simulationClass=otus.simulations.Stability

//mvn gatling:test -Dgatling.simulationClass=otus.simulations.FMax

