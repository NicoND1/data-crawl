package net.maybemc.moogle;

import net.maybemc.meybee.api.future.Futures;
import net.maybemc.meybee.api.future.ReportingRunnable;

import java.util.concurrent.TimeUnit;

/**
 * @author Nico_ND1
 */
public class MoogleInstanceMeybee extends MoogleInstance {
    @Override
    public void registerTasks() {
        Futures.scheduledExecutor().scheduleAtFixedRate(new ReportingRunnable("Moogle Overflow", new MoogleOverflowRunnable(this)), 1L, 1L, TimeUnit.SECONDS);
    }
}
