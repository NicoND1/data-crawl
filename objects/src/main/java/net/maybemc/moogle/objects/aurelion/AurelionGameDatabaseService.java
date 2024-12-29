package net.maybemc.moogle.objects.aurelion;

import net.maybemc.moogle.service.MoogleServiceDatabase;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Collection;

/**
 * @author Nico_ND1
 */
public class AurelionGameDatabaseService extends MoogleServiceDatabase<AurelionGame> {
    @Override
    public Class<AurelionGame> getType() {
        return AurelionGame.class;
    }

    @Override
    protected void feed(Collection<AurelionGame> objects, Connection connection) throws SQLException {
        try (PreparedStatement insert = connection.prepareStatement("INSERT INTO aurelion_game (name, start_time, end_time, actors, variant, map, duration, server_id) VALUES (?, ?, ?, ?, ?, ?, ?, ?);")) {
            for (AurelionGame game : objects) {
                insert.setString(1, game.getName());
                insert.setTimestamp(2, Timestamp.from(game.getStartTime().toInstant()));
                insert.setTimestamp(3, Timestamp.from(game.getEndTime().toInstant()));
                insert.setInt(4, game.getActors());
                insert.setString(5, game.getVariant());
                insert.setString(6, game.getMap());
                insert.setLong(7, game.getDuration());
                insert.setString(8, game.getServerId().toString());
                insert.addBatch();
            }

            insert.executeBatch();
        }
    }
}
