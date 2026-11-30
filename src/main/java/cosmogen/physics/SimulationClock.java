package cosmogen.physics;

public class SimulationClock {

    private static final float FIXED_TIMESTEP = 1.0f / 120.0f;
    private static final int MAX_STEPS = 120;

    private double accumulator = 0.0;
    private double simulationTime = 0.0;

    private float timeScale = 1.0f;
    private boolean paused = false;

    public void update(float deltaTime) {
        if (paused) return;

        accumulator += deltaTime * timeScale;

        accumulator = Math.min(
                accumulator,
                FIXED_TIMESTEP * MAX_STEPS
        );
    }

    public boolean hasNextStep() {
        return !paused && accumulator >= FIXED_TIMESTEP;
    }

    public void consumeStep() {
        accumulator -= FIXED_TIMESTEP;
        simulationTime += FIXED_TIMESTEP;
    }

    public float getFixedTimestep() {
        return FIXED_TIMESTEP;
    }

    public void setTimeScale(float timeScale) {
        this.timeScale = timeScale;
    }

    public float getTimeScale() {
        return timeScale;
    }

    public void togglePause() {
        paused = !paused;
    }

    public boolean isPaused() {
        return paused;
    }

    public double getSimulationTime() {
        return simulationTime;
    }

    public void reset() {
        accumulator = 0.0;
        simulationTime = 0.0;
        timeScale = 1.0f;
        paused = false;
    }
}