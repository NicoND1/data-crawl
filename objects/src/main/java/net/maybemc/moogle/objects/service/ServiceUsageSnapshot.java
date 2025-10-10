package net.maybemc.moogle.objects.service;

import lombok.Data;
import net.maybemc.moogle.MoogleObject;
import net.maybemc.moogle.standards.Timed;

import java.util.Date;

/**
 * @author Nico_ND1
 */
@Data
public class ServiceUsageSnapshot implements MoogleObject, Timed {
    private String name;
    private String fullName;
    private Date time;
    private long heapMemoryUsage;
    private long heapMemoryUsageMax;
    private long nonHeapMemoryUsage;
    private double cpuUsage;
    private int threads;
}
