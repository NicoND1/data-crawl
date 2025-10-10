package net.maybemc.moogle.spigot.listener;

import net.maybemc.meybee.spigot.user.scope.currency.WalletUpdateEvent;
import net.maybemc.moogle.Moogle;
import net.maybemc.moogle.objects.user.WalletEntry;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

import java.util.Date;

/**
 * @author Nico_ND1
 */
public class WalletListener implements Listener {
    private final Moogle moogle;

    public WalletListener(Moogle moogle) {
        this.moogle = moogle;
    }

    @EventHandler
    public void onWalletUpdate(WalletUpdateEvent event) {
        WalletEntry walletEntry = new WalletEntry();
        walletEntry.setPlayer(event.getPlayer());
        walletEntry.setTime(new Date());
        walletEntry.setCurrency(event.getCurrency());
        walletEntry.setAmount(event.getAmount());
        this.moogle.feed(walletEntry);
    }
}
