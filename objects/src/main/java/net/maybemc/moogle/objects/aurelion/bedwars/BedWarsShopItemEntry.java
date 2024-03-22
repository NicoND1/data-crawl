package net.maybemc.moogle.objects.aurelion.bedwars;

import lombok.Data;
import net.maybemc.moogle.MoogleObject;
import net.maybemc.moogle.standards.Timed;

import java.util.Date;
import java.util.List;

/**
 * @author Nico_ND1
 */
@Data
public class BedWarsShopItemEntry implements MoogleObject, Timed {
    private String categoryName;
    private String itemId;
    private Date time;
    private String teamSize;
    private List<BedWarsShopItemPurchase> purchases;
}
