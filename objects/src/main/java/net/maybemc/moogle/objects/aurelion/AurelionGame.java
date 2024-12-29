package net.maybemc.moogle.objects.aurelion;

import lombok.Data;
import net.maybemc.moogle.MoogleObject;
import net.maybemc.moogle.standards.TimeRanged;

import java.util.Date;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Data
public class AurelionGame implements MoogleObject, TimeRanged {
    private String name;
    private Date startTime;
    private Date endTime;
    private int actors;
    private String variant;
    private String map;
    private long duration;
    private UUID serverId;
}
