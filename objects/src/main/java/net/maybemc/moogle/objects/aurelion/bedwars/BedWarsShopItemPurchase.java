package net.maybemc.moogle.objects.aurelion.bedwars;

import lombok.Data;
import net.maybemc.moogle.MoogleObject;

/**
 * @author Nico_ND1
 */
@Data
public class BedWarsShopItemPurchase implements MoogleObject {
    private int second;
    private int amount;
    private String resource;
    private int resourcesAmountUsed;
}
