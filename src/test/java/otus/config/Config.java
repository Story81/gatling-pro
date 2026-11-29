package otus.config;

public final class Config {

    private void Config() {
    }

    // ---------- Профиль нагрузки ----------

    // ---------- Профиль: Step Load Test (FMax) ----------

    public static final double STEP_START = 2.0;
    public static final double STEP_INCREMENT = 2.0;
    public static final int STEPS = 5;    // 5 cтупеней
    public static final int LEVEL_DURATION = 300;   // 5 минут на ступень
    public static final int RAMP_DURATION = 30;    // 30 секунд ramp


    // ---------- Профиль: Stability ----------
    // Целевой HTTP RPS
    public static final double TARGET_HTTP_RPS = 25.0;
    // Количество HTTP-запросов в одной итерации сценария
    public static final int REQUESTS_PER_ITERATION = 5;
    public static final double STABILITY_RPS = TARGET_HTTP_RPS / REQUESTS_PER_ITERATION;
    public static final int STABILITY_DURATION =1800;
    public static final int MAX_TEST_DURATION = RAMP_DURATION + STABILITY_DURATION + 60;
}
