package net.maybemc.moogle.objects.aurelion.bedwars;

import net.maybemc.moogle.service.MoogleServiceDatabase;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author Nico_ND1
 */
public class BedWarsShopItemPurchaseDatabaseService extends MoogleServiceDatabase<BedWarsShopItemEntry> {
    @Override
    public Class<BedWarsShopItemEntry> getType() {
        return BedWarsShopItemEntry.class;
    }

    @Override
    protected void feed(Collection<BedWarsShopItemEntry> objectsCollection, Connection connection) throws SQLException {
        List<BedWarsShopItemEntry> objects = new ArrayList<>(objectsCollection);

        try (PreparedStatement insert = connection.prepareStatement("INSERT INTO bedwars_shop_item (category_name, shop_item_id, time, team_size) VALUES (?, ?, ?, ?);", Statement.RETURN_GENERATED_KEYS);
             PreparedStatement insertPurchases = connection.prepareStatement("INSERT INTO bedwars_shop_item_purchases (entry_id, second, amount, resource, resources_amount_used) VALUES (?, ?, ?, ?, ?);")) {
            Map<BedWarsShopItemEntry, Integer> idMap = new HashMap<>();

            for (BedWarsShopItemEntry shopItemPurchase : objects) {
                insert.setString(1, shopItemPurchase.getCategoryName());
                insert.setString(2, shopItemPurchase.getItemId());
                insert.setTimestamp(3, new java.sql.Timestamp(shopItemPurchase.getTime().getTime()));
                insert.setString(4, shopItemPurchase.getTeamSize());
                insert.addBatch();
            }

            insert.executeBatch();

            ResultSet generatedKeys = insert.getGeneratedKeys();
            int i = 0;
            while (generatedKeys.next()) {
                idMap.put(objects.get(i++), generatedKeys.getInt(1));
            }

            for (BedWarsShopItemEntry object : objects) {
                Integer id = idMap.get(object);
                if (id == null) {
                    throw new IllegalStateException("No id generated for " + object);
                }

                for (BedWarsShopItemPurchase purchase : object.getPurchases()) {
                    insertPurchases.setInt(1, id);
                    insertPurchases.setInt(2, purchase.getSecond());
                    insertPurchases.setInt(3, purchase.getAmount());
                    insertPurchases.setString(4, purchase.getResource());
                    insertPurchases.setInt(5, purchase.getResourcesAmountUsed());
                    insertPurchases.addBatch();
                }
            }

            insertPurchases.executeBatch();
        }
    }
}
