package net.maybemc.moogle.service;

import net.maybemc.moogle.MoogleObject;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Handles collection of moogle objects to store them periodically or when the (amount) threshold is reached.
 *
 * @author Nico_ND1
 */
public class MoogleServiceOverflow<MO extends MoogleObject> implements MoogleService<MO> {
    private final MoogleService<MO> service;
    private final Mode mode;

    private final int threshold;
    private final TimeUnit periodicUnit;
    private final long periodicTime;

    private final Lock lock;

    private List<MO> overflowingObjects;
    private long lastOverflow;

    public MoogleServiceOverflow(MoogleService<MO> service, Mode mode, int threshold, TimeUnit periodicUnit, long periodicTime) {
        this.service = service;
        this.mode = mode;
        this.threshold = threshold;
        this.periodicUnit = periodicUnit;
        this.periodicTime = periodicTime;

        this.lock = new ReentrantLock();
        this.overflowingObjects = new ArrayList<>();
    }

    public MoogleServiceOverflow(MoogleService<MO> service, int threshold) {
        this(service, Mode.THRESHOLD, threshold, null, 0);
    }

    public MoogleServiceOverflow(MoogleService<MO> service, TimeUnit periodicUnit, long periodicTime) {
        this(service, Mode.PERIODIC, 0, periodicUnit, periodicTime);
    }

    @Override
    public Class<MO> getType() {
        return service.getType();
    }

    @Override
    public void feed(Collection<MO> objects) {
        try {
            lock.lock();

            overflowingObjects.addAll(objects);
            if (mode == Mode.THRESHOLD && overflowingObjects.size() >= threshold) {
                feedObjects();
            }
        } finally {
            lock.unlock();
        }
    }

    public void tick() {
        if (mode != Mode.PERIODIC && lastOverflow + TimeUnit.MINUTES.toMillis(1) > System.currentTimeMillis()) {
            return;
        } else if (mode == Mode.PERIODIC && lastOverflow + periodicUnit.toMillis(periodicTime) > System.currentTimeMillis()) {
            return;
        }

        try {
            lock.lock();

            if (!overflowingObjects.isEmpty()) {
                feedObjects();
            }
        } finally {
            lock.unlock();
        }
    }

    private void feedObjects() {
        List<MO> objectsToFeed = overflowingObjects;
        overflowingObjects = new ArrayList<>();

        service.feed(objectsToFeed);
        lastOverflow = System.currentTimeMillis();
    }

    public enum Mode {
        PERIODIC,
        THRESHOLD
    }
}
