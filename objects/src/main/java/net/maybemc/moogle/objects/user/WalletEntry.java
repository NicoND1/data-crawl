package net.maybemc.moogle.objects.user;

import lombok.Data;
import net.maybemc.moogle.MoogleObject;
import net.maybemc.moogle.standards.PlayerBound;
import net.maybemc.moogle.standards.Timed;

import java.util.Date;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Data
public class WalletEntry implements MoogleObject, Timed, PlayerBound {
    private UUID player;
    private Date time;
    private String currency;
    private int amount;
}
