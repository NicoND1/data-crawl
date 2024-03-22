package net.maybemc.moogle.cloudnet;

import net.maybemc.meybee.api.Meybee;
import net.maybemc.moogle.Moogle;
import net.maybemc.moogle.MoogleInstanceMeybee;
import net.maybemc.moogle.collector.ScheduledMoogleCollector;
import net.maybemc.moogle.objects.cloud.CloudTaskSnapshotDatabaseService;
import net.maybemc.moogle.objects.service.ServiceUsageSnapshotDatabaseService;
import net.maybemc.moogle.objects.service.ServiceUsageSnapshotGenerator;
import net.maybemc.moogle.objects.user.CurrencySnapshotDatabaseService;

import java.util.concurrent.TimeUnit;

/**
 * @author Nico_ND1
 */
public class ModuleLoader {
    public static void init() {
        Moogle.LOGGER.info("Binding moogle with meybee");

        Moogle moogle = new MoogleInstanceMeybee();
        Meybee.getInstance().registerProvider(Moogle.class, moogle);
        registerCloudTaskSnapshot(moogle);
        registerCurrencySnapshot(moogle);
        registerServiceUsageSnapshot(moogle);
    }

    private static void registerServiceUsageSnapshot(Moogle moogle) {
        moogle.registerService(new ServiceUsageSnapshotDatabaseService());
        moogle.registerCollector(new ScheduledMoogleCollector<>(10L, 10L, TimeUnit.SECONDS, new ServiceUsageSnapshotGenerator("CloudNet", 64)));
    }

    private static void registerCloudTaskSnapshot(Moogle moogle) {
        moogle.registerService(new CloudTaskSnapshotDatabaseService());
        moogle.registerCollector(new ScheduledMoogleCollector<>(0L, 5L, TimeUnit.MINUTES, new CloudTaskSnapshotGenerator()));
    }

    private static void registerCurrencySnapshot(Moogle moogle) {
        moogle.registerService(new CurrencySnapshotDatabaseService());
        moogle.registerCollector(new ScheduledMoogleCollector<>(0L, 5L, TimeUnit.MINUTES, new CurrencySnapshotGenerator()));
    }
}
