package net.maybemc.moogle.objects.socials;

import net.maybemc.moogle.service.MoogleServiceDatabase;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.sql.Types;
import java.util.Collection;

/**
 * @author Nico_ND1
 */
public class SocialsUsageDatabaseService extends MoogleServiceDatabase<SocialsUsage> {
    @Override
    protected void feed(Collection<SocialsUsage> objects, Connection connection) throws SQLException {
        try (PreparedStatement insert = connection.prepareStatement("INSERT INTO socials_usage (time, type, value) VALUES (?, ?, ?);")) {
            for (SocialsUsage object : objects) {
                insert.setTimestamp(1, Timestamp.from(object.getTime().toInstant()));
                insert.setInt(2, object.getType().ordinal());
                if (object.getValue() != null) {
                    insert.setInt(3, object.getValue());
                } else {
                    insert.setNull(3, Types.INTEGER);
                }

                insert.addBatch();
            }

            insert.executeBatch();
        }
    }

    @Override
    public Class<SocialsUsage> getType() {
        return SocialsUsage.class;
    }
}
