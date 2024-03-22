package net.maybemc.moogle.cloudnet;

import de.dytanic.cloudnet.CloudNet;
import de.dytanic.cloudnet.driver.CloudNetDriver;
import de.dytanic.cloudnet.driver.service.ServiceInfoSnapshot;
import de.dytanic.cloudnet.driver.service.ServiceTask;
import de.dytanic.cloudnet.ext.bridge.BridgeServiceProperty;
import net.maybemc.moogle.generator.MoogleGenerator;
import net.maybemc.moogle.objects.cloud.CloudTaskSnapshot;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * @author Nico_ND1
 */
public class CloudTaskSnapshotGenerator implements MoogleGenerator<CloudTaskSnapshot> {
    @Override
    public @NotNull Collection<CloudTaskSnapshot> generate() {
        Map<String, Integer> playerCountMap = new HashMap<>();
        for (ServiceTask task : CloudNet.getInstance().getServiceTaskProvider().getPermanentServiceTasks()) {
            Collection<ServiceInfoSnapshot> cloudServices = CloudNet.getInstance().getCloudServiceProvider().getCloudServices(task.getName());
            playerCountMap.put(task.getName(), cloudServices.stream()
                .mapToInt(infoSnapshot -> infoSnapshot.getProperty(BridgeServiceProperty.ONLINE_COUNT).orElse(0))
                .sum());
        }

        return playerCountMap.entrySet().stream()
            .filter(entry -> entry.getValue() > 0 || entry.getKey().equalsIgnoreCase("Proxy"))
            .map(entry -> {
                CloudTaskSnapshot snapshot = new CloudTaskSnapshot();
                snapshot.setTaskName(entry.getKey());
                snapshot.setTime(new Date());
                snapshot.setPlayerCount(entry.getValue());
                return snapshot;
            }).toList();
    }
}
