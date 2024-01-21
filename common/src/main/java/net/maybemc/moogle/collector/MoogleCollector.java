package net.maybemc.moogle.collector;

import net.maybemc.meybee.api.Meybee;
import net.maybemc.moogle.Moogle;
import net.maybemc.moogle.MoogleObject;
import net.maybemc.moogle.generator.MoogleGenerateEmptyException;
import net.maybemc.moogle.generator.MoogleGenerator;

/**
 * @author Nico_ND1
 */
public abstract class MoogleCollector<MO extends MoogleObject> {
    private final MoogleGenerator<MO> generator;

    public MoogleCollector(MoogleGenerator<MO> generator) {
        this.generator = generator;
    }

    public abstract void start();

    public abstract boolean isRunning();

    public abstract void stop();

    public void collect() {
        MO generate;
        try {
            generate = getGenerator().generate();
        } catch (MoogleGenerateEmptyException ignored) {
            Moogle.LOGGER.info("Stopping moogle collector for generator " + getGenerator() + " because it's empty");
            stop();
            return;
        }

        onCollect(generate);
    }

    protected void onCollect(MO object) {
        Moogle moogle = Meybee.getInstance().getProvider(Moogle.class);
        moogle.feed(object);
        Moogle.LOGGER.debug("Feeding collect object " + object + " (" + object.getClass().getName() + ")");
    }

    public MoogleGenerator<MO> getGenerator() {
        return generator;
    }
}
