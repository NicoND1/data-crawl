package net.maybemc.moogle;

import net.maybemc.moogle.collector.MoogleCollector;
import net.maybemc.moogle.service.MoogleService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Collection;

/**
 * @author Nico_ND1
 */
public interface Moogle {
    Logger LOGGER = LogManager.getLogger("moogle");

    void registerService(MoogleService<? extends MoogleObject> service);

    <MO extends MoogleObject> void feed(MO object);

    <MO extends MoogleObject> void feed(Collection<MO> objects);

    <MO extends MoogleObject> Collection<MoogleService<MO>> getServices(Class<MO> type);

    Collection<MoogleService<?>> getServices();

    <MO extends MoogleObject> void registerCollector(MoogleCollector<MO> collector);
}
