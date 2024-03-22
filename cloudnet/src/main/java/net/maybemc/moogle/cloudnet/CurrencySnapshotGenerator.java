package net.maybemc.moogle.cloudnet;

import net.maybemc.meybee.api.Meybee;
import net.maybemc.meybee.api.database.Database;
import net.maybemc.meybee.api.database.DatabaseProvider;
import net.maybemc.moogle.Moogle;
import net.maybemc.moogle.generator.MoogleGenerator;
import net.maybemc.moogle.objects.user.CurrencySnapshot;
import org.jetbrains.annotations.NotNull;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

/**
 * @author Nico_ND1
 */
public class CurrencySnapshotGenerator implements MoogleGenerator<CurrencySnapshot> {
    private final Database database;

    public CurrencySnapshotGenerator() {
        this.database = Meybee.getInstance().getProvider(DatabaseProvider.class).getDatabase("network");
    }

    @Override
    public @NotNull Collection<CurrencySnapshot> generate() {
        Collection<CurrencySnapshot> snapshots = new ArrayList<>();
        try (Connection connection = database.getConnection();
             PreparedStatement select = connection.prepareStatement("SELECT type, SUM(value) AS total_amount FROM currencies GROUP BY type;")) {
            ResultSet resultSet = select.executeQuery();
            while (resultSet.next()) {
                CurrencySnapshot snapshot = new CurrencySnapshot();
                snapshot.setTime(new Date());
                snapshot.setCurrency(resultSet.getString("type"));
                snapshot.setAmount(resultSet.getInt("total_amount"));
                snapshots.add(snapshot);
            }
        } catch (SQLException e) {
            Moogle.LOGGER.error("Error generating currency snapshots", e);
        }
        return snapshots;
    }
}
