package net.maybemc.moogle.objects.user;

import net.maybemc.moogle.service.MoogleServiceDatabase;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Collection;

/**
 * @author Nico_ND1
 */
public class WalletEntryDatabaseService extends MoogleServiceDatabase<WalletEntry> {
    @Override
    public Class<WalletEntry> getType() {
        return WalletEntry.class;
    }

    @Override
    protected void feed(Collection<WalletEntry> objects, Connection connection) throws SQLException {
        try (PreparedStatement insert = connection.prepareStatement("INSERT INTO user_wallet_entry (player, time, currency, amount) VALUES (?, ?, ?, ?);")) {
            for (WalletEntry walletEntry : objects) {
                insert.setString(1, walletEntry.getPlayer().toString());
                insert.setTimestamp(2, new java.sql.Timestamp(walletEntry.getTime().getTime()));
                insert.setString(3, walletEntry.getCurrency());
                insert.setInt(4, walletEntry.getAmount());
                insert.addBatch();
            }

            insert.executeBatch();
        }
    }
}
