package otus.steps;

import com.google.common.net.HttpHeaders;
import io.gatling.javaapi.http.HttpProtocolBuilder;
import otus.constants.Constants;

import static io.gatling.javaapi.http.HttpDsl.http;
import static otus.constants.Constants.BASE_URL;


public class Otus {

    public static final HttpProtocolBuilder httpProtocol =
            http
                    .baseUrl(BASE_URL)
                    .header("Authorization", "Bearer " + Constants.BEARER_TOKEN)
                    .contentTypeHeader("application/json")
                    .header(HttpHeaders.CONNECTION, "keep-alive")
                    .header(HttpHeaders.ACCEPT, "*/*")
                    .header(HttpHeaders.ACCEPT_ENCODING, "gzip, deflate, br")
                    .disableCaching()
                    .disableWarmUp()
                    .disableFollowRedirect();
}


