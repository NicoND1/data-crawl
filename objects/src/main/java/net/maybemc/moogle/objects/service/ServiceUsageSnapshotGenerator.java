package net.maybemc.moogle.objects.service;

import net.maybemc.moogle.generator.MoogleGenerator;
import org.jetbrains.annotations.NotNull;

import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.List;

/**
 * @author Nico_ND1
 */
public class ServiceUsageSnapshotGenerator implements MoogleGenerator<ServiceUsageSnapshot> {
    private final String name;
    private final String fullName;
    private final int sizeThreshold;
    private List<ServiceUsageSnapshot> snapshots;

    public ServiceUsageSnapshotGenerator(String name, String fullName, int sizeThreshold) {
        this.name = name;
        this.fullName = fullName;
        this.sizeThreshold = sizeThreshold;
    }

    public ServiceUsageSnapshotGenerator(String name, int sizeThreshold) {
        this(name, name, sizeThreshold);
    }

    @Override
    public @NotNull Collection<ServiceUsageSnapshot> generate() {
        if (snapshots == null) {
            this.snapshots = new ArrayList<>();
        }

        ServiceUsageSnapshot snapshot = createSnapshot();
        snapshots.add(snapshot);

        if (snapshots.size() >= sizeThreshold) {
            List<ServiceUsageSnapshot> snapshots1 = snapshots;
            snapshots = null;
            return snapshots1;
        }
        return Collections.emptyList();
    }

    private ServiceUsageSnapshot createSnapshot() {
        MemoryMXBean memoryMXBean = ManagementFactory.getMemoryMXBean();

        ServiceUsageSnapshot snapshot = new ServiceUsageSnapshot();
        snapshot.setName(name);
        snapshot.setFullName(fullName);
        snapshot.setTime(new Date());
        snapshot.setHeapMemoryUsage(memoryMXBean.getHeapMemoryUsage().getUsed());
        snapshot.setHeapMemoryUsageMax(memoryMXBean.getHeapMemoryUsage().getMax());
        snapshot.setNonHeapMemoryUsage(memoryMXBean.getNonHeapMemoryUsage().getUsed());
        snapshot.setCpuUsage(CPUUsageResolver.getProcessCPUUsage());
        snapshot.setThreads(Thread.getAllStackTraces().size());
        return snapshot;
    }
}
