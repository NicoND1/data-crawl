package net.maybemc.moogle.service;

import net.maybemc.meybee.api.Meybee;
import net.maybemc.meybee.api.database.Database;
import net.maybemc.meybee.api.database.DatabaseProvider;
import net.maybemc.meybee.api.future.ReportingRunnable;
import net.maybemc.moogle.Moogle;
import net.maybemc.moogle.MoogleObject;

import java.sql.Connection;
import java.sql.SQLException;

/**
 * @author Nico_ND1
 */
public abstract class MoogleServiceDatabase<MO extends MoogleObject> implements MoogleService<MO> {
    private final Database database;

    public MoogleServiceDatabase(Database database) {
        this.database = database;
    }

    public MoogleServiceDatabase(String databaseKey) {
        this(Meybee.getInstance().getProvider(DatabaseProvider.class).getDatabase(databaseKey));
    }

    public MoogleServiceDatabase() {
        this("moogle");
    }

    @Override
    public void feed(MO object) {
        Runnable feeder = () -> {
            try (Connection connection = database.getConnection()) {
                feed(object, connection);
            } catch (SQLException e) {
                Moogle.LOGGER.error("Error feeding moogle service " + getType().getName(), e);
            }
        };

        if (runAsync()) {
            database.getExecutor().execute(new ReportingRunnable("Moogle Service " + getType().getName(), feeder));
        } else {
            feeder.run();
        }
    }

    protected abstract void feed(MO object, Connection connection) throws SQLException;

    protected boolean runAsync() {
        return true;
    }
}
