package net.maybemc.moogle.objects.lottery;

import lombok.Data;
import net.maybemc.moogle.MoogleObject;
import net.maybemc.moogle.standards.Timed;

import java.util.Date;

/**
 * @author Nico_ND1
 */
@Data
public class LotteryChestOpening implements MoogleObject, Timed {
    private Date time;
    private String chestId;
}
