package net.maybemc.moogle;

import net.maybemc.moogle.service.MoogleService;
import net.maybemc.moogle.service.MoogleServiceOverflow;

/**
 * @author Nico_ND1
 */
public class MoogleOverflowRunnable implements Runnable {
    private final Moogle moogle;

    public MoogleOverflowRunnable(Moogle moogle) {
        this.moogle = moogle;
    }

    @Override
    public void run() {
        for (MoogleService<?> service : moogle.getServices()) {
            if (service instanceof MoogleServiceOverflow<?> overflow) {
                overflow.tick();
            }
        }
    }
}
