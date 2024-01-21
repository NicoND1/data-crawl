package net.maybemc.moogle.service;

import net.maybemc.moogle.MoogleObject;

/**
 * @author Nico_ND1
 */
public interface MoogleService<MO extends MoogleObject> {
    Class<MO> getType();

    void feed(MO object);
}
