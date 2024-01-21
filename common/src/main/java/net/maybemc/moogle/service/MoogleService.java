package net.maybemc.moogle.service;

import net.maybemc.moogle.MoogleObject;

import java.util.Collection;

/**
 * @author Nico_ND1
 */
// TODO: implement overflow
public interface MoogleService<MO extends MoogleObject> {
    Class<MO> getType();

    void feed(Collection<MO> objects);
}
