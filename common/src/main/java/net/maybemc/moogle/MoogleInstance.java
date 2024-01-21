package net.maybemc.moogle;

import net.maybemc.moogle.collector.MoogleCollector;
import net.maybemc.moogle.service.MoogleService;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 * @author Nico_ND1
 */
public class MoogleInstance implements Moogle {
    private final List<MoogleService<? extends MoogleObject>> services;

    public MoogleInstance() {
        this.services = new ArrayList<>();
    }

    @Override
    public void registerService(MoogleService<? extends MoogleObject> service) {
        this.services.add(service);
        Moogle.LOGGER.debug("Registered service " + service.getType().getName());
    }

    @Override
    public <MO extends MoogleObject> void feed(MO object) {
        Collection<MoogleService<MO>> services = getServices((Class<MO>) object.getClass());
        if (services.isEmpty()) {
            Moogle.LOGGER.debug("Tried to feed object " + object.getClass().getName() + " but no service was found");
        } else {
            Moogle.LOGGER.debug("Feeding object " + object.getClass().getName() + " to " + services.size() + " services");
            for (MoogleService<MO> service : services) {
                service.feed(object);
                Moogle.LOGGER.debug("Fed object " + object.getClass().getName() + " to service " + service.getClass().getName());
            }
        }
    }

    @Override
    public <MO extends MoogleObject> Collection<MoogleService<MO>> getServices(Class<MO> type) {
        return services.stream()
            .filter(service -> service.getType().isAssignableFrom(type))
            .map(service -> (MoogleService<MO>) service)
            .toList();
    }

    @Override
    public <MO extends MoogleObject> void registerCollector(MoogleCollector<MO> collector) {
        collector.start();
        Moogle.LOGGER.info("Registered moogle collector: " + collector.getClass().getName());
        // TODO: implement actual registering to debug and stuff
    }
}
