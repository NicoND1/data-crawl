package net.maybemc.moogle.objects.user;

import net.maybemc.moogle.service.MoogleServiceDatabase;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Collection;

/**
 * @author Nico_ND1
 */
public class CurrencySnapshotDatabaseService extends MoogleServiceDatabase<CurrencySnapshot> {
    @Override
    public Class<CurrencySnapshot> getType() {
        return CurrencySnapshot.class;
    }

    @Override
    protected void feed(Collection<CurrencySnapshot> objects, Connection connection) throws SQLException {
        try (PreparedStatement insert = connection.prepareStatement("INSERT INTO currency_snapshot (time, currency, amount) VALUES (?, ?, ?);")) {
            for (CurrencySnapshot currencySnapshot : objects) {
                insert.setTimestamp(1, new java.sql.Timestamp(currencySnapshot.getTime().getTime()));
                insert.setString(2, currencySnapshot.getCurrency());
                insert.setInt(3, currencySnapshot.getAmount());
                insert.addBatch();
            }

            insert.executeBatch();
        }
    }
}
