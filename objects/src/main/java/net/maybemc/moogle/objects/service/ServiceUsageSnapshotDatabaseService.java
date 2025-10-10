package net.maybemc.moogle.objects.service;

import net.maybemc.moogle.objects.user.CurrencySnapshot;
import net.maybemc.moogle.service.MoogleServiceDatabase;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Collection;

/**
 * @author Nico_ND1
 */
public class ServiceUsageSnapshotDatabaseService extends MoogleServiceDatabase<ServiceUsageSnapshot> {
    @Override
    public Class<ServiceUsageSnapshot> getType() {
        return ServiceUsageSnapshot.class;
    }

    @Override
    protected void feed(Collection<ServiceUsageSnapshot> objects, Connection connection) throws SQLException {
        try (PreparedStatement insert = connection.prepareStatement("INSERT INTO service_usage_snapshots (name, full_name, time, heap_memory_usage, heap_memory_usage_max, non_heap_memory_usage, cpu_usage, threads) VALUES (?, ?, ?, ?, ?, ?, ?, ?);")) {
            for (ServiceUsageSnapshot snapshot : objects) {
                insert.setString(1, snapshot.getName());
                insert.setString(2, snapshot.getFullName());
                insert.setTimestamp(3, new java.sql.Timestamp(snapshot.getTime().getTime()));
                insert.setLong(4, snapshot.getHeapMemoryUsage());
                insert.setLong(5, snapshot.getHeapMemoryUsageMax());
                insert.setLong(6, snapshot.getNonHeapMemoryUsage());
                insert.setDouble(7, snapshot.getCpuUsage());
                insert.setInt(8, snapshot.getThreads());
                insert.addBatch();
            }

            insert.executeBatch();
        }
    }
}
