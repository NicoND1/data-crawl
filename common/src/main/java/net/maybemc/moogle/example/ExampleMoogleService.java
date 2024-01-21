package net.maybemc.moogle.example;

import net.maybemc.moogle.Moogle;
import net.maybemc.moogle.service.MoogleService;

import java.util.Collection;

/**
 * @author Nico_ND1
 */
public class ExampleMoogleService implements MoogleService<ExampleMoogleObject> {
    @Override
    public Class<ExampleMoogleObject> getType() {
        return ExampleMoogleObject.class;
    }

    @Override
    public void feed(Collection<ExampleMoogleObject> objects) {
        Moogle.LOGGER.info("ExampleMoogleService: " + objects.toString() + " was fed!");
    }
}
