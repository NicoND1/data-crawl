package net.maybemc.moogle.collector;

import net.maybemc.meybee.api.future.Futures;
import net.maybemc.meybee.api.future.ReportingRunnable;
import net.maybemc.moogle.MoogleObject;
import net.maybemc.moogle.generator.MoogleGenerator;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/**
 * @author Nico_ND1
 */
public class ScheduledMoogleCollector<MO extends MoogleObject> extends MoogleCollector<MO> {
    private final long initialDelay;
    private final long period;
    private final TimeUnit timeUnit;

    private ScheduledFuture<?> scheduledFuture;

    public ScheduledMoogleCollector(long initialDelay, long period, TimeUnit timeUnit, MoogleGenerator<MO> generator) {
        super(generator);
        this.initialDelay = initialDelay;
        this.period = period;
        this.timeUnit = timeUnit;
    }

    @Override
    public void start() {
        if (isRunning()) {
            throw new IllegalStateException("Collector is already running");
        }

        this.scheduledFuture = Futures.scheduledExecutor().scheduleAtFixedRate(new ReportingRunnable("Moogle Collector", this::collect), initialDelay, period, timeUnit);
    }

    @Override
    public boolean isRunning() {
        return scheduledFuture != null && !scheduledFuture.isDone() && !scheduledFuture.isCancelled();
    }

    @Override
    public void stop() {
        if (isRunning()) {
            scheduledFuture.cancel(true);
            scheduledFuture = null;
        }
    }
}
