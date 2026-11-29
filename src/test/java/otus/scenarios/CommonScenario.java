package otus.scenarios;

import io.gatling.javaapi.core.ChainBuilder;
import io.gatling.javaapi.core.ScenarioBuilder;
import otus.constants.Constants;
import otus.steps.OpenListAllProducts;
import otus.steps.OpenStatisticDatePage;
import otus.steps.ReceiveDataProduct;

import static io.gatling.javaapi.core.CoreDsl.exec;
import static io.gatling.javaapi.core.CoreDsl.scenario;


public class CommonScenario {
    public static ScenarioBuilder apply() {
        return scn;
    }


    private static final ChainBuilder allSteps =
            exec(session -> session.set("channelId", Constants.CHANNEL))
                    .exec(session -> {
                        System.out.println("DEBUG Gatling: channelId = " + session.getString("channelId"));
                        return session;
                    })
                    .exec(OpenStatisticDatePage.openStatisticDatePage())
                    .exec(OpenListAllProducts.openListAllProducts())
                    .exec(ReceiveDataProduct.receiveDataOfProduct("DESCRIPTIVE"))
                    .exec(ReceiveDataProduct.receiveDataOfProduct("MARKETING"))
                    .exec(ReceiveDataProduct.receiveDataOfProduct("QUALITY"));

    //----------Scenarios-----------
    public static final ScenarioBuilder scn = scenario("Common scenario")
            .exitBlockOnFail().on(allSteps);


    public static final ScenarioBuilder infiniteScn = scenario("Stability scenario")
            .exitBlockOnFail().on(allSteps);

}


