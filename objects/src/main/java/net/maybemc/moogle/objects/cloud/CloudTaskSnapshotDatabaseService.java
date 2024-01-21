package net.maybemc.moogle.objects.cloud;

import net.maybemc.moogle.service.MoogleServiceDatabase;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Collection;

/**
 * @author Nico_ND1
 */
public class CloudTaskSnapshotDatabaseService extends MoogleServiceDatabase<CloudTaskSnapshot> {
    @Override
    public Class<CloudTaskSnapshot> getType() {
        return CloudTaskSnapshot.class;
    }

    @Override
    protected void feed(Collection<CloudTaskSnapshot> objects, Connection connection) throws SQLException {
        try (PreparedStatement insert = connection.prepareStatement("INSERT INTO cloud_task_snapshots (task_name, time, player_count) VALUES (?, ?, ?);")) {
            for (CloudTaskSnapshot cloudTaskSnapshot : objects) {
                insert.setString(1, cloudTaskSnapshot.getTaskName());
                insert.setTimestamp(2, Timestamp.from(cloudTaskSnapshot.getTime().toInstant()));
                insert.setInt(3, cloudTaskSnapshot.getPlayerCount());
                insert.addBatch();
            }

            insert.executeBatch();
        }
    }
}
