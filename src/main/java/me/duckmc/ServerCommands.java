package me.duckmc;

import com.google.inject.Inject;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.proxy.ProxyInitializeEvent;
import com.velocitypowered.api.plugin.Plugin;
import com.velocitypowered.api.proxy.ProxyServer;
import com.velocitypowered.api.proxy.Player;
import com.velocitypowered.api.command.SimpleCommand;
import com.velocitypowered.api.command.CommandMeta;
import net.kyori.adventure.text.Component;
import org.slf4j.Logger;

@Plugin(
    id = "servercommands",
    name = "ServerCommands",
    version = "1.2.0"
)
public class ServerCommands {

    private final ProxyServer server;
    private final Logger logger;

    @Inject
    public ServerCommands(ProxyServer server, Logger logger) {
        this.server = server;
        this.logger = logger;
    }

    @Subscribe
    public void onInit(ProxyInitializeEvent event) {
        registerCommand("lobby", "lobby");
        registerCommand("thepit", "thepit");
        registerCommand("eventos", "eventos");

        logger.info("ServerCommands: comandos registrados!");
    }

    private void registerCommand(String command, String target) {
        CommandMeta meta = server.getCommandManager()
            .metaBuilder(command)
            .plugin(this)
            .build();

        server.getCommandManager().register(meta, (SimpleCommand) invocation -> {
            if (!(invocation.source() instanceof Player player)) {
                return;
            }

            var serverInfo = server.getServer(target);

            if (serverInfo.isEmpty()) {
                player.sendMessage(Component.text("Servidor indisponível!"));
                return;
            }

            player.createConnectionRequest(serverInfo.get()).connect();
        });

        logger.info("Comando /" + command + " registrado!");
    }
}
