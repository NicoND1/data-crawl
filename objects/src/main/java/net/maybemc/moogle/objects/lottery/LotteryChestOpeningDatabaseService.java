package net.maybemc.moogle.objects.lottery;

import net.maybemc.moogle.service.MoogleServiceDatabase;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Collection;

/**
 * @author Nico_ND1
 */
public class LotteryChestOpeningDatabaseService extends MoogleServiceDatabase<LotteryChestOpening> {
    @Override
    public Class<LotteryChestOpening> getType() {
        return LotteryChestOpening.class;
    }

    @Override
    protected void feed(Collection<LotteryChestOpening> objects, Connection connection) throws SQLException {
        try (PreparedStatement insert = connection.prepareStatement("INSERT INTO lottery_chest_opening (chest_id, time) VALUES (?, ?);")) {
            for (LotteryChestOpening lotteryChestOpening : objects) {
                insert.setString(1, lotteryChestOpening.getChestId());
                insert.setTimestamp(2, Timestamp.from(lotteryChestOpening.getTime().toInstant()));
                insert.addBatch();
            }

            insert.executeBatch();
        }
    }
}
