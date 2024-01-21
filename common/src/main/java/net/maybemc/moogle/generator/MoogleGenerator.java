package net.maybemc.moogle.generator;

import net.maybemc.moogle.MoogleObject;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;

/**
 * @author Nico_ND1
 */
public interface MoogleGenerator<MO extends MoogleObject> {
    @NotNull
    Collection<MO> generate();
}
