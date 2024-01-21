package net.maybemc.moogle.generator;

import net.maybemc.moogle.MoogleObject;

/**
 * @author Nico_ND1
 */
public interface MoogleGenerator<MO extends MoogleObject> {
    MO generate() throws MoogleGenerateEmptyException;
}
