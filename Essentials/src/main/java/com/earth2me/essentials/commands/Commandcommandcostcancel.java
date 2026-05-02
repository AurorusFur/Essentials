package com.earth2me.essentials.commands;

import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandcommandcostcancel extends EssentialsCommand {
    public Commandcommandcostcancel() {
        super("commandcostcancel");
    }

    @Override
    public void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        user.setPendingCommandCost(null);
        user.sendTl("commandCostCancelled");
    }
}
