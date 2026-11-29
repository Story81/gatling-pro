package otus.steps;

import io.gatling.javaapi.http.HttpRequestActionBuilder;

import static io.gatling.javaapi.core.CoreDsl.StringBody;
import static io.gatling.javaapi.http.HttpDsl.http;
import static io.gatling.javaapi.http.HttpDsl.status;
import static otus.constants.Constants.BEARER_TOKEN;

public class ReceiveDataProduct {
    public static HttpRequestActionBuilder receiveDataOfProduct(String functionalPerimeter) {
        return http("GET_data_of_product_" + functionalPerimeter)
                .post("/pm-bff/v2/product-detail/descriptive-data")
//                .header("Authorization", "Bearer " + BEARER_TOKEN)
                .body(StringBody(
                        "{" +
                                "\"productAdeoReference\": " + "#{adeoId}" + ", " +
                                "\"channel\": \"" + "#{channelId}" + "\", " +
                                "\"functionalPerimeter\": \"" + functionalPerimeter + "\"" +
                                "}"
                ))
                .check(
                        status().is(200)
                );
    }
}
