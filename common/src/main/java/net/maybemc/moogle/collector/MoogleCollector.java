package net.maybemc.moogle.collector;

import net.maybemc.meybee.api.Meybee;
import net.maybemc.moogle.Moogle;
import net.maybemc.moogle.MoogleObject;
import net.maybemc.moogle.generator.MoogleGenerateEmptyException;
import net.maybemc.moogle.generator.MoogleGenerator;

import java.util.Collection;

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
        Collection<MO> generatedObjects = getGenerator().generate();
        if (generatedObjects.isEmpty()) {
            Moogle.LOGGER.info("Stopping moogle collector for generator " + getGenerator() + " because it's empty");
            stop();
            return;
        }

        onCollect(generatedObjects);
    }

    protected void onCollect(Collection<MO> objects) {
        Moogle moogle = Meybee.getInstance().getProvider(Moogle.class);
        moogle.feed(objects);
    }

    public MoogleGenerator<MO> getGenerator() {
        return generator;
    }
}
