package net.maybemc.moogle.spigot;

import de.dytanic.cloudnet.driver.service.ServiceId;
import de.dytanic.cloudnet.wrapper.Wrapper;
import net.maybemc.meybee.api.Meybee;
import net.maybemc.moogle.Moogle;
import net.maybemc.moogle.MoogleInstanceMeybee;
import net.maybemc.moogle.collector.ScheduledMoogleCollector;
import net.maybemc.moogle.objects.aurelion.AurelionGameDatabaseService;
import net.maybemc.moogle.objects.aurelion.bedwars.BedWarsShopItemPurchaseDatabaseService;
import net.maybemc.moogle.objects.lottery.LotteryChestOpeningDatabaseService;
import net.maybemc.moogle.objects.service.ServiceUsageSnapshotDatabaseService;
import net.maybemc.moogle.objects.service.ServiceUsageSnapshotGenerator;
import net.maybemc.moogle.objects.socials.SocialsUsageDatabaseService;
import net.maybemc.moogle.objects.user.WalletEntryDatabaseService;
import net.maybemc.moogle.spigot.listener.WalletListener;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.concurrent.TimeUnit;

/**
 * @author Nico_ND1
 */
public class MooglePlugin extends JavaPlugin {
    @Override
    public void onEnable() {
        Moogle moogle = new MoogleInstanceMeybee();
        Meybee.getInstance().registerProvider(Moogle.class, moogle);

        moogle.registerService(new LotteryChestOpeningDatabaseService());
        moogle.registerService(new WalletEntryDatabaseService());
        moogle.registerService(new BedWarsShopItemPurchaseDatabaseService());
        moogle.registerService(new AurelionGameDatabaseService());
        moogle.registerService(new SocialsUsageDatabaseService());

        moogle.registerService(new ServiceUsageSnapshotDatabaseService());

        ServiceId serviceId = Wrapper.getInstance().getServiceId();
        String currentTaskName = serviceId.getTaskName();
        String fullName = serviceId.getName() + "_" + serviceId.getUniqueId();
        moogle.registerCollector(new ScheduledMoogleCollector<>(15L, 15L, TimeUnit.SECONDS, new ServiceUsageSnapshotGenerator(currentTaskName, fullName, 16)));

        getServer().getPluginManager().registerEvents(new WalletListener(moogle), this);
    }
}
