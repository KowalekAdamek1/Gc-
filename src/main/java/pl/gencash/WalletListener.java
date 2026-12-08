package pl.gencash;

import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.entity.Player;

public final class WalletListener implements Listener {
    @EventHandler public void onClick(InventoryClickEvent event) {
        if (!(event.getWhoClicked() instanceof Player p)) return;
        if (event.getView().getTitle().equals(ChatColor.translateAlternateColorCodes('&',
                GenCashPluginHolder.plugin.getConfig().getString("wallet.title", "&0&lGENCASH &8» &6Portfel")))) {
            event.setCancelled(true);
            if (event.getCurrentItem() != null && event.getCurrentItem().getType() == Material.BARRIER) p.closeInventory();
        }
    }
}
