package net.maybemc.moogle.example;

import net.maybemc.moogle.Moogle;
import net.maybemc.moogle.service.MoogleService;

/**
 * @author Nico_ND1
 */
public class ExampleMoogleService implements MoogleService<ExampleMoogleObject> {
    @Override
    public Class<ExampleMoogleObject> getType() {
        return ExampleMoogleObject.class;
    }

    @Override
    public void feed(ExampleMoogleObject object) {
        Moogle.LOGGER.info("ExampleMoogleService: " + object.toString() + " was fed!");
    }
}
