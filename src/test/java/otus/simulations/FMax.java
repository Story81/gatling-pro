package otus.simulations;

import io.gatling.javaapi.core.Simulation;
import otus.scenarios.CommonScenario;

import static io.gatling.javaapi.core.CoreDsl.incrementUsersPerSec;
import static otus.config.Config.LEVEL_DURATION;
import static otus.config.Config.RAMP_DURATION;
import static otus.config.Config.STEPS;
import static otus.config.Config.STEP_INCREMENT;
import static otus.config.Config.STEP_START;
import static otus.steps.Otus.httpProtocol;

public class FMax extends Simulation {

    {
        setUp(
                CommonScenario.apply()
                        .injectOpen(
                                incrementUsersPerSec(STEP_INCREMENT)
                                        .times(STEPS)
                                        .eachLevelLasting(LEVEL_DURATION)
                                        .startingFrom(STEP_START)
                                        .separatedByRampsLasting(RAMP_DURATION)
                        )
        ).protocols(httpProtocol)
                .maxDuration(LEVEL_DURATION * STEPS + RAMP_DURATION * STEPS + 60);
        ;
    }
}
