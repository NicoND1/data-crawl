package net.maybemc.moogle.objects.cloud;

import lombok.Data;
import net.maybemc.moogle.MoogleObject;
import net.maybemc.moogle.standards.PlayerCounter;
import net.maybemc.moogle.standards.Timed;

import java.util.Date;

/**
 * @author Nico_ND1
 */
@Data
public class CloudTaskSnapshot implements MoogleObject, Timed, PlayerCounter {
    private Date time;
    private String taskName;
    private int playerCount;
}
