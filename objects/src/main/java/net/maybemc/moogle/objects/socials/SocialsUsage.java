package net.maybemc.moogle.objects.socials;

import lombok.Data;
import net.maybemc.moogle.MoogleObject;
import net.maybemc.moogle.standards.Timed;

import java.util.Date;

/**
 * @author Nico_ND1
 */
@Data
public class SocialsUsage implements MoogleObject, Timed {
    private Date time;
    private Type type;
    private Integer value;

    public enum Type {
        FRIEND_REQUEST_CREATE,
        FRIEND_REQUEST_ACCEPT,
        FRIEND_REQUEST_DENY,
        FRIEND_JUMP_TO,
        FRIEND_CLAN_INVITE,
        FRIEND_REMOVE,
        PARTY_CREATE,
        PARTY_VISIBILITY_PUBLIC,
        PARTY_MEMBER_JOIN,
        PARTY_MEMBER_INVITE,
        PARTY_MEMBER_INVITE_ACCEPT,
        PARTY_MEMBER_INVITE_DECLINE,
        PARTY_MEMBER_LEAVE,
        PARTY_MEMBER_KICK
    }
}
