package org.myPlugin.myPlugin.AllCommands;

import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class commands implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)){
            return false;

        }

        Player pl = (Player) sender;

        String cmdName = command.getName().toLowerCase();

        switch (cmdName){
            case "goida":
                sendCoords(pl);
                break;
            case "lox":
                killPlayer(pl);
                break;
            case "prize":
                godOfSun(pl);
                break;
        }

        return true;
    }

    private void sendCoords(Player pl){
        Location lock = pl.getLocation();

        pl.sendMessage("You are in world: " + ChatColor.GREEN + pl.getWorld().getName() + ChatColor.WHITE + " In coordinates " +
                ChatColor.LIGHT_PURPLE + "X: " + lock.getBlockX() +
                " Y: " + lock.getBlockY() + " Z: " + lock.getBlockZ());
    }

    private void killPlayer(Player pl){
        if (!pl.hasPermission("plugin.puk"))
            return;
        pl.setHealth(0);
    }

    public void godOfSun(Player pl){
        pl.getWorld().strikeLightning(pl.getLocation());
        pl.sendMessage(ChatColor.RED + "YOU CAN'T HAVE ANY PRIZES!");
    }

}
