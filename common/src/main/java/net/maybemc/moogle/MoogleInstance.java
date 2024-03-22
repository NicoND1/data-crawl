package net.maybemc.moogle;

import net.maybemc.moogle.collector.MoogleCollector;
import net.maybemc.moogle.service.MoogleService;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 * @author Nico_ND1
 */
public abstract class MoogleInstance implements Moogle {
    private final List<MoogleService<? extends MoogleObject>> services;

    public MoogleInstance() {
        this.services = new ArrayList<>();
        registerTasks();
    }

    public abstract void registerTasks();

    @Override
    public void registerService(MoogleService<? extends MoogleObject> service) {
        this.services.add(service);
        Moogle.LOGGER.debug("Registered service " + service.getType().getName());
    }

    @Override
    public <MO extends MoogleObject> void feed(MO object) {
        feed(List.of(object), (Class<MO>) object.getClass());
    }

    @Override
    public <MO extends MoogleObject> void feed(Collection<MO> objects) {
        if (objects.isEmpty()) {
            Moogle.LOGGER.debug("Tried to feed empty collection of objects");
            return;
        }

        MO object = objects.iterator().next();
        feed(objects, (Class<MO>) object.getClass());
    }

    private <MO extends MoogleObject> void feed(Collection<MO> objects, Class<MO> clazz) {
        Collection<MoogleService<MO>> services = getServices(clazz);
        if (services.isEmpty()) {
            Moogle.LOGGER.debug("Tried to feed object " + clazz.getName() + " but no service was found");
        } else {
            Moogle.LOGGER.debug("Feeding object " + clazz.getName() + " to " + services.size() + " services");
            for (MoogleService<MO> service : services) {
                service.feed(objects);
                Moogle.LOGGER.debug("Fed object " + clazz.getName() + " to service " + service.getClass().getName());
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
    public Collection<MoogleService<?>> getServices() {
        return services;
    }

    @Override
    public <MO extends MoogleObject> void registerCollector(MoogleCollector<MO> collector) {
        collector.start();
        Moogle.LOGGER.info("Registered moogle collector: " + collector.getClass().getName());
        // TODO: implement actual registering to debug and stuff
    }
}
