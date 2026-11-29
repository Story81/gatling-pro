package otus.steps;

import io.gatling.javaapi.http.HttpRequestActionBuilder;

import static io.gatling.javaapi.core.CoreDsl.ElFileBody;
import static io.gatling.javaapi.core.CoreDsl.jsonPath;
import static io.gatling.javaapi.http.HttpDsl.http;
import static io.gatling.javaapi.http.HttpDsl.status;

public class OpenListAllProducts {

    public static HttpRequestActionBuilder openListAllProducts() {
        return http("02_POST_openListAllProducts")
                .post("/pm-bff/v1/search/products")
                .header("Source", "Pimento frontend")
                .body(ElFileBody("bodies/searchProducts.json"))
                .check(
                        status().is(200),
                        jsonPath("$.elements[0].adeoId").saveAs("adeoId")
                );
    }
}
