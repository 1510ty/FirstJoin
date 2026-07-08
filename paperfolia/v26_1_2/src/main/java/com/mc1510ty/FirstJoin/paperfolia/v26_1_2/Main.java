//        FirstJoin
//        Copyright (C) 2026  1510ty
//
//        This program is free software: you can redistribute it and/or modify
//        it under the terms of the GNU General Public License as published by
//        the Free Software Foundation, either version 3 of the License, or
//        (at your option) any later version.
//
//        This program is distributed in the hope that it will be useful,
//        but WITHOUT ANY WARRANTY; without even the implied warranty of
//        MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
//        GNU General Public License for more details.
//
//        You should have received a copy of the GNU General Public License
//        along with this program.  If not, see <https://www.gnu.org/licenses/>.
package com.mc1510ty.FirstJoin.paperfolia.v26_1_2;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin {

    public String message;

    @Override
    public void onEnable() {
        saveDefaultConfig();
        initCommands();
        message = getConfig().getString("join-message", "[FirstJoin] The join-message has not been set. Please configure the 'join-message'.");
        getServer().getPluginManager().registerEvents(new JoinListener(this), this);
    }

    private void initCommands() {
        LiteralArgumentBuilder<CommandSourceStack> firstjoincommand = Commands.literal("firstjoin")
                .then(Commands.literal("reload")
                .requires(source -> source.getSender().hasPermission("firstjoin.reload"))
                .executes(context -> {
                    var sender = context.getSource().getSender();
                    reloadConfig();
                    message = getConfig().getString("join-message", "[FirstJoin] The join-message has not been set. Please configure the 'join-message'.");
                    sender.sendMessage("[FirstJoin] Config reloaded!");
                    sender.sendMessage("Current message: " + message);
                    return 1;
                }));
        getLifecycleManager().registerEventHandler(LifecycleEvents.COMMANDS, commands -> {
            commands.registrar().register(firstjoincommand.build());
        });
    }
}
