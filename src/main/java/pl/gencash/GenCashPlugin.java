package pl.gencash;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.io.IOException;
import java.util.*;

public final class GenCashPlugin extends JavaPlugin {
    private File dataFile;
    private YamlConfiguration data;

    @Override public void onEnable() {
        GenCashPluginHolder.plugin = this;
        getServer().getPluginManager().registerEvents(new WalletListener(), this);
        saveDefaultConfig();
        dataFile = new File(getDataFolder(), "players.yml");
        if (!dataFile.exists()) {
            try { getDataFolder().mkdirs(); dataFile.createNewFile(); }
            catch (IOException e) { getLogger().severe("Nie mozna utworzyc players.yml: " + e.getMessage()); }
        }
        data = YamlConfiguration.loadConfiguration(dataFile);
        getLogger().info("GenCash uruchomiony. Wersja alpha.");
    }

    @Override public void onDisable() { saveData(); }

    private String color(String s) { return ChatColor.translateAlternateColorCodes('&', s); }
    private String path(UUID id, String currency) { return id + "." + currency; }
    private double balance(Player p, String currency) {
        String key = path(p.getUniqueId(), currency);
        if (!data.contains(key)) {
            double start = getConfig().getDouble("settings.starting-" + currency, 0.0);
            data.set(key, start);
            saveData();
        }
        return data.getDouble(key);
    }
    private void setBalance(Player p, String currency, double amount) {
        data.set(path(p.getUniqueId(), currency), Math.max(0, amount));
        saveData();
    }
    private void saveData() {
        if (data == null || dataFile == null) return;
        try { data.save(dataFile); } catch (IOException e) { getLogger().severe("Blad zapisu danych: " + e.getMessage()); }
    }
    private ItemStack item(Material material, String name, List<String> lore) {
        ItemStack stack = new ItemStack(material);
        ItemMeta meta = stack.getItemMeta();
        meta.setDisplayName(color(name));
        meta.setLore(lore.stream().map(this::color).toList());
        stack.setItemMeta(meta);
        return stack;
    }
    public void openWallet(Player p) {
        int size = getConfig().getInt("wallet.size", 27);
        Inventory inv = Bukkit.createInventory(null, size, color(getConfig().getString("wallet.title", "&0&lGENCASH &8» &6Portfel")));
        Material filler;
        try { filler = Material.valueOf(getConfig().getString("wallet.filler", "BLACK_STAINED_GLASS_PANE")); }
        catch (IllegalArgumentException ex) { filler = Material.BLACK_STAINED_GLASS_PANE; }
        ItemStack pane = item(filler, " ", Collections.emptyList());
        for (int i = 0; i < size; i++) inv.setItem(i, pane);
        inv.setItem(11, item(Material.GOLD_INGOT, "&6&lPORTFEL PLN",
                List.of("&7Twoje saldo: &e" + String.format(Locale.US, "%.2f", balance(p, "pln")) + " PLN", "&8Waluta podstawowa")));
        inv.setItem(15, item(Material.AMETHYST_SHARD, "&d&lPORTFEL vPLN",
                List.of("&7Twoje saldo: &d" + String.format(Locale.US, "%.2f", balance(p, "vpln")) + " vPLN", "&8Waluta premium")));
        inv.setItem(22, item(Material.BARRIER, "&cZamknij", List.of("&7Kliknij, aby zamknac menu")));
        p.openInventory(inv);
    }

    @Override public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (command.getName().equalsIgnoreCase("portfel")) {
            if (!(sender instanceof Player p)) { sender.sendMessage("Ta komenda jest tylko dla gracza."); return true; }
            openWallet(p); return true;
        }
        if (command.getName().equalsIgnoreCase("gencash")) {
            if (!sender.hasPermission("gencash.admin")) { sender.sendMessage(color("&cBrak uprawnien.")); return true; }
            if (args.length == 1 && args[0].equalsIgnoreCase("reload")) {
                reloadConfig(); sender.sendMessage(color("&aPrzeladowano konfiguracje.")); return true;
            }
            if (args.length == 4 && (args[0].equalsIgnoreCase("set") || args[0].equalsIgnoreCase("add"))) {
                Player target = Bukkit.getPlayerExact(args[1]);
                if (target == null) { sender.sendMessage(color("&cGracz musi byc online.")); return true; }
                String currency = args[2].toLowerCase(Locale.ROOT);
                if (!currency.equals("pln") && !currency.equals("vpln")) { sender.sendMessage(color("&cWaluta: pln lub vpln.")); return true; }
                double amount;
                try { amount = Double.parseDouble(args[3]); if (!Double.isFinite(amount) || amount < 0) throw new NumberFormatException(); }
                catch (NumberFormatException ex) { sender.sendMessage(color("&cPodaj poprawna kwote.")); return true; }
                double next = args[0].equalsIgnoreCase("set") ? amount : balance(target, currency) + amount;
                setBalance(target, currency, next);
                sender.sendMessage(color("&aZmieniono saldo " + target.getName() + ": " + next + " " + currency.toUpperCase(Locale.ROOT)));
                return true;
            }
            sender.sendMessage(color("&e/gencash reload"));
            sender.sendMessage(color("&e/gencash set <gracz> <pln|vpln> <kwota>"));
            sender.sendMessage(color("&e/gencash add <gracz> <pln|vpln> <kwota>"));
            return true;
        }
        return false;
    }
}
